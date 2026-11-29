# 03 — THEORY OF COMPUTATION (CS3103-1)

**Institution:** NMAM Institute of Technology, Nitte (Off-Campus Centre)
**Semester:** V Sem B.Tech (CBCS), CSE
**SEE pattern:** 100 marks — Part A 20 MCQ × 1 = 20; Part B 5 full questions × 16 = 80.
**Printed rule (Dec 2025):** "Answer Five full questions choosing **One full question from each Unit**." There are only three units and eight questions (Q1–Q3 Unit I, Q4–Q6 Unit II, Q7–Q8 Unit III), so this instruction is **internally inconsistent**. The only workable reading is 2 + 2 + 1 (as in OS/CNC). **Flag this to the invigilator on the day**; plan for 2+2+1.

---

## A. RESOURCE INVENTORY (TOC)

| # | File | Type | What it actually is | Status |
|---|------|------|---------------------|--------|
| 1 | `toc .pdf` (4 pp) | **A. Actual PYQ (SEE)** | CS3103-1 SEE **December 2025**, full paper: 20 MCQ + Q1–Q8 | Fully read |
| 2 | `toc.jpg` + `toc2.jpg` | **A. Actual PYQ (MSE)** | CS3103-1 MSE-2 **November 2025**, pp.1–2 | Fully read |
| 3 | `WhatsApp Image 2026-09-12 at 18.43.36.jpeg` | **A. Actual PYQ (MSE)** — **duplicate photo** | Same MSE-2 Nov 2025, p.1 | Duplicate (same content as `toc.jpg`) |
| 4 | `WhatsApp Image 2026-09-12 at 18.43.37.jpeg` | **A. Actual PYQ (MSE)** | Same MSE-2 Nov 2025, p.2 (DFA figure + Q2–Q4) | Fully read |
| 5 | `WhatsApp Image 2026-11-28 at 13.01.54.jpeg` | **A. Actual PYQ (MSE)** | CS3103-1 MSE-1 **September 2026**, p.1 | Fully read |
| 6 | `WhatsApp Image 2026-11-28 at 13.02.07.jpeg` | **A. Actual PYQ (MSE)** | Same MSE-1 Sep 2026, p.2 | Fully read |
| 7 | `WhatsApp Image 2026-11-28 at 13.00.10.jpeg` | **A. Actual PYQ (MSE)** | CS3103-1 MSE-2 **November 2026**, p.1 | Fully read |
| 8 | `WhatsApp Image 2026-11-28 at 13.00.38.jpeg` | **A. Actual PYQ (MSE)** | Same MSE-2 Nov 2026, p.2 (DFA transition table + Q3–Q4) | Fully read |

**No handwritten TOC question list and no official faculty list exist in the original workspace.** TOC evidence in the 49 files is *papers only*.

### GitHub supplement — peer lists (Category C)
Two handwritten TOC pages were extracted from `vardhan23v/sem5`. One is an `MSE-1` topic list: DFA/NFA/RE definitions, DFA/NFA construction, divisibility, **lazy evaluation**, NFA→DFA, ε-closure, RE writing, ε-NFA, state elimination. The other contains DFA design problems and RE→NFA conversions. Every item already appears in the paper-derived table below; they add **corroboration, not new topics**. Two TOC PDFs in the repo (`TOC MSE1.pdf`, 103 pp; `TOC MSE-2 notes.pdf`, 24 pp) are **handwritten notes, not question papers**, so they add no frequency evidence. See `08_GITHUB_SUPPLEMENT.md`.

### Duplicate handling
`toc.jpg` and `WhatsApp Image 2026-09-12 at 18.43.36.jpeg` are two photos of the same page — counted **once**. `toc2.jpg` and `...18.43.37.jpeg` are likewise the same page.

---

## B. OBSERVED PAPER PATTERN

**SEE (Dec 2025):**

| Unit | Questions | Internal split | Marks each |
|---|---|---|---|
| Unit I | Q1, Q2, Q3 | 8+8 / 8+4+4 / 8+8 | 16 |
| Unit II | Q4, Q5, Q6 | 8+4+4 / 8+4+4 / 8+4+4 | 16 |
| Unit III | Q7, Q8 | 8+8 / 8+8 | 16 |

Attempt 5 of 8 (presumably 2+2+1). Total 80.

**MSE (20 marks):** 4 MCQ × 1 + 2 descriptive × 8. One full question per unit; each full question is usually a single 8-mark construction or two 4-mark parts.

**Very important pattern:** every descriptive question is **construction-heavy**. There is essentially no pure "explain in detail" question worth 8 marks without a construction, derivation, table, or proof attached. The paper rewards *worked procedures*.

---

## C. QUESTION REGISTER — DECEMBER 2025 SEE

| Q | Question (normalised) | Unit | Marks | Type |
|---|---|---|---|---|
| A1 | Application of finite automata (compiler design / grammar parsers / text search / all) | I | 1 | MCQ |
| A2 | In NFA, the dead-end non-final state is called (REJECT) | I | 1 | MCQ |
| A3 | Application of FSM (communication link / adder / stack) | I | 1 | MCQ |
| A4 | Number of tuples in extended NFA (5) | I | 1 | MCQ |
| A5 | A finite automaton recognizes (regular language) | I | 1 | MCQ |
| A6 | Why NFA is "non-deterministic" | I | 1 | MCQ |
| A7 | Extended transition function notation δ̂(q,w) | I | 1 | MCQ |
| A8 | ε + RR* = ? (R*) | I | 1 | MCQ |
| A9 | Regular grammar vs CFG relation (regular ⊂ CFG) | I/II | 1 | MCQ |
| A10 | CFG is ambiguous if (more than one leftmost or rightmost derivation) | II | 1 | MCQ |
| A11 | Strings not belonging to (ba + baa)*aaba | I | 1 | MCQ |
| A12 | Purpose of state elimination method (FA → RE) | I | 1 | MCQ |
| A13 | FALSE statement about epsilon closure | I | 1 | MCQ |
| A14 | Which grammar is ambiguous (S→SS\|a) | II | 1 | MCQ |
| A15 | Grammar in Chomsky Normal Form | III | 1 | MCQ |
| A16 | PDA not stopping in accepting state and stack non-empty → rejected | II | 1 | MCQ |
| A17 | Halting states of a TM (accept and reject) | III | 1 | MCQ |
| A18 | Number of tuples in TM definition (7) | III | 1 | MCQ |
| A19 | In one move a TM may (change state / write / move head / all) | III | 1 | MCQ |
| A20 | TM is the machine format of ___ language (Type 0) | III | 1 | MCQ |
| 1a | Convert the given NFA to DFA (figure: q0 →a q1, q0 →a q2, q2 loop a,b, q1 final) | I | 8 | **Construction** |
| 1b | Define with example: NFA, regular language, length of a string, power of an alphabet | I | 8 | Definitions |
| 2a | Define DFA; design DFA for (i) strings without three consecutive b's; (ii) binary numbers divisible by 3 | I | 8 | **Construction** |
| 2b | Differences between DFA, NFA and ε-NFA | I | 4 | Table |
| 2c | Prove L = {0ᵏ1²ᵏ} is not regular | I | 4 | **Proof (pumping lemma)** |
| 3a | Define regular expression; write RE for 4 languages (start with a, no consecutive b; no substring 01; at least one 0 and one 1; every 0 immediately followed by 11) | I | 8 | **Construction** |
| 3b | For the given ε-NFA: compute ε-closure of each state; convert to DFA | I | 8 | **Construction** |
| 4a | Define distinguishable/indistinguishable states; minimise the given DFA using table filling | I/II | 8 | **Construction** |
| 4b | What is ambiguous grammar? Check whether G: S→SS\|a\|b is ambiguous for w = abba | II | 4 | **Derivation** |
| 4c | Define PDA; acceptance by final state vs empty stack | II | 4 | Theory |
| 5a | Define CFG; give CFGs for 4 languages (≥3 ones; w=wᴿ and even; odd length with middle 0; more a's than b's) | II | 8 | **Construction** |
| 5b | Design PDA for {aⁿbⁿ \| n≥1} | II | 4 | **Construction** |
| 5c | Grammar S→AbB, A→aA\|ε, B→aB\|bB\|ε: LMD, RMD, parse tree for "aabab" | II | 4 | **Derivation** |
| 6a | PDA for {aⁿb²ⁿ \| n≥1}; show instantaneous description on "aaabbbbbb" | II | 8 | **Construction + ID** |
| 6b | Explain table-filling algorithm and steps to minimise an automaton | I/II | 4 | Algorithm |
| 6c | Prove regular languages are closed under union and reversal | I | 4 | **Proof** |
| 7a | Grammar S→AAA\|B, A→aA\|B, B→ε: obtain CNF | III | 8 | **Algorithm** |
| 7b | Working of a basic TM with diagram; design TM for {wwᴿ \| w∈(a+b)*} | III | 8 | **Construction** |
| 8a | Design TM for {0ⁿ1ⁿ2ⁿ \| n≥1}; show moves for "001122" | III | 8 | **Construction + trace** |
| 8b | Useless productions; eliminate ε, unit and useless productions from given grammar | III | 8 | **Algorithm** |

---

## D. QUESTION REGISTER — MSEs

### MSE-1, September 2026
| Q | Question | Marks |
|---|---|---|
| MCQ 1–4 | Transition function of DFA (Q×Σ→Q); FA recognizes regular language; DFA language identification from figure; ε+RR* | 4×1 |
| 1a | Define DFA; construct DFA for (i) {awa : w∈(a+b)*}; (ii) strings of 0,1,2 beginning with 0, odd number of 1's, ending with 2; (iii) even number of a's and even number of b's | 8 |
| 2a | Convert the given ε-NFA to DFA (transition table p,q,r,s) | 4 |
| 2b | DFA for binary strings divisible by 3; find δ̂(q0,1111) | 4 |
| 3a | Define regular expression; RE for (i) {aⁿbᵐ : n≥1, m≥1, nm≥3}; (ii) strings not ending with ba | 4 |
| 3b | Convert the given automaton to RE using state elimination | 4 |
| 4a | Convert RE to NFA with ε: (a*+b*+c*)abb; (a+b)*aa(a+b)* | 4 |
| 4b | Convert NFA to DFA using lazy evaluation (table p,q,r) | 4 |

### MSE-2, November 2025
| Q | Question | Marks |
|---|---|---|
| MCQ 1–4 | String generated by grammar; ambiguous grammar; CFG representation; FA vs PDA difference (stack) | 4×1 |
| 1 | Build the minimised DFA using the table-filling algorithm (given 5-state DFA) | 8 |
| 2 | Define CFG; design CFG for (i) aⁿbⁿ n≥0; (ii) strings of a's and b's with length a multiple of 3; (iii) 0ⁿ n≥1; (iv) strings with at least one a or at least one b | 8 |
| 3a | Check ambiguity by constructing parse trees and derivation steps for "aaabbabbba" | 4 |
| 3b | Show grammar S→iCtS \| iCtSeS \| a, C→b is ambiguous for w = ibtiibtaea | 4 |
| 4 | Design PDA for balanced parentheses ( ), [ ], { }; give IDs for {00(())} | 8 |

### MSE-2, November 2026
| Q | Question | Marks |
|---|---|---|
| MCQ 1–4 | Instantaneous description meaning; property NOT true of strings from S→aSa\|bSb\|a\|b; CFL not closed under (complementation); FA vs PDA difference | 4×1 |
| 1a | Ambiguous grammar E→E+E\|E*E\|(E)\|id: construct unambiguous right-associative grammar; derive (id+id)*id by LMD, RMD; parse tree | 8 |
| 2a | From the given DFA transition table (A–I): draw distinguishability table; construct minimum-state DFA | 8 |
| 3a | Define CFG; grammar for (i) 0ᵐ1ⁿ2ᵐ; (ii) aⁱbʲcᵏ with j=i+k; (iii) aⁱbʲcᵏ with i=j+k; (iv) aⁿbⁿ | 8 |
| 4a | Define PDA; PDA for {wcwᴿ : w∈{a,b}*}; IDs for "ababcaba" | 8 |

---

## E. REPEAT / REWORD ANALYSIS

Distinct TOC papers: **4** (SEE Dec 2025, MSE-2 Nov 2025, MSE-1 Sep 2026, MSE-2 Nov 2026).

| Concept | Papers | Form |
|---|---|---|
| **DFA construction for a language** | 4/4 | 4–8 marks; different languages each time |
| **NFA/ε-NFA → DFA** | 3/4 (SEE Q1a, MSE-1 Q2a, MSE-1 Q4b) | 4–8 marks, table method |
| **DFA minimisation (table filling)** | 3/4 (SEE Q4a, MSE-2 Nov-25 Q1, MSE-2 Nov-26 Q2a) | 8 marks, **near-identical task** |
| **Regular expressions (write or convert)** | 3/4 | 4–8 marks |
| **CFG design for given languages** | 3/4 | 8 marks |
| **Ambiguity check** | 3/4 | 4–8 marks, parse trees |
| **LMD / RMD / parse tree** | 2/4 | 4–8 marks |
| **PDA design** | 3/4 | 4–8 marks + IDs |
| **PDA instantaneous descriptions** | 2/4 | part of PDA question |
| **CNF conversion** | 1 (SEE Q7a) | 8 marks |
| **Useless/ε/unit production elimination** | 1 (SEE Q8b) | 8 marks |
| **Turing machine design** | 1 (SEE Q7b, Q8a — twice in one paper) | 8 marks each |
| **Pumping lemma (non-regularity)** | 1 (SEE Q2c) | 4 marks |
| **Closure properties** | 1 (SEE Q6c) | 4 marks |
| **DFA/NFA/ε-NFA differences** | 1 (SEE Q2b) + MCQ | 4 marks |

### Exact vs conceptual
- **Near-exact repeats:** DFA minimisation by table filling (3 papers, same procedure); NFA→DFA (3 papers); CFG design (3 papers); PDA design (3 papers).
- **Conceptual repeats:** ambiguity (different grammars), regular expressions (different languages).
- **One-off so far:** CNF, useless productions, TM design, pumping lemma, closure properties. These are **not safe to skip** — they are the entire Unit III, and Unit III is compulsory.

---

## F. UNIT-WISE PRIORITY TABLE

### UNIT I — Finite automata & regular languages (~32 marks)

| Priority | Topic & subtopics | Appearances | Format | Confidence |
|---|---|---|---|---|
| **A** | **DFA construction** — design from a language description; trap/dead state; divisibility; parity; substring conditions | 4/4 | 4–8 marks | **Very high** |
| **A** | **NFA → DFA (subset construction)** — transition table, ε-closure, lazy evaluation | 3/4 | 4–8 marks | **Very high** |
| **A** | **DFA minimisation** — distinguishability table, table-filling algorithm, equivalent states, merged DFA | 3/4 | 8 marks | **Very high** |
| **A** | **Regular expressions** — write RE for a language; RE → NFA (Thompson); automaton → RE (state elimination) | 3/4 | 4–8 marks | **Very high** |
| **B** | **Formal definitions** — DFA 5-tuple, NFA, ε-NFA, extended transition function, language of an FA | 2/4 + MCQs | 4–8 marks | High |
| **B** | **DFA vs NFA vs ε-NFA** — differences table | 1 + MCQs | 4 marks | High |
| **B** | **Pumping lemma** — prove a language non-regular | 1 | 4 marks | Medium-high |
| **B** | **Closure properties** — union, concatenation, star, complement, reversal, intersection | 1 + MCQ | 4 marks | Medium-high |
| **C** | Applications of FA, FSM (adder, communication link) | MCQs | 1 mark | Medium |
| **C** | Moore/Mealy machines | not seen | — | Low |

### UNIT II — CFG, PDA (~32 marks)

| Priority | Topic & subtopics | Appearances | Format | Confidence |
|---|---|---|---|---|
| **A** | **CFG design** for a given language — balanced, equal counts, palindromes, arithmetic expressions | 3/4 | 8 marks | **Very high** |
| **A** | **Ambiguity** — definition, two parse trees, two LMDs/RMDs, unambiguous equivalent grammar | 3/4 | 4–8 marks | **Very high** |
| **A** | **Derivations & parse trees** — LMD, RMD, yield, derivation tree | 2/4 | 4–8 marks | **Very high** |
| **A** | **PDA design** — 7-tuple, stack alphabet, transition function, diagram | 3/4 | 4–8 marks | **Very high** |
| **A** | **Instantaneous descriptions (IDs)** — trace a string through a PDA | 2/4 | part of 8 marks | High |
| **B** | **PDA acceptance** — final state vs empty stack; equivalence | 1 + MCQ | 4 marks | High |
| **B** | **CFG ↔ PDA** equivalence (conversion) | not directly asked | — | Medium |
| **C** | Derivation ambiguity vs inherent ambiguity | not seen | — | Low |
| **C** | Ogden's lemma, CYK | not seen | — | Low |

### UNIT III — CFG simplification & Turing machines (16 marks, compulsory 1 of 2)

| Priority | Topic & subtopics | Appearances | Format | Confidence |
|---|---|---|---|---|
| **A** | **Turing machine design** — 7-tuple, transition diagram/table, moves for a given string | 2 (both Q7b and Q8a in Dec-2025) | 8 marks each | **Very high** |
| **A** | **CNF conversion** — eliminate ε, unit, useless; then convert to CNF | 1 + MCQ | 8 marks | High |
| **A** | **Useless production elimination** — generating and reachable symbols | 1 | 8 marks | High |
| **B** | TM working, halting states, configuration/moves | 1 + MCQs | 4–8 marks | High |
| **B** | Chomsky hierarchy, Type 0–3 languages | MCQs | 1 mark | Medium |
| **C** | GNF, TM variants (multi-tape, non-deterministic) | not seen | — | Low |
| **C** | Decidability, halting problem, reducibility | not seen | — | Low |

---

## G. MUST-PREPARE QUESTIONS (TOC)

1. **DFA minimisation by table filling** — 3 of 4 papers. Be able to go from a transition table to distinguishability table to merged states to the final diagram.
2. **NFA → DFA** — subset construction with a clean table; include ε-closure when ε moves exist.
3. **DFA construction** for: strings not containing a substring, divisibility by 3, even/odd counts, start/end conditions. Practise 10 languages.
4. **Regular expression writing** for a described language, and **RE → NFA** (Thompson construction).
5. **Automaton → RE by state elimination** — including the generalised transition formula.
6. **CFG design** for: aⁿbⁿ, aⁿbᵐ (n≠m), palindromes, equal a's and b's, arithmetic expressions, 0ᵐ1ⁿ2ᵐ.
7. **Ambiguity check** — draw two distinct parse trees for one string; then produce an unambiguous grammar.
8. **LMD, RMD, parse tree** for a given grammar and string.
9. **PDA design** for: aⁿbⁿ, aⁿb²ⁿ, wcwᴿ, balanced brackets; then give IDs.
10. **TM design** for: wwᴿ, 0ⁿ1ⁿ2ⁿ, aⁿbⁿ; show the move sequence for a short string.
11. **CNF conversion** — full 4-step pipeline.
12. **Eliminate ε, unit and useless productions** — in the correct order.

---

## H. HIGH-VALUE ADDITIONAL QUESTIONS

- DFA vs NFA vs ε-NFA comparison table.
- Formal definition of DFA/NFA/PDA/TM (tuples, components, transition function signature).
- Pumping lemma statement + one complete non-regularity proof.
- Closure of regular languages under union, intersection, complement, reversal, concatenation, star, difference.
- Closure of CFLs (union, concatenation, star, intersection with regular) and non-closure (intersection, complement).
- Acceptance by final state vs empty stack, with a proof sketch of equivalence.
- CFG → PDA conversion.
- Derivation tree vs parse tree terminology.
- Chomsky hierarchy table: Type 0–3, grammar, automaton, language.
- TM configuration and notation (u q v).

---

## I. BACKUP QUESTIONS

- Moore and Mealy machines; conversion.
- Two-way finite automata.
- Applications of FA in lexical analysis, text search, protocol verification.
- Ambiguity in arithmetic expression grammars; precedence and associativity.
- GNF conversion.
- Multi-tape and non-deterministic TM equivalence.
- Halting problem and undecidability (definition level).
- CYK algorithm.

---

## J. UNIT-WISE CHECKLIST

### Unit I
- [ ] DFA: 5-tuple, transition table, diagram, trap state, extended δ̂
- [ ] NFA: definition, why non-deterministic, NFA → DFA subset construction (3 solved)
- [ ] ε-NFA: ε-closure, ε-NFA → DFA (2 solved)
- [ ] DFA minimisation: distinguishability, table filling (3 solved, incl. A–I table)
- [ ] Regular expressions: definition, identities (ε+RR*=R*), write RE for 6 languages
- [ ] RE → NFA (Thompson) for 3 expressions
- [ ] NFA/DFA → RE by state elimination (2 solved)
- [ ] DFA for divisibility by 3 / by 2 / mod n
- [ ] Pumping lemma: statement + 2 proofs
- [ ] Closure properties: statements + 2 proofs (union, reversal)
- [ ] DFA/NFA/ε-NFA differences table
- [ ] Applications of FA

### Unit II
- [ ] CFG: 4-tuple, derivations, sentential form, language of a grammar
- [ ] CFG design for 6 language families (2 solved each)
- [ ] LMD, RMD, parse tree, yield (3 solved)
- [ ] Ambiguity: definition, two parse trees, unambiguous rewrite (3 solved)
- [ ] Inherent ambiguity (definition only)
- [ ] PDA: 7-tuple, diagram, stack operations
- [ ] PDA design for aⁿbⁿ, aⁿb²ⁿ, wcwᴿ, balanced brackets (4 solved)
- [ ] IDs: notation and trace for 2 strings
- [ ] Acceptance by final state vs empty stack
- [ ] CFG ↔ PDA equivalence (idea + one example)
- [ ] Closure properties of CFLs

### Unit III
- [ ] Useless productions: generating and reachable symbols (2 solved)
- [ ] ε-production elimination (2 solved)
- [ ] Unit-production elimination (2 solved)
- [ ] CNF conversion, full pipeline (3 solved)
- [ ] GNF (definition + one example)
- [ ] TM: 7-tuple, transition table, configuration, moves
- [ ] TM design for wwᴿ (with trace)
- [ ] TM design for 0ⁿ1ⁿ2ⁿ (with trace)
- [ ] TM design for aⁿbⁿ
- [ ] Halting states, accept/reject
- [ ] Chomsky hierarchy table
- [ ] Decidability/halting problem (definition level)

---

## K. PREPARATION DEPTH REQUIRED

| Topic | Depth |
|---|---|
| DFA construction | **Must be able to build from the language description without trial and error.** Write the state meaning in words before drawing. |
| Subset construction | **Table with columns for each input; ε-closure column.** Show unreachable subsets and mark final subsets. |
| Minimisation | **Full 0-distinguishability / 1-distinguishability / … table.** Then equivalence classes, then redraw. |
| RE writing | **Precedence and grouping.** Test the RE against 3 sample strings (2 accepted, 1 rejected). |
| State elimination | **Generalised NFA with regex labels.** Show each elimination step. |
| CFG design | **Recursive structure first** (base case + recursive case). Verify by deriving 2 strings. |
| Ambiguity | **Two complete parse trees** for the same string, plus the two distinct derivations. |
| PDA design | **Stack discipline.** State what each stack symbol means; push/pop at each transition; then trace IDs. |
| TM design | **State-by-state algorithm.** Write the informal algorithm first, then the transition table, then trace. |
| CNF / simplification | **Fixed order:** ε-productions → unit productions → useless productions → CNF. Show each intermediate grammar. |
| Proofs | Pumping lemma proofs need the full adversarial structure (choose s, decompose, pump, contradict). |

---

## L. RISK ANALYSIS

| Risk | Why | Mitigation |
|---|---|---|
| **Unit III is compulsory and construction-heavy** | TM design + CNF in one paper (Q7 and Q8 both). If you skip TM, you lose 16 marks. | TM design is non-negotiable. Do wwᴿ, 0ⁿ1ⁿ2ⁿ, aⁿbⁿ. |
| **Only 4 papers, no handwritten list** | Less evidence than OS/CNC; some topics (CNF, pumping lemma) appear once. | Treat single appearances as *syllabus risk*, not low priority. Unit III has only 2 questions. |
| **Paper instruction is inconsistent (5 questions, 3 units)** | You may mis-plan time. | Plan 2+2+1; confirm with invigilator in the first minute. |
| **Constructions are all-or-nothing** | A wrong DFA or PDA can lose the whole 8 marks. | Always verify by testing strings; draw clearly; label states. |
| **Time pressure** | 5 constructions in 3 hours, each with diagrams. | Practise full papers under timed conditions. |
| **Ambiguity questions are easy to half-answer** | Students draw one tree and assert ambiguity. | Always show **two distinct** trees and state the two derivations. |

---

## M. CONFIDENCE

**High.** Four distinct papers including a complete SEE, all from the current CS3103-1 syllabus. The construction-heavy pattern is consistent across every paper.

**Limits:** (1) no handwritten or faculty question list; (2) only one SEE, so Unit III's topic mix is based on a single paper; (3) the Dec-2025 Part-B instruction is contradictory; (4) some figures (Q1 DFA, Q4a DFA) are only partly legible in the photographs, though the task type is clear.
