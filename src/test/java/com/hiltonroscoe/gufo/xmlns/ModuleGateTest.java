package com.hiltonroscoe.gufo.xmlns;

import com.hiltonroscoe.gufo.harness.gate.CqSpec;
import com.hiltonroscoe.gufo.harness.gate.Gate;
import com.hiltonroscoe.gufo.harness.gate.GateResult;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Phases 1–8. Each module is consistent, coherent, and covers its leaves.
 * Competency questions are the {@link CqSpec} records loaded from {@code cq/}.
 */
class ModuleGateTest {

    @Test
    void foundationalModulePassesGate() throws Exception {
        check("P1", List.of("foundational.ttl", "foundational-abox.ttl"),
                CqCatalog.load("foundational"));
    }

    @Test
    void conceptsModulePassesGate() throws Exception {
        check("P2", List.of("concepts.ttl", "concepts-abox.ttl"),
                CqCatalog.load("concepts"));
    }

    @Test
    void declarationsModulePassesGate() throws Exception {
        check("P3", List.of("declarations.ttl", "declarations-abox.ttl"),
                CqCatalog.load("declarations"));
    }

    @Test
    void namesModulePassesGate() throws Exception {
        check("P4", List.of("names.ttl", "names-abox.ttl", "declarations-abox.ttl"),
                CqCatalog.load("names"));
    }

    @Test
    void usingModulePassesGate() throws Exception {
        check("P5", List.of("using.ttl", "using-abox.ttl", "declarations-abox.ttl"),
                CqCatalog.load("using"));
    }

    @Test
    void applyingModulePassesGate() throws Exception {
        check("P6", List.of("applying.ttl", "applying-abox.ttl", "concepts-abox.ttl"),
                CqCatalog.load("applying"));
    }

    @Test
    void conformanceModulePassesGate() throws Exception {
        check("P7", List.of(
                "conformance.ttl", "conformance-abox.ttl", "applying-abox.ttl", "concepts-abox.ttl"),
                CqCatalog.load("conformance"));
    }

    @Test
    void appendicesModulePassesGate() throws Exception {
        check("P8", List.of(
                "appendices.ttl", "appendices-abox.ttl",
                "conformance-abox.ttl", "applying-abox.ttl", "concepts-abox.ttl"),
                CqCatalog.load("appendices"));
    }

    private static void check(String phase, List<String> files, List<CqSpec> cqs) throws Exception {
        var paths = new ArrayList<Path>();
        for (String name : files) {
            paths.add(OntologyLayout.ont(name));
        }
        GateResult result = new Gate(
                OntologyLayout.ONTOLOGY_IRI,
                paths, OntologyLayout.support(), OntologyLayout.shapes(), cqs,
                OntologyLayout.coverage(phase)).run();
        System.out.println(phase);
        System.out.println(result.report());
        assertTrue(result.passed(), result.report());
    }
}
