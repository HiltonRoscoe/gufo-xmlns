package com.hiltonroscoe.gufo.xmlns;

import com.hiltonroscoe.gufo.harness.gate.CqSpec;
import com.hiltonroscoe.gufo.harness.gate.Gate;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

/** Phase 0. One class that imports gUFO and the XML spine, and not SGML. */
class GateSmokeTest {

    @Test
    void smokeTestModulePassesGate() throws Exception {
        var cqs = List.of(
                new CqSpec("smoke-is-object", """
                        PREFIX xmlns: <https://hiltonroscoe.com/ns/gufo/xmlns#>
                        PREFIX gufo: <http://purl.org/nemo/gufo#>
                        PREFIX rdfs: <http://www.w3.org/2000/01/rdf-schema#>
                        ASK WHERE { xmlns:SmokeMarker rdfs:subClassOf gufo:Object }
                        """, 1),
                new CqSpec("smoke-is-kind", """
                        PREFIX xmlns: <https://hiltonroscoe.com/ns/gufo/xmlns#>
                        PREFIX gufo: <http://purl.org/nemo/gufo#>
                        ASK WHERE { xmlns:SmokeMarker a gufo:Kind }
                        """, 1),
                new CqSpec("xml-document-imported", """
                        PREFIX xml1: <https://hiltonroscoe.com/ns/gufo/xml#>
                        PREFIX gufo: <http://purl.org/nemo/gufo#>
                        PREFIX rdfs: <http://www.w3.org/2000/01/rdf-schema#>
                        ASK WHERE { xml1:Document rdfs:subClassOf gufo:FunctionalComplex }
                        """, 1),
                CqSpec.disjoint(
                        "smoke-not-subclass-of-document",
                        "https://hiltonroscoe.com/ns/gufo/xmlns#SmokeMarker",
                        "https://hiltonroscoe.com/ns/gufo/xml#Document"),
                CqSpec.disjoint(
                        "document-not-subclass-of-smoke",
                        "https://hiltonroscoe.com/ns/gufo/xml#Document",
                        "https://hiltonroscoe.com/ns/gufo/xmlns#SmokeMarker"),
                new CqSpec("one-xmlns-kind", """
                        PREFIX gufo: <http://purl.org/nemo/gufo#>
                        SELECT ?c WHERE {
                            ?c a gufo:Kind .
                            FILTER(STRSTARTS(STR(?c), "https://hiltonroscoe.com/ns/gufo/xmlns#"))
                        }
                        """, 1)
        );
        var result = new Gate(
                OntologyLayout.ONTOLOGY_IRI,
                List.of(OntologyLayout.ont("smoke-test.ttl")),
                OntologyLayout.smokeSupport(),
                OntologyLayout.shapes(),
                cqs,
                null).run();
        System.out.println(result.report());
        assertTrue(result.passed(), result.report());
    }
}
