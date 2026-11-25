package com.hiltonroscoe.gufo.xmlns;

import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.Property;
import org.apache.jena.rdf.model.Resource;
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
        List<Resource> subjects = model.listSubjectsWithProperty(sparql).toList();
        subjects.sort(Comparator.comparing(Resource::getLocalName));
        var specs = new ArrayList<CqSpec>();
        for (Resource subject : subjects) {
            if (!subject.isURIResource()) {
                throw new IOException("competency question in " + path + " has no IRI");
            }
            String id = subject.getLocalName();
            String query = subject.getRequiredProperty(sparql).getString();
            String answer = subject.getRequiredProperty(expected).getString();
            specs.add(new CqSpec(id, query, expectedCount(answer, id)));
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
