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

## Event-B

Read with `skills/eventb-spec-reading/SKILL.md` against the Third Edition under `references/`. `gufo-markup` has no Event-B model; its README on `main` records that it stays unrefined. This ontology imports markup and does not import a markup theory. `gufo-xml1.0` `main` at `7cf79420a84b4269eefcb16cccf55d3fd5778bee` discharges every proof obligation of the XML refinement. This ontology imports `https://hiltonroscoe.com/ns/gufo/xml#`. Those machines are not restated here. A carrier is a class declared in the module that declares the clause’s term, or in a document that module imports. SGML, the Infoset, Namespaces 1.1, and any later specification are not imported.

No sentence is a transition. The edition never distinguishes the state before an event from the state after it, and it never enables an event only in some states. Scope, default inheritance, and attribute uniqueness are regions of one document: the declaration, the element, and the names are present together. `docs/clause-map.md` records them as tree constraints, and `tests/shacl/xmlns-shapes.ttl` checks them. A phase would contradict that reading. There is no `eventb/` directory, no Camille text, and no coverage registry. The OWL modules and the SHACL shapes are the whole formalization, so this repository generates no proof obligations.

| Clause | Reading |
|---|---|
| 1.0 | `xmlns:NamespaceMechanism` is a kind of object: the method that assigns expanded names. The assignment is the correspondence in 6.1 and 6.2. The recommendation and the documents it cites are publications present together. |
| 1.1 | A namespace constraint is a constraint, disjoint from `xml1:WellFormednessConstraint`. A production here matches a subset of the XML production of the same name. The six RFC 2119 words are a closed enumeration. |
| 2.1 | A namespace has one namespace name. An expanded name is one namespace slot and one local name. A name in no namespace uses `xmlns:AbsentNamespaceName`, which is not the empty string. Qualified names are the form written in the document; the expanded name stays a second object. Declarations are scoped by the elements that carry them, which is the shape in 6.1. “Recognize and act” names no before-state and no after-state; the act is that correspondence. |
| 2.2 | The empty string is not a namespace name. A relative URI reference is deprecated and remains a namespace name. Deprecation fixes no after-state. |
| 2.3 | Two namespace names are identical exactly when their character sequences are identical. Comparison is case-sensitive and does not encode or decode percent-escapes. That is `xmlns:identicalTo`, checked by `xmlns:NamespaceNameIdentity`. The value compared is the normalized attribute value. Character and entity replacement before that comparison is XML attribute-value normalization, already discharged in `gufo-xml1.0`, and this ontology does not restate it. |
| 3 | A namespace declaration is a reserved attribute, a subkind of `xml1:Attribute`. Supplying it by default is XML attribute defaulting, already discharged, and this sentence adds only that these attributes are attributes. A prefixed declaration binds one prefix to one namespace name. A default declaration’s value is a namespace name or the empty string. The `xml` and `xmlns` bindings hold by definition and are not declaration attributes. |
| NT-1–NT-4 | `NSAttName`, `PrefixedAttName`, `DefaultAttName`, and `NCName` are grammar. `NCName` is an XML name with the colon removed. |
| xmlReserved | `xml` is bound only to the XML namespace name and may be declared or not; the binding does not change. `xmlns` is not declared. Neither namespace name is the default, and no other prefix is bound to them. Those combinations are unsatisfiable. Other prefixes that begin with the letters x-m-l should be avoided; a processor must not treat that use as a fatal error. `xmlns:NonFatalReservedPrefixUse` is disjoint from `xml1:FatalError`, so a stop would contradict the ontology. The fatal-error stop stays the XML machine. |
| 4, NT-7–NT-11 | A qualified name is a prefixed name or an unprefixed name, a subclass of `xml1:Name`, with at most one colon. The prefix is a placeholder for a namespace name. Advice that an application should use the namespace name outside the document determines no after-state. |
| 5, NT-12–NT-21 | An element keeps one element type and one expanded name, and both are present. An ordinary attribute and a namespace declaration are disjoint attributes. DTD validation matches the qualified name as written and does not expand it. The tag and declaration productions narrow the XML productions. Content particles are a shape. |
| nsc-NSDeclared | A prefix other than `xml` or `xmlns` is declared on the element or an ancestor. The declaration and the use are present together. The nearest ancestor is a tree constraint (`xmlns:PrefixInScope`). The shape is not a phase. |
| nsc-NoPrefixUndecl | A prefixed declaration’s value is not empty. The bound value is a namespace name, and the empty string is disjoint from that class. |
| 5, external default | If operation with applications that do not read an external default is required, the declaration is in the instance or the internal subset. The edition allows both places and does not pick one. The unread external default is XML’s declaration cutoff, already discharged, and is not restated. |
| 6.1 | A prefix declaration’s scope runs from its start-tag through the matching end-tag, or the tag itself when the element is empty, excluding an inner declaration of the same name. The declaration applies to names in that region whose prefix matches. The expanded name’s namespace is that binding, a functional link on individuals present together. |
| 6.2 | A default declaration has the same kind of scope. It applies to unprefixed element names and not to unprefixed attribute names (`xmlns:noNamespaceName`). No default in scope means the namespace name has no value. An empty default has that same effect inside the scope: `xmlns:effectiveDefault` is the absent namespace name. `xmlns:DefaultingShape` checks the region. The shape is not a phase. |
| 6.3, nsc-AttrsUnique | One tag does not carry two attributes with the same lexical name or the same expanded name. The attributes are present together. `xmlns:AttributesUnique` checks that. A default namespace does not move an unprefixed attribute into that namespace. |
| 7 | A conforming document is XML-well-formed, so `xmlns:NamespaceWellFormedDocument` is a subkind of `xml1:Document`, and its names match `QName` or `NCName` as this edition states. Namespace-valid adds XML validity. Colon counts follow from those grammars. XML well-formedness and validity stay the XML machines. |
| 8 | A namespace-aware processor reports violations of namespace well-formedness. The edition does not say what differs after the report, and it does not enable or disable a later event. `xmlns:NamespaceWellFormednessViolation` is disjoint from `xml1:FatalError`. Checking that a namespace name matches URI syntax is not required and has no after-state, so it is not refined. A namespace-validating processor also reports namespace-validity violations; that is the subclass, and it does not specialize `xml1:ValidatingProcessor`. |
| A | Normative citations name documents. Naming one does not import its classes. |
| ERRATA | The errata list records no correction and amends nothing. |
| B | The first-edition errata, the second-edition errata, and the relative-URI ballot are citations. They do not amend this edition. |
| C | The internal-structure appendix was deleted and contributes no classes. |
| D | The grammar was aligned with every XML 1.0 edition, including the fifth. That is why the imported name production is the fifth-edition one. |
| E | Contributors. No construct. The coverage leaf is `recorded`. |
| F, NT-5, NT-6 | The two orphaned productions are not normative and are disjoint from the normative productions. |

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
