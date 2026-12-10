package com.hiltonroscoe.gufo.xmlns;

import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.Property;
import org.apache.jena.rdf.model.Resource;
import org.apache.jena.rdf.model.Statement;
import com.hiltonroscoe.gufo.harness.gate.CqSpec;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Loads executable {@link CqSpec} records from {@code cq/<phase>-cq.ttl}.
 * The catalog is a documentation file. It is not loaded into the reasoner.
 * <p>
 * {@code xmlns:form} {@code disjoint} is an asserted {@code owl:disjointWith}
 * between {@code xmlns:left} and {@code xmlns:right}. {@code inconsistency}
 * is a Turtle probe in {@code xmlns:probe} that must make the ontology
 * inconsistent. Any other question is an entailment. An entailment whose
 * expected answer is false does not pass.
 */
final class CqCatalog {

    private static final String NS = "https://hiltonroscoe.com/ns/gufo/xmlns#";

    private CqCatalog() {}

    static List<CqSpec> load(String phase) throws IOException {
        Path path = OntologyLayout.ROOT.resolve("cq").resolve(phase + "-cq.ttl");
        if (!Files.isRegularFile(path)) {
            throw new IOException("missing competency-question catalog " + path);
        }
        Model model = ModelFactory.createDefaultModel();
        model.read(path.toUri().toString(), "TTL");
        Property sparql = model.createProperty(NS, "sparqlQuery");
        Property expected = model.createProperty(NS, "expectedAnswer");
        Property form = model.createProperty(NS, "form");
        Property probe = model.createProperty(NS, "probe");
        Property left = model.createProperty(NS, "left");
        Property right = model.createProperty(NS, "right");
        List<Resource> subjects = model.listSubjectsWithProperty(expected).toList();
        subjects.sort(Comparator.comparing(Resource::getLocalName));
        var specs = new ArrayList<CqSpec>();
        for (Resource subject : subjects) {
            if (!subject.isURIResource()) {
                throw new IOException("competency question in " + path + " has no IRI");
            }
            String id = subject.getLocalName();
            String kind = literal(subject, form);
            if ("disjoint".equals(kind)) {
                specs.add(CqSpec.disjoint(id, iri(subject, left, id), iri(subject, right, id)));
            } else if ("inconsistency".equals(kind)) {
                specs.add(CqSpec.inconsistency(id, literal(subject, probe, id)));
            } else if (kind == null || kind.isBlank() || "entailment".equals(kind)) {
                String query = subject.getRequiredProperty(sparql).getString();
                String answer = subject.getRequiredProperty(expected).getString();
                specs.add(new CqSpec(id, query, expectedCount(answer, id)));
            } else {
                throw new IOException("competency question " + id + " has unknown form " + kind);
            }
        }
        if (specs.isEmpty()) {
            throw new IOException("catalog " + path + " has no competency questions");
        }
        return List.copyOf(specs);
    }

    static CqSpec require(String phase, String id) throws IOException {
        for (CqSpec spec : load(phase)) {
            if (spec.id().equals(id)) {
                return spec;
            }
        }
        throw new IOException("catalog " + phase + " has no question " + id);
    }

    private static String literal(Resource subject, Property property) {
        Statement statement = subject.getProperty(property);
        if (statement == null || !statement.getObject().isLiteral()) {
            return null;
        }
        return statement.getString();
    }

    private static String literal(Resource subject, Property property, String id) {
        String value = literal(subject, property);
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("competency question " + id + " is missing " + property.getLocalName());
        }
        return value;
    }

    private static String iri(Resource subject, Property property, String id) {
        Statement statement = subject.getProperty(property);
        if (statement == null || !statement.getObject().isURIResource()) {
            throw new IllegalArgumentException("competency question " + id + " is missing " + property.getLocalName());
        }
        return statement.getResource().getURI();
    }

    private static int expectedCount(String answer, String id) {
        String trimmed = answer.stripLeading();
        if (trimmed.startsWith("True")) {
            return 1;
        }
        if (trimmed.startsWith("False")) {
            return 0;
        }
        int end = 0;
        while (end < trimmed.length() && Character.isDigit(trimmed.charAt(end))) {
            end++;
        }
        if (end > 0) {
            return Integer.parseInt(trimmed.substring(0, end));
        }
        throw new IllegalArgumentException(
                "expected answer for " + id + " is not True, False, or a count");
    }
}
