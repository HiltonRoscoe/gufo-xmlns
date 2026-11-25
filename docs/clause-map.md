# Clause-to-phase map

Namespaces in XML 1.0 (Third Edition), W3C Recommendation 8 December 2009.
The latest URI `https://www.w3.org/TR/REC-xml-names/` serves that edition.
Pinned copies: `references/REC-xml-names-20091208.html`, `references/REC-xml-names-latest.html`, `references/xml-names-10-3e.xml`.
Errata page: `references/xml-names-errata.html` (3 August 2009). It lists no errors.

## What is in force

- The normative text is the Third Edition of 8 December 2009. That edition already incorporates the errata known at publication.
- The errata page records no correction. Nothing amends this edition.
- Appendix D (non-normative) says the grammar is aligned with every edition of XML 1.0, including the Fifth Edition. This ontology imports the Fifth Edition ontology `https://hiltonroscoe.com/ns/gufo/xml#` for that reason. The recommendation's undated XML citation is still a citation of XML 1.0.

## How this ontology refers to XML 1.0

Decided before any axiom. Namespace IRI: `https://hiltonroscoe.com/ns/gufo/xmlns#`. Prefix: `xmlns`.

| Construct | Relation | Where it is written |
|---|---|---|
| XML document | Narrowing. `xmlns:NamespaceWellFormedDocument` is a `gufo:SubKind` of `xml1:Document`. A namespace-well-formed document is XML-well-formed. An XML document is not thereby namespace-well-formed. | `ontology/conformance.ttl` |
| Element | Narrowing. `xmlns:NamespaceWellFormedElement` is a `gufo:SubKind` of `xml1:Element`. It still has one XML element type. The expanded name is an additional object, not a replacement type. | `ontology/using.ttl` |
| Attribute | Narrowing. Namespace declarations and ordinary attributes are disjoint `gufo:SubKind`s of `xml1:Attribute`. Declarations are reserved attributes. | `ontology/declarations.ttl`, `ontology/using.ttl` |
| Name | Narrowing. `xmlns:NCName` and `xmlns:QName` are subclasses of `xml1:Name`. A name with two colons stays an XML name and is neither. | `ontology/declarations.ttl`, `ontology/names.ttl` |
| Start-tag, end-tag, empty-element tag, document type declaration, element declaration, attribute-list declaration, attribute definition, content particle, mixed content | Narrowing subclasses. The namespace productions match a subset of the XML productions. | `ontology/using.ttl` |
| PI target, entity name, notation name | Narrowing, only inside a namespace-well-formed document. The XML classes still allow a colon. | `ontology/conformance.ttl` |
| Processor, validating processor | Narrowing `gufo:SubKind`s. A namespace-aware processor reports namespace violations. Checking that a namespace name matches URI syntax is not required. | `ontology/conformance.ttl` |
| Well-formedness constraint | Different identity. `xmlns:NamespaceConstraint` is disjoint with `xml1:WellFormednessConstraint`. A namespace constraint does not apply to every XML-well-formed document. | `ontology/foundational.ttl` |
| Fatal error | Different identity. A reserved prefix other than `xml` and `xmlns` is not a fatal error. The recommendation says a processor reports namespace violations; it does not say the processor must stop. | `ontology/declarations.ttl`, `ontology/conformance.ttl` |
| Element type vs expanded name | Different identity. `xmlns:ExpandedName` is not a subclass of `xml1:ElementType`. | `ontology/concepts.ttl` |
| XML 1.0 recommendation, RFC 2119, RFC 3986, RFC 2141, RFC 3629 | Citation. Individuals of `xmlns:ReferencedDocument`. The construct rows above are the imports. | `ontology/conformance.ttl` |
| First-edition errata, second-edition errata, relative-URI ballot | Citation. They are not errata of this edition. | `ontology/appendices-abox.ttl` |
| gUFO | Import | Every core module |
| SGML | Not used. No module imports `https://hiltonroscoe.com/ns/gufo/sgml#`. | |
| Infoset | Not owned here. An expanded name is the pair this recommendation defines. | |

Parent axioms that remain true of the narrowed classes: a document has one root element and one document type; an element has one element type; an attribute is an intrinsic mode of an element; a qualified name and an NCName are XML names; the PI target spelled `xml` stays forbidden; a processor is disjoint from an application.

A namespace constraint is not given the XML axiom "applies to every well-formed document", because that axiom is false here.

## Phases

| Phase | Module | Leaves |
|---|---|---|
| P0 | `ontology/smoke-test.ttl` | Gate smoke. Not a spec clause. |
| P1 | `ontology/foundational.ttl` | 1.0, 1.1 |
| P2 | `ontology/concepts.ttl` | 2.1, 2.2, 2.3 |
| P3 | `ontology/declarations.ttl` | 3, NT-1, NT-2, NT-3, NT-4, xmlReserved |
| P4 | `ontology/names.ttl` | 4, NT-7, NT-8, NT-9, NT-10, NT-11 |
| P5 | `ontology/using.ttl` | 5, NT-12–NT-21, nsc-NSDeclared, nsc-NoPrefixUndecl |
| P6 | `ontology/applying.ttl` | 6.1, 6.2, 6.3, nsc-AttrsUnique |
| P7 | `ontology/conformance.ttl` | 7, 8, A, ERRATA |
| P8 | `ontology/appendices.ttl` | B, C, D, E, F, NT-5, NT-6 |

Sections 2 and 6 have no text of their own. They are not leaves. Their children are the leaves.

## Leaf rules

- A numbered section with no child section is a leaf.
- The opening of section 1 is a leaf (`1.0`) because it states what the mechanism does. Section 1.1 is a leaf.
- Each grammar production is a leaf. Display numbers follow the recommendation: 1–4 and 7–21 are normative; 5 and 6 are the orphaned productions in appendix F.
- Each namespace constraint is a leaf: `xmlReserved`, `nsc-NSDeclared`, `nsc-NoPrefixUndecl`, `nsc-AttrsUnique`.
- Appendix E names contributors and states no language construct. It is `recorded`.
- Appendix C states that the appendix was deleted. That fact is an individual, so the leaf is `encoded`.
- Productions 5 and 6 are encoded as orphaned productions. They are not the normative definition of `NCName`.
- There is no numeric limit in this recommendation.

## Type / token

Element types and document types stay the XML powertypes. This recommendation does not declare a new powertype for them. An expanded name is an abstract individual, not an element type. Closed sets (the RFC 2119 words used in section 1.1, and the attribute kinds whose values must be colon-free) are enumerations. gUFO 1.0.0 has no UFO-C categories. The recommendation, the errata list, and referenced documents specialize `gufo:Object`.

Namespace scoping, default inheritance, and expanded-name uniqueness of attributes are tree constraints. They are SHACL shapes. OWL states the subclass facts and the reserved-prefix locks.
