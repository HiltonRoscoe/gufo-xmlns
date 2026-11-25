package com.hiltonroscoe.gufo.xmlns;

import com.hiltonroscoe.gufo.xmlns.extract.SpecExtractor;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** The pinned recommendation and the empty errata list are the source of every production. */
class EditionPinTest {

    private static final Pattern COMMENT = Pattern.compile("(?s)<!--.*?-->");
    private static final Pattern PROD_ID = Pattern.compile("<prod\\b[^>]*\\bid\\s*=\\s*['\"]([^'\"]+)['\"]");
    private static final Pattern NSC_ID = Pattern.compile("<nscnote\\b[^>]*\\bid\\s*=\\s*['\"]([^'\"]+)['\"]");
    private static final Pattern TOKEN = Pattern.compile("xmlns:tokenName\\s+\"([^\"]+)\"");
    private static final Pattern CLAUSE = Pattern.compile("cov:clauseNumber\\s+\"([^\"]+)\"");
    private static final String SGML_IMPORT = "<https://hiltonroscoe.com/ns/gufo/sgml#>";

    private static final Set<String> PRODUCTIONS = Set.of(
            "NT-NSAttName", "NT-PrefixedAttName", "NT-DefaultAttName", "NT-NCName",
            "NT-QName", "NT-PrefixedName", "NT-UnprefixedName", "NT-Prefix", "NT-LocalPart",
            "NT-STag", "NT-ETag", "NT-EmptyElemTag", "NT-Attribute",
            "NT-doctypedecl", "NT-elementdecl", "NT-cp", "NT-Mixed", "NT-AttlistDecl", "NT-AttDef",
            "NT-NCNameChar", "NT-NCNameStartChar");

    private static final Set<String> CONSTRAINTS = Set.of(
            "xmlReserved", "nsc-NSDeclared", "nsc-NoPrefixUndecl", "nsc-AttrsUnique");

    @Test
    void pinnedDocumentsDriveClauseNumbers() throws Exception {
        var root = OntologyLayout.ROOT;
        var xml = stripComments(Files.readString(
                root.resolve("references/xml-names-10-3e.xml"), StandardCharsets.UTF_8));
        var errata = Files.readString(root.resolve("references/xml-names-errata.html"), StandardCharsets.UTF_8);

        var productions = ids(PROD_ID, xml);
        assertEquals(PRODUCTIONS, productions);
        assertFalse(productions.contains("NT-Name"));
        assertFalse(productions.contains("NT-AttNSDecl"));

        var notes = ids(NSC_ID, xml);
        assertEquals(CONSTRAINTS, notes);
        assertTrue(errata.contains("None so far"));
        assertTrue(xml.contains("xml-names-20091208"));
        assertTrue(xml.contains("<month>December</month>"));
        assertTrue(xml.contains("<year>2009</year>"));

        var tokens = annotations(TOKEN, root);
        var clauses = annotations(CLAUSE, root);
        for (String id : productions) {
            String lhs = id.substring("NT-".length());
            assertTrue(tokens.contains(lhs), "missing token " + lhs);
        }
        for (String id : notes) {
            assertTrue(clauses.contains(id), "missing constraint " + id);
        }

        try (Stream<Path> paths = Files.list(root.resolve("ontology"))) {
            for (Path path : paths.filter(p -> p.toString().endsWith(".ttl")).toList()) {
                String text = Files.readString(path, StandardCharsets.UTF_8);
                assertFalse(text.contains(SGML_IMPORT), path.getFileName() + " imports the SGML ontology");
                assertFalse(text.contains("Frobnostication"), path.getFileName().toString());
                assertFalse(text.contains("Cheaper by the Dozen"), path.getFileName().toString());
            }
        }
    }

    @Test
    void extractorWritesGitignoredText() throws Exception {
        var root = OntologyLayout.ROOT;
        SpecExtractor.extract(root);
        var rec = Files.readString(root.resolve("extracted/xml-names-10-3e.txt"), StandardCharsets.UTF_8);
        var errata = Files.readString(root.resolve("extracted/xml-names-errata.txt"), StandardCharsets.UTF_8);
        assertTrue(rec.contains("namespace-well-formed"));
        assertTrue(rec.contains("NCName"));
        assertFalse(rec.contains("<prod"));
        assertTrue(errata.contains("None so far"));
    }

    private static String stripComments(String xml) {
        return COMMENT.matcher(xml).replaceAll("");
    }

    private static Set<String> ids(Pattern pattern, String text) {
        var found = new HashSet<String>();
        Matcher matcher = pattern.matcher(text);
        while (matcher.find()) found.add(matcher.group(1));
        return found;
    }

    private static Set<String> annotations(Pattern pattern, Path root) throws Exception {
        var found = new HashSet<String>();
        try (Stream<Path> paths = Files.walk(root.resolve("ontology"))) {
            for (Path path : paths.filter(p -> p.toString().endsWith(".ttl")).toList()) {
                String name = path.getFileName().toString();
                if (name.equals("clauses.ttl") || name.equals("coverage.ttl") || name.equals("smoke-test.ttl")) {
                    continue;
                }
                Matcher matcher = pattern.matcher(Files.readString(path, StandardCharsets.UTF_8));
                while (matcher.find()) found.add(matcher.group(1));
            }
        }
        return found;
    }
}
