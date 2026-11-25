package com.hiltonroscoe.gufo.xmlns;

import com.hiltonroscoe.gufo.harness.gate.Gate;
import com.hiltonroscoe.gufo.harness.gate.PublicationTransform;
import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Full import closure, global coverage, and the publication guard. */
class IntegrationGateTest {

    private static final List<String> FILES = List.of(
            "closure.ttl",
            "foundational-abox.ttl",
            "concepts-abox.ttl",
            "declarations-abox.ttl",
            "names-abox.ttl",
            "using-abox.ttl",
            "applying-abox.ttl",
            "conformance-abox.ttl",
            "appendices-abox.ttl"
    );

    @Test
    void integratedOntologyPassesGate() throws Exception {
        var files = new ArrayList<Path>();
        for (String name : FILES) {
            var path = OntologyLayout.ont(name);
            assertTrue(Files.isRegularFile(path), path.toString());
            files.add(path);
        }
        var cqs = List.of(
                CqCatalog.require("conformance", "book-is-both"),
                CqCatalog.require("foundational", "plain-document-is-not-namespace-well-formed"),
                CqCatalog.require("names", "two-colons-stay-xml-names"),
                CqCatalog.require("foundational", "constraint-is-not-wfc"),
                CqCatalog.require("applying", "unprefixed-attribute-ignores-default"),
                CqCatalog.require("concepts", "expanded-name-is-not-element-type"),
                CqCatalog.require("conformance", "nmtoken-and-enumeration-are-not-name-tokens"),
                CqCatalog.require("conformance", "uri-check-is-optional"),
                CqCatalog.require("foundational", "no-sgml-type"),
                CqCatalog.require("appendices", "errata-amend-nothing")
        );
        var result = new Gate(
                OntologyLayout.ONTOLOGY_IRI,
                files, OntologyLayout.support(), OntologyLayout.shapes(), cqs,
                OntologyLayout.coverage(null)).run();
        System.out.println(result.report());
        assertTrue(result.passed(), result.report());

        try (Stream<Path> paths = Files.list(OntologyLayout.ROOT.resolve("ontology"))) {
            var published = paths.filter(p -> p.getFileName().toString().endsWith(".ttl")).toList();
            assertEquals(0, PublicationTransform.countSpecQuotes(OntologyLayout.SPEC_QUOTE, published));
        }
    }
}
