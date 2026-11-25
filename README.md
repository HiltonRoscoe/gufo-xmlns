# gUFO-XMLNS

An OWL 2 DL model of Namespaces in XML 1.0. The domain is the recommendation: expanded names, namespace declarations, qualified names, and the namespace constraints. A concrete document is an individual of those classes. This ontology is not a document validator.

## Edition

W3C Recommendation Namespaces in XML 1.0 (Third Edition), 8 December 2009.
The latest URI `https://www.w3.org/TR/REC-xml-names/` serves that edition.
Pinned copies: `references/REC-xml-names-20091208.html`, `references/REC-xml-names-latest.html`, `references/xml-names-10-3e.xml`, `references/xml-names-errata.html`.

The errata list of 3 August 2009 records no correction. Nothing amends this edition. Namespace names stay URI references. They are not upgraded to IRIs.

Namespace: `https://hiltonroscoe.com/ns/gufo/xmlns#`. Turtle prefix: `xmlns`.

## XML 1.0

Core modules import gUFO and `https://hiltonroscoe.com/ns/gufo/xml#` (the Fifth Edition ontology). They do not import `https://hiltonroscoe.com/ns/gufo/sgml#`.

A namespace-well-formed document, element, attribute, name, tag, and declaration production is a narrowing of the XML class. An expanded name is not an element type. A namespace constraint is not an XML well-formedness constraint. A reserved prefix other than `xml` and `xmlns` is not a fatal error. The processor reports namespace violations and is not required to check URI syntax.

The recommendation cites XML 1.0 without an edition. This ontology uses the Fifth Edition ontology because appendix D aligns the grammar with that edition, including `NCName` as `Name` minus colon.

`docs/clause-map.md` records the relation chosen for each construct.

## Gate

The gate is `com.hiltonroscoe.gufo:gufo-harness` 0.1.0-SNAPSHOT. Install the sibling `gufo-coverage` repository, then `gufo-harness`, before `.\mvnw.cmd test`. This repository does not vendor gUFO. Coverage terms are `https://hiltonroscoe.com/ns/gufo/coverage#` (`cov`). Clause and coverage individuals stay in this namespace. The spine declares `cov:clauseNumber` and does not import the coverage vocabulary.

OWL 2 DL profile, HermiT consistency and coherence, gUFO SHACL, competency questions, and a coverage entry for every leaf in `ontology/clauses.ttl`. Nearest-ancestor scope, default inheritance, namespace-name identity, and attribute expanded-name uniqueness are SHACL shapes. Integration coverage is the global check.

```
.\mvnw.cmd test
```

or `ci\gate.ps1`. On PowerShell, quote a comma-separated `-Dtest` value.

When the gate fails, `skills/ontology-inconsistency-triage/SKILL.md` classifies the inconsistency. Class 1 is a modeling error and is fixed without asking. Class 2 is a specification ambiguity: the recommendation, the errata, and public discussion are checked, then the work stops with options. Class 3 is any other cause that cannot be fixed unaided, and the work stops with options. Only Class 1 continues unaided.

Definitions in the Turtle are original wording. `xmlns:specQuote` is declared and unused. Appendix E names contributors and is recorded rather than axiomatized.

## Repository structure

```
references/                         Pinned recommendation and errata
  REC-xml-names-20091208.html
  REC-xml-names-latest.html
  xml-names-10-3e.xml
  xml-names-errata.html
extracted/                          Extracted text (gitignored; regenerated)
ontology/
  smoke-test.ttl                    Phase 0
  foundational.ttl                  Phase 1 T-box
  foundational-abox.ttl
  concepts.ttl                      Phase 2 T-box
  concepts-abox.ttl
  declarations.ttl                  Phase 3 T-box
  declarations-abox.ttl
  names.ttl                         Phase 4 T-box
  names-abox.ttl
  using.ttl                         Phase 5 T-box
  using-abox.ttl
  applying.ttl                      Phase 6 T-box
  applying-abox.ttl
  conformance.ttl                   Phase 7 T-box
  conformance-abox.ttl
  appendices.ttl                    Phase 8 T-box
  appendices-abox.ttl               Appendix citations
  closure.ttl                       Import closure of the T-boxes
  clauses.ttl                       Leaf manifest
  coverage.ttl                      One entry per leaf
cq/                                 One competency-question catalog per phase
tests/shacl/xmlns-shapes.ttl        Namespace shapes
docs/clause-map.md                  Clause-to-phase map
skills/ontology-inconsistency-triage/SKILL.md
ci/gate.ps1                         Gate runner
src/main/java/com/hiltonroscoe/gufo/xmlns/        Extractor
src/test/java/com/hiltonroscoe/gufo/xmlns/        Phase, integration, and edition-pin tests
pom.xml, mvnw, mvnw.cmd
```

## CI

GitHub Actions runs the same gate on every pull request and push to `main` (`gate / gate` is the required check). Local: `.\ci\gate.ps1` — identical to what CI runs. `ci\upstream.lock` pins this repository's upstreams; `ci\sync-deps.ps1` syncs local siblings to the pins.
