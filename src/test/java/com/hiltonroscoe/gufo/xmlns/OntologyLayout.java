package com.hiltonroscoe.gufo.xmlns;

import com.hiltonroscoe.gufo.harness.Bundled;
import com.hiltonroscoe.gufo.harness.gate.CoverageSpec;
import com.hiltonroscoe.gufo.harness.gate.SupportOntology;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** Shared paths for the phase gates. The XML ontology is the sibling repository. */
final class OntologyLayout {

    static final String ONTOLOGY_IRI = "https://hiltonroscoe.com/ns/gufo/xmlns#";
    static final String SPEC_QUOTE = ONTOLOGY_IRI + "specQuote";
    static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();
    static final Path XML_ROOT = ROOT.resolve("../gufo-xml1.0").normalize();
    static final Path GUFO = Bundled.gufoOntology();
    static final Path MARKUP = ROOT.resolve("../gufo-markup/ontology/foundational.ttl").normalize();
    static final Path MANIFEST = ont("clauses.ttl");
    static final Path COVERAGE = ont("coverage.ttl");
    static final Path GUFO_SHAPES = Bundled.gufoShapes();
    static final Path XMLNS_SHAPES = shacl("xmlns-shapes.ttl");
    static final Path XML_SHAPES = XML_ROOT.resolve("tests/shacl/xml-shapes.ttl");
    static final Path CYCLE_SHAPES = XML_ROOT.resolve("tests/shacl/xml-cycle-shapes.ttl");

    static Path ont(String name) {
        return ROOT.resolve("ontology").resolve(name);
    }

    static Path shacl(String name) {
        return ROOT.resolve("tests/shacl").resolve(name);
    }

    static Path xmlOnt(String name) {
        return XML_ROOT.resolve("ontology").resolve(name);
    }

    static List<Path> shapes() {
        return List.of(GUFO_SHAPES, XML_SHAPES, CYCLE_SHAPES, XMLNS_SHAPES);
    }

    static CoverageSpec coverage(String phase) {
        return new CoverageSpec(MANIFEST, COVERAGE, null, null, phase);
    }

    /** gUFO and the XML spine. The smoke file does not import the namespaces ontology. */
    static List<SupportOntology> smokeSupport() {
        return List.of(
                new SupportOntology("http://purl.org/nemo/gufo#", GUFO),
                new SupportOntology("https://hiltonroscoe.com/ns/gufo/markup#", MARKUP),
                new SupportOntology("https://hiltonroscoe.com/ns/gufo/xml#", xmlOnt("foundational.ttl")));
    }

    /**
     * gUFO, every XML module this ontology imports, and every namespaces
     * T-box. The base IRI maps to the foundational module, not to closure.
     */
    static List<SupportOntology> support() {
        var list = new ArrayList<SupportOntology>();
        list.add(new SupportOntology("http://purl.org/nemo/gufo#", GUFO));
        list.add(new SupportOntology("https://hiltonroscoe.com/ns/gufo/markup#", MARKUP));
        list.add(new SupportOntology("https://hiltonroscoe.com/ns/gufo/xml#", xmlOnt("foundational.ttl")));
        list.add(new SupportOntology("https://hiltonroscoe.com/ns/gufo/xml#documents", xmlOnt("documents.ttl")));
        list.add(new SupportOntology("https://hiltonroscoe.com/ns/gufo/xml#logical", xmlOnt("logical.ttl")));
        list.add(new SupportOntology("https://hiltonroscoe.com/ns/gufo/xml#physical", xmlOnt("physical.ttl")));
        list.add(new SupportOntology("https://hiltonroscoe.com/ns/gufo/xml#conformance", xmlOnt("conformance.ttl")));
        list.add(new SupportOntology("https://hiltonroscoe.com/ns/gufo/xmlns#", ont("foundational.ttl")));
        for (String local : List.of(
                "concepts", "declarations", "names", "using", "applying", "conformance", "appendices")) {
            list.add(new SupportOntology("https://hiltonroscoe.com/ns/gufo/xmlns#" + local, ont(local + ".ttl")));
        }
        return List.copyOf(list);
    }

    private OntologyLayout() {}
}
