# 04 — INFORMATION AND DATABASE SYSTEMS? — **CORRECTION: "INTRODUCTION TO DATA SCIENCE" (CS1231-1)**

## ⚠️ SUBJECT-IDENTITY CORRECTION (read first)

You listed this subject as **"Information and Database Systems (IDS)"**. **The workspace does not support that expansion.**

Every IDS file in this workspace is headed:

> **CS1231-1 – INTRODUCTION TO DATA SCIENCE (For CS)**

The content is **Microsoft Excel + R programming + data-science concepts**. There is **no database material at all** — no SQL, no normalization, no ER diagrams, no relational algebra, no transactions. If you revise "databases" for this paper, you will lose marks.

**What the syllabus actually contains (inferred from the papers, not assumed):**
- **Unit I:** data science fundamentals, types of analytics, the data-analysis process, Excel basics (ribbon, cell referencing), text functions, date/time functions, data cleaning, conditional formatting, statistical/arithmetic functions.
- **Unit II:** lookup functions (VLOOKUP/HLOOKUP/XLOOKUP/INDEX-MATCH), PivotTables/PivotCharts, slicers/timelines, data validation, data consolidation, Data Model & relationships, What-If analysis, financial functions, Power Pivot, KPIs, data visualisation.
- **Unit III:** **R programming** — control structures, vectors, factors, lists, charts, argument matching.

**Implication:** Unit III is entirely R. It appears in the SEE but **not in any MSE** in this workspace. That makes it the single biggest evidence gap in the whole IDS paper.

---

## A. RESOURCE INVENTORY (IDS)

| # | File | Type | What it actually is | Status |
|---|------|------|---------------------|--------|
| 1 | `INTRODUCTIONTODATASCIENCE-2025_copy.pdf` (3 pp) | **A. Actual PYQ (SEE)** | CS1231-1 SEE **December 2025**, full: 20 MCQ + Q1–Q8 (includes **R** in Unit III) | Fully read |
| 2 | `1773118684545_CS1231-1-INTRODUCTIONTODATASCIENCE-2025_copy (1).pdf` | **Duplicate** | Byte-identical to #1 (same MD5) | Duplicate — excluded |
| 3 | `7aa896ec-527c-44ed-8e89-9d2c7a72511c.doc` | **A. Actual PYQ (MSE)** | CS1231-1 MSE-1 **September 2024** | Fully read |
| 4 | `1bffd465-f27b-4050-91c9-d6fbe1d7827e.doc` | **A. Actual PYQ (MSE)** | CS1231-1 MSE-1 **June 2025** (Summer) | Fully read |
| 5 | `CS1231-1 IDS Elective MSE 2.pdf` (2 pp) | **A. Actual PYQ (MSE)** | CS1231-1 MSE-2 **October 2024** | Fully read |
| 6 | `CS1231-1 IDS Elective MSE 3 QP.pdf` (2 pp) | **A. Actual PYQ (MSE)** | CS1231-1 MSE-3 **November 2024** | Fully read |
| 7 | `CS1231-1 IDS V sem MSE 2.pdf` (1 p) | **A. Actual PYQ (MSE)** | CS1231-1 MSE-2 **November 2025** | Fully read |
| 8 | `IDS-MSE-1 _Scheme & Solution.pdf` (4 pp) | **B. OFFICIAL faculty material** | Scheme & solution for MSE-1, prepared by **Ms. Simran Banu**. Contains model answers, formulas, and mark splits. | Fully read |
| 9 | `WhatsApp Image 2026-11-28 at 12.57.25.jpeg` | **A. Actual PYQ (MSE)** | CS1231-1 MSE-1 **September 2026**, p.1 | Fully read |
| 10 | `WhatsApp Image 2026-11-28 at 12.57.45.jpeg` | **A. Actual PYQ (MSE)** | Same MSE-1 Sep 2026, p.2 (Unit II) | Fully read |
| 11 | `WhatsApp Image 2026-11-28 at 12.58.52.jpeg` | **A. Actual PYQ (MSE)** | CS1231-1 MSE-2 **October 2026**, complete single page | Fully read |

**No handwritten IDS question list and no official "important questions" list** — but item #8 is genuine faculty-authored solution material, the only official faculty document in the entire workspace. It is valuable for *answer format and mark allocation*, not for predicting questions.

### Duplicate handling
`1773118684545_..._copy (1).pdf` is a byte-identical duplicate of `INTRODUCTIONTODATASCIENCE-2025_copy.pdf`. Counted once.

---

## B. OBSERVED PAPER PATTERN

**SEE (Dec 2025):**

| Component | Detail |
|---|---|
| MCQ | 20 × 1. Unit I ≈ 9, Unit II ≈ 5, **Unit III (R) = 6**. Many MCQs are *formula-output* questions (predict the result of a function). |
| Unit I | Q1–Q3, attempt 2. Splits 6+6+4, 8+4+4, 6+4+6. |
| Unit II | Q4–Q6, attempt 2. Splits 6+6+4, 6+6+4, 6+6+4. |
| Unit III | Q7–Q8, attempt 1. 8+8. **Pure R.** |

**MSE (20 marks):** 4 MCQ × 1 + 2 × 8 (one full question per unit; each 4+4 or 5+3). MSEs cover **only Units I and II**.

**Critical pattern:** the descriptive questions are **applied, not descriptive**. They give you a dataset (employees, movies, sales, students) and ask for **formulas**, **steps**, or **outputs**. "Explain X" is usually followed by "with a dataset example".

---

## C. QUESTION REGISTER — DECEMBER 2025 SEE

| Q | Question (normalised) | Unit | Marks | Type |
|---|---|---|---|---|
| A1 | Feature that fills cells with repetitive/serial data by dragging (AutoFill) | I | 1 | MCQ |
| A2 | Referencing a cell of another worksheet is called ___ referencing (external) | I | 1 | MCQ |
| A3 | Output of `=SUBSTITUTE("Python Excel Python Excel Python Excel","Python","MS",3)` | I | 1 | **Formula output** |
| A4 | A1 = 10+300+400; find second occurrence of '+' | I | 1 | **Formula** |
| A5 | Key benefit of predictive analytics | I | 1 | MCQ |
| A6 | Function to count occurrences of a city (COUNTIF) | I | 1 | MCQ |
| A7 | What does `CLEAN()` do | I | 1 | MCQ |
| A8 | Feature to group and summarise with Outline (Subtotal) | I | 1 | MCQ |
| A9 | Purpose of relationships between tables in Data Model | II | 1 | MCQ |
| A10 | KPI colour indicating target met (green) | II | 1 | MCQ |
| A11 | Primary consideration in Power View report design | II | 1 | MCQ |
| A12 | Function for future value of periodic constant payments (FV) | I | 1 | MCQ |
| A13 | Purpose of a KPI | II | 1 | MCQ |
| A14 | KPI stands for | II | 1 | MCQ |
| A15 | Which is **not** an R visualisation package (shiny) | III | 1 | MCQ |
| A16 | Horizontal bar chart in R | III | 1 | **R syntax** |
| A17 | Plot showing min/max/median/quartiles/IQR (boxplot) | III | 1 | MCQ |
| A18 | Histogram groups continuous values into ___ (bins) | III | 1 | MCQ |
| A19 | R object containing many different types of elements (list) | III | 1 | MCQ |
| A20 | Function generating 1,3,5,7,9 (`seq(1,10,by=2)`) | III | 1 | **R syntax** |
| 1a | Any four Text functions in Excel with examples | I | 6 | Applied |
| 1b | Define with examples: Business Intelligence, Statistical Analysis, Predictive Analytics, Text Analytics | I | 6 | Definitions |
| 1c | Project start 01-Apr-2024, workdays 20, holiday 15-Apr-2024: end date with Sat–Sun weekend; with Fri–Sat weekend; modify for extra holiday 22-Apr-2024 | I | 4 | **WORKDAY numerical** |
| 2a | Any four categories in Conditional Formatting with examples | I | 8 | Applied |
| 2b | Employee dataset (ID, Name, Dept, Salary): multi-level sort; filter HR with Salary > 50,000 | I | 4 | **Steps** |
| 2c | Sales dataset (Salesperson, Region, Amount): formula for sales in "South"; total sales by "Ravi" | I | 4 | **Formula (SUMIF)** |
| 3a | Process of Subtotals with example | I | 6 | Steps |
| 3b | Four Time functions with examples | I | 4 | Applied |
| 3c | Movie dataset (Title, Director, Duration, Release Date): 6 formulas — ≥150 min; longer than average; directors starting "M"; director name length 8; after 01-Jan-2015; Nolan = 150 min | I | 6 | **Formula** |
| 4a | INDEX and MATCH with dataset examples | II | 6 | Applied |
| 4b | Steps and benefits of Data Consolidation | II | 6 | Steps |
| 4c | Data Model and Relationships in Excel | II | 4 | Theory |
| 5a | Pivot Table with Product-Sales dataset | II | 6 | Applied |
| 5b | Three types of Data Visualisation in Excel | II | 6 | Theory |
| 5c | Short note on KPIs with employee dataset | II | 4 | Applied |
| 6a | What-If Analysis with example | II | 6 | Applied |
| 6b | Importing CSV and SQL data into Excel + creating a Data Model | II | 6 | Steps |
| 6c | Power Pivot in data exploration | II | 4 | Theory |
| 7a | Four control structures in R with syntax and examples | III | 8 | **R code** |
| 7b | Vectors and factors in R with examples | III | 8 | **R code** |
| 8a | How R creates various charts | III | 8 | **R code** |
| 8b | Types of argument matching in R with examples | III | 8 | **R theory + code** |

---

## D. QUESTION REGISTER — MSEs

### MSE-1, September 2024
| Q | Question | Marks |
|---|---|---|
| MCQ | Absolute reference; 1900 date system; `=NOW()+6*(1/24)`; range A2:B5 | 4×1 |
| 1a | Define data science; types of data analysis with examples | 5 |
| 1b | A1 = 10+300+400; locate first and second '+' using text functions | 3 |
| 2a | Data analysis process from collection to communication | 5 |
| 2b | A1 = "Claire Ben"; extract first and last name to separate columns | 3 |
| 3a | Different ways of conditional formatting with examples | 5 |
| 3b | Functions to calculate gap in years, months, days between two dates | 3 |
| 4a | How date and time are handled in Excel | 5 |
| 4b | Relative vs absolute cell reference | 3 |

### MSE-1, June 2025 (Summer)
| Q | Question | Marks |
|---|---|---|
| MCQ | Excel is a spreadsheet; ribbon components; `=MID("Reggie Miller",2,3)`; 1900 date system | 4×1 |
| 1a | Spreadsheet technical terms + four ribbon components | 4 |
| 1b | A1 = 20+100+500; locate first and second '+' | 4 |
| 2a | Relative vs absolute cell address with example | 4 |
| 2b | A1 = "Rogger Ben"; fetch first and last name into separate columns | 4 |
| 3a | Significance of data cleaning + data-cleaning text functions | 4 |
| 3b | Time and date handling functions | 4 |
| 4a | Conditional formatting features with examples | 4 |
| 4b | Arithmetic functions for data analysis | 4 |

### MSE-2, October 2024
| Q | Question | Marks |
|---|---|---|
| MCQ | VLOOKUP; Goal Seek; IRR; Slicer | 4×1 |
| 1a | Three key financial analysis functions: syntax + examples | 5 |
| 1b | Pivot Table: definition + key creation steps | 3 |
| 2a | Purpose of lookup functions, syntax, examples | 5 |
| 2b | Student dataset (usn, section, cgpa, activity-points): features to understand distribution of activity marks | 3 |
| 3a | Significance of data validation + how to do it | 5 |
| 3b | Define data model; importing data from various sources | 3 |
| 4a | Two What-If analysis options with detailed examples | 5 |
| 4b | Slicers in Excel using a sales dataset | 3 |

### MSE-3, November 2024
| Q | Question | Marks |
|---|---|---|
| MCQ | `=Sheet2!B2`; `=IFS(A1>40,"A",A1>50,"B")`; line chart for trends; expand/collapse drill-down | 4×1 |
| 1a | Spreadsheet technical terms + basic components of ribbon | 5 |
| 1b | Compare data analysis with data analytics | 3 |
| 2a | Predictive Analytics, Statistical Analysis, Business Intelligence, Data Mining — with examples | 5 |
| 2b | Statistical functions for data analysis in Excel | 3 |
| 3a | Column A contains product id, name, price in one cell — split into B, C, D | 5 |
| 3b | Types of charts for data visualisation | 3 |
| 4a | Total US sales computed as 100+52+60 — extract East, North, South into separate cells | 5 |
| 4b | Define Pivot Table; compare normal table vs Pivot Table | 3 |

### MSE-2, November 2025
| Q | Question | Marks |
|---|---|---|
| MCQ | PMT; data validation; slicer; Power View benefit | 4×1 |
| 1a | Any two lookup functions and their usage | 3 |
| 1b | Components of What-If analysis | 5 |
| 2a | Any two financial analysis functions | 3 |
| 2b | Components of a Pivot Table | 5 |
| 3a | Working of data validation techniques | 5 |
| 3b | Significance of Pivot Chart from a Pivot Table | 3 |
| 4a | Working of data consolidation techniques | 5 |
| 4b | Slicers and Timelines as interactive tools | 3 |

### MSE-1, September 2026
| Q | Question | Marks |
|---|---|---|
| MCQ | Descriptive statistics; serial number for noon 31-Dec-2022; conditional formatting formula for max/min; mixed reference | 4×1 |
| 1a | What is Data Science? Types of data analysis with one example each | 4 |
| 1b | A1 = "Christopher Alexander Montgomery"; extract first, middle, last name to separate columns | 4 |
| 2a | Ribbon concept + four major components + spreadsheet terms | 4 |
| 2b | Music dataset (Song, Artist, Genre, Duration, Release Date): formulas for ≥5 min; longer than average; artists starting "S"; Arijit Singh ≥5 min | 4 |
| 3a | Types of Conditional Formatting + one example each | 3 |
| 3b | Service duration 15-Jun-2018 → 31-Aug-2026 in completed years, remaining months, remaining days | 5 |
| 4a | Define Subtotal and Outline | 3 |
| 4b | Types of cell addressing + sorting/filtering student records | 5 |

### MSE-2, October 2026
| Q | Question | Marks |
|---|---|---|
| MCQ | Goal Seek; VLOOKUP; PivotTable Field List sections; combine data from multiple sheets (Data Consolidation) | 4×1 |
| 1a | VLOOKUP, HLOOKUP, XLOOKUP, INDEX+MATCH — syntax and examples | 4 |
| 1b | Define Pivot Table; apply features to organise/summarise/analyse data | 4 |
| 2a | HR lookup across EmployeeID/Department/Designation: VLOOKUP, XLOOKUP, INDEX-MATCH step-by-step; prevent column-reference errors | 4 |
| 2b | Define Pivot Chart; slicers and timelines in a Pivot Table | 4 |
| 3a | Define What-If analysis + components with examples | 4 |
| 3b | Necessity of data validation + different forms | 4 |
| 4a | Financial analysis functions with business use cases | 4 |
| 4b | Data model in Excel + consolidate data from multiple sources/worksheets | 4 |

---

## E. REPEAT / REWORD ANALYSIS

Distinct IDS papers: **9** (Sep-2024, Oct-2024, Nov-2024, Jun-2025, Sep-2025 scheme, Nov-2025, Dec-2025 SEE, Sep-2026, Oct-2026).

| Concept | Papers | Note |
|---|---|---|
| **Text functions to split/extract names** | 5 (Sep-24, Jun-25, Nov-24, Dec-25, Sep-26) | **Highest-frequency question in the subject.** Same task every time: extract first/middle/last from one cell. |
| **Find first/second '+' in "a+b+c"** | 4 (Sep-24, Jun-25, Nov-24, Dec-25 MCQ) | Near-identical wording |
| **Relative vs absolute vs mixed reference** | 5 (Sep-24, Jun-25, Dec-25, Sep-26, Oct-26) | Reworded; often MCQ + descriptive |
| **Conditional formatting** | 4 (Sep-24, Jun-25, Nov-24, Dec-25, Sep-26) | 3–8 marks |
| **Lookup functions (VLOOKUP/INDEX-MATCH)** | 5 (Oct-24, Nov-25, Oct-26, Dec-25, MCQ) | Reworded |
| **Pivot Table** | 5 (Oct-24, Nov-24, Nov-25, Dec-25, Oct-26) | Definition + creation steps + features |
| **Pivot Chart / slicers / timelines** | 4 (Oct-24, Nov-25, Oct-26, Dec-25) | Often 3–4 marks |
| **Data validation** | 4 (Oct-24, Nov-25, Oct-26, Dec-25 MCQ) | 3–5 marks |
| **What-If analysis (Goal Seek, Scenario, Data Table)** | 4 (Oct-24, Nov-25, Oct-26, Dec-25) | 4–5 marks |
| **Financial functions (PMT, FV, IRR, NPV)** | 4 (Oct-24, Nov-25, Oct-26, Dec-25) | 3–5 marks |
| **Data consolidation** | 3 (Nov-25, Oct-26, Dec-25) | 3–6 marks |
| **Data model / relationships** | 3 (Oct-24, Oct-26, Dec-25) | 3–4 marks |
| **Ribbon / spreadsheet terms** | 3 (Sep-24? Jun-25, Nov-24, Sep-26) | 4–5 marks |
| **Date/time functions (DATEDIF, WORKDAY, EOMONTH)** | 4 (Sep-24, Jun-25, Dec-25, Sep-26) | 3–5 marks |
| **Types of analytics / data science definition** | 4 (Sep-24, Nov-24, Dec-25, Sep-26) | 4–5 marks |
| **Subtotal / Outline** | 3 (Nov-24?, Dec-25, Sep-26) | 3–6 marks |
| **Charts / visualisation types** | 3 (Nov-24, Dec-25, Sep-26) | 3–6 marks |
| **Data cleaning** | 2 (Jun-25, Dec-25 MCQ) | 4 marks |
| **R programming** | **1 (Dec-25 SEE only)** | 16 marks — **critical gap** |
| **KPIs / Power View / Power Pivot** | 2 (Dec-25, Nov-25 MCQ) | 1–4 marks |

### Exact vs conceptual
- **Near-exact repeats:** name-extraction from one cell; find second '+'; relative vs absolute reference; Pivot Table definition + steps; data validation.
- **Conceptual repeats:** lookup functions (same family, different function named); What-If tools; financial functions.
- **Single-appearance but high-stakes:** R (Unit III), KPIs, Power Pivot, Power View.

---

## F. UNIT-WISE PRIORITY TABLE

### UNIT I — Data science fundamentals + core Excel (~32 marks)

| Priority | Topic & subtopics | Appearances | Format | Confidence |
|---|---|---|---|---|
| **A** | **Text functions** — LEFT, RIGHT, MID, FIND, SEARCH, LEN, SUBSTITUTE, TEXT, TRIM, CONCATENATE, TEXT-TO-COLUMNS | 5 | 3–6 marks, **formula writing** | **Very high** |
| **A** | **Cell referencing** — relative, absolute, mixed, external (`Sheet2!B2`) | 5 | 1–5 marks | **Very high** |
| **A** | **Conditional formatting** — highlight rules, top/bottom, data bars, colour scales, icon sets, formula-based | 5 | 3–8 marks | **Very high** |
| **A** | **Date & time functions** — TODAY, NOW, DATE, DATEDIF, EOMONTH, WORKDAY, NETWORKDAYS, serial numbers | 4 | 3–5 marks, **formula** | **Very high** |
| **A** | **Types of data analysis / analytics** — descriptive, diagnostic, predictive, prescriptive; statistical analysis; business intelligence; data mining; text analytics | 4 | 4–6 marks | **Very high** |
| **B** | **Data science definition + data-analysis process** (specification → gathering → cleaning → analysis → communication) | 3 | 4–5 marks | High |
| **B** | **Data cleaning** — significance, TRIM/CLEAN/PROPER, duplicates, text-to-columns | 2 | 4 marks | High |
| **B** | **Ribbon & spreadsheet terminology** — tabs, groups, dialog launcher, command buttons, workbook, worksheet, cell, range | 3 | 4–5 marks | High |
| **B** | **Statistical & arithmetic functions** — AVERAGE, MEDIAN, MODE, STDEV, COUNT, COUNTA, COUNTIF(S), SUMIF(S), ROUND, INT | 3 | 3–4 marks | High |
| **C** | Sorting and filtering (basic) | 1–2 | 3–4 marks | Medium |
| **C** | Subtotals / Outline | 3 | 3–6 marks | Medium-high |

### UNIT II — Advanced Excel (~32 marks)

| Priority | Topic & subtopics | Appearances | Format | Confidence |
|---|---|---|---|---|
| **A** | **Lookup functions** — VLOOKUP, HLOOKUP, XLOOKUP, INDEX+MATCH; syntax, errors, exact vs approximate | 5 | 3–6 marks, **formula** | **Very high** |
| **A** | **PivotTable** — definition, field list (rows/columns/values/filters), creation steps, grouping, drill-down | 5 | 3–6 marks | **Very high** |
| **A** | **What-If analysis** — Goal Seek, Scenario Manager, Data Table; components | 4 | 4–5 marks | **Very high** |
| **A** | **Data validation** — types, input message, error alert, list validation, custom formula | 4 | 3–5 marks | **Very high** |
| **A** | **Financial functions** — PMT, FV, PV, NPV, IRR, RATE; syntax + business use | 4 | 3–5 marks | **Very high** |
| **A** | **Data consolidation** — consolidate by position/category, multiple worksheets, references | 3 | 3–6 marks | High |
| **A** | **Data Model & relationships** — tables, keys, import from CSV/SQL, Power Pivot | 3 | 3–6 marks | High |
| **B** | **PivotChart, slicers, timelines** | 4 | 3–4 marks | High |
| **B** | **Charts & visualisation types** — column, bar, line, pie, scatter, histogram, boxplot, combo | 3 | 3–6 marks | High |
| **B** | **KPIs** — definition, icon sets, targets, dashboards | 2 | 1–4 marks | Medium-high |
| **C** | Power View, Power Pivot | 2 | 1–4 marks | Medium |
| **C** | Subtotal/Outline (overlaps Unit I) | 3 | 3–6 marks | Medium-high |

### UNIT III — R programming (16 marks, compulsory 1 of 2)

| Priority | Topic & subtopics | Appearances | Format | Confidence |
|---|---|---|---|---|
| **A** | **R control structures** — if/else, for, while, repeat, break/next; syntax + example | 1 | 8 marks | **Medium (single paper) — but compulsory** |
| **A** | **Vectors and factors** — c(), seq(), rep(), indexing, factor levels, ordered factors | 1 | 8 marks | Medium |
| **A** | **R charts** — barplot (incl. horiz=TRUE), hist, boxplot, plot, pie; labels, colours | 1 + 6 MCQs | 8 marks | Medium-high |
| **B** | **Argument matching** — exact, partial, positional; `...` | 1 | 8 marks | Medium |
| **B** | R data objects — vector, list, matrix, array, data frame, factor | 1 + MCQ | 4–8 marks | Medium |
| **C** | R packages — ggplot2, plotly, shiny, matplotlib (Python, not R) | MCQs | 1 mark | Medium |
| **C** | Importing data into R, apply family | not seen | — | Low |

---

## G. MUST-PREPARE QUESTIONS (IDS)

1. **Extract first / middle / last name from a single cell** using LEFT, MID, RIGHT, FIND, LEN — and via Text to Columns. *5 of 9 papers.*
2. **Find the first and second occurrence of a character** in a concatenated string using FIND/SEARCH with a start position. *4 of 9 papers.*
3. **Relative vs absolute vs mixed referencing**, with a copied-formula example and `$` notation. *5 of 9 papers.*
4. **Conditional formatting** — list the categories and write a formula-based rule (e.g., highlight max and min with `=OR(A2=MAX(...),A2=MIN(...))`). *5 of 9 papers.*
5. **Lookup functions** — VLOOKUP syntax and limitations, INDEX+MATCH, XLOOKUP; write a formula for a given lookup. *5 of 9 papers.*
6. **PivotTable** — define, list the four field areas, give the creation steps, and explain slicing/filtering. *5 of 9 papers.*
7. **What-If analysis** — Goal Seek, Scenario Manager, Data Table; one worked example each. *4 of 9.*
8. **Data validation** — types, steps, input/error messages, custom formula. *4 of 9.*
9. **Financial functions** — PMT, FV, PV, NPV, IRR with syntax and a business example. *4 of 9.*
10. **Date functions** — DATEDIF (Y/M/D), WORKDAY with holidays, NETWORKDAYS, EOMONTH. *4 of 9.*
11. **Data consolidation** — steps, by-position vs by-category, benefits. *3 of 9.*
12. **Data Model & relationships** — what it is, why relationships matter, importing CSV/SQL. *3 of 9.*
13. **Types of analytics** — descriptive, diagnostic, predictive, prescriptive, plus BI/statistical/data mining/text analytics definitions. *4 of 9.*
14. **R control structures** — write if/else, for, while with syntax and output. *Unit III, compulsory.*
15. **R vectors and factors** — create, index, coerce; factor levels. *Unit III, compulsory.*
16. **R charts** — barplot, hist, boxplot, pie, plot with labels. *Unit III, compulsory.*

---

## H. HIGH-VALUE ADDITIONAL QUESTIONS

- `SUMIF` / `SUMIFS` / `COUNTIF` / `COUNTIFS` — syntax and one example each.
- `IF`, nested `IF`, `IFS`, `AND`/`OR` — with examples.
- `VLOOKUP` vs `HLOOKUP` vs `XLOOKUP` vs `INDEX+MATCH` comparison table.
- PivotTable vs normal table comparison.
- Slicers vs timelines — what each filters.
- Data validation vs conditional formatting — difference (input control vs visual rule).
- Chart selection guide: which chart for trend, comparison, distribution, relationship, composition.
- KPI design: target, actual, status icon, trend.
- Power Pivot vs PivotTable.
- R data structures comparison table (vector, list, matrix, array, factor, data frame).
- R argument matching: exact → partial → positional, with examples.

---

## I. BACKUP QUESTIONS

- Excel shortcut keys and ribbon tabs.
- Workbook vs worksheet vs cell vs range.
- Sorting levels and custom sort.
- Filtering: AutoFilter vs Advanced Filter.
- Subtotal vs PivotTable.
- Data cleaning: remove duplicates, flash fill, text-to-columns.
- Importing data: CSV, text, SQL, web.
- Power View features.
- R packages and installation; RStudio basics.
- R apply family (apply, lapply, sapply).

---

## J. UNIT-WISE CHECKLIST

### Unit I
- [ ] Data science definition; data-analysis process (5 stages)
- [ ] Types of analysis/analytics: descriptive, diagnostic, predictive, prescriptive, statistical, BI, data mining, text analytics
- [ ] Excel UI: ribbon tabs, groups, dialog launcher, command buttons, name box, formula bar
- [ ] Workbook/worksheet/cell/range; row/column limits
- [ ] Cell referencing: relative, absolute, mixed, external, 3-D
- [ ] Text functions: LEFT, RIGHT, MID, FIND, SEARCH, LEN, SUBSTITUTE, REPLACE, TEXT, TRIM, PROPER, CONCAT/TEXTJOIN
- [ ] Name extraction — 3 solved examples (2 names, 3 names, with/without middle)
- [ ] Find nth occurrence — 2 solved examples
- [ ] Date/time: TODAY, NOW, DATE, TIME, DATEDIF, EOMONTH, WORKDAY, NETWORKDAYS, serial numbers
- [ ] WORKDAY with holiday list — solved
- [ ] DATEDIF years/months/days — solved
- [ ] Data cleaning: TRIM, CLEAN, duplicates, text-to-columns, flash fill
- [ ] Conditional formatting: 6 rule types + formula-based rule
- [ ] Statistical functions: AVERAGE, MEDIAN, MODE, STDEV, VAR, MAX, MIN, COUNT, COUNTA
- [ ] Conditional aggregates: SUMIF, SUMIFS, COUNTIF, COUNTIFS, AVERAGEIF
- [ ] Sorting (multi-level) and filtering
- [ ] Subtotals and Outline
- [ ] Charts: column, bar, line, pie, scatter, histogram, boxplot

### Unit II
- [ ] VLOOKUP — syntax, exact/approx, limitations, `#N/A`
- [ ] HLOOKUP, XLOOKUP
- [ ] INDEX + MATCH — syntax and why it beats VLOOKUP
- [ ] PivotTable — field areas, creation, grouping, value settings, drill-down
- [ ] PivotChart, slicers, timelines
- [ ] What-If: Goal Seek, Scenario Manager, Data Table
- [ ] Data validation — whole number, decimal, list, date, text length, custom
- [ ] Data consolidation — by position, by category
- [ ] Data Model, relationships, Power Pivot
- [ ] Import CSV/SQL into Excel
- [ ] Financial functions: PMT, FV, PV, NPV, IRR, RATE
- [ ] KPIs and dashboards
- [ ] Power View
- [ ] Chart selection and formatting

### Unit III (R)
- [ ] R basics: assignment `<-`, comments, working directory
- [ ] Data types: numeric, character, logical, complex, raw
- [ ] Vectors: `c()`, `seq()`, `rep()`, indexing `[ ]`, negative indexing, logical indexing
- [ ] Factors: `factor()`, levels, labels, ordered
- [ ] Lists: creation, naming, `[[ ]]` vs `[ ]`
- [ ] Matrices and arrays
- [ ] Data frames
- [ ] Control structures: if, if-else, ifelse(), for, while, repeat, break, next
- [ ] Functions: definition, arguments, default values, return
- [ ] Argument matching: exact, partial, positional
- [ ] Charts: barplot (horiz), hist (breaks), boxplot, pie, plot, lines, points
- [ ] Packages: ggplot2, plotly, shiny; installing and loading

---

## K. PREPARATION DEPTH REQUIRED

| Topic | Depth |
|---|---|
| Text functions | **Write formulas by hand, correctly nested.** Know FIND vs SEARCH (case sensitivity), and that FIND returns `#VALUE!` if not found. |
| Name extraction | **Three formulas from memory:** first = `LEFT(A1,FIND(" ",A1)-1)`; middle = `MID(...)` with two FINDs; last = `RIGHT(A1,LEN(A1)-FIND(" ",A1,FIND(" ",A1)+1))`. |
| Cell referencing | **Be able to show what a formula becomes when copied** one row/column. |
| Conditional formatting | **List rule types + write one formula rule.** Know that formulas must evaluate to TRUE/FALSE. |
| Lookups | **Syntax exact.** Know VLOOKUP's left-to-right limitation and INDEX+MATCH's fix. |
| PivotTable | **Steps + field-area diagram.** Be able to say which field goes where for a given question. |
| What-If | **One worked example per tool.** Goal Seek = single input; Data Table = one/two variables; Scenario = named sets. |
| Data validation | **Dialog-box steps.** List vs custom formula. |
| Financial functions | **Syntax + sign convention** (outflow negative). |
| Date functions | **Serial-number logic** and `DATEDIF` unit codes. |
| R | **Write and mentally execute code.** For loops with indexing, `ifelse()` vectorised, factor levels. Charts need only the call + key arguments. |
| Theory topics | Definition + 4–6 bullets + one dataset example. |

---

## L. RISK ANALYSIS

| Risk | Why | Mitigation |
|---|---|---|
| **You may be revising the wrong subject** | "IDS" was expanded as Information and Database Systems, but the paper is Introduction to Data Science. | Discard database material. Use Excel + R only. |
| **Unit III (R) has only ONE paper of evidence** | 16 marks, compulsory. MSEs never test it. | Prepare R from the syllabus-level topics visible in the SEE: control structures, vectors/factors, charts, argument matching. Do not skip. |
| **Formula questions are all-or-nothing** | A misplaced `$` or wrong `FIND` start position loses the full 4–6 marks. | Write formulas by hand daily; verify in Excel/LibreOffice. |
| **"Explain" questions still need dataset examples** | The marking scheme rewards applied examples. | Prepare one running dataset (employees/sales/movies) and reuse it across answers. |
| **Power View / Power Pivot / KPIs are lightly evidenced** | Only MCQs and one 4-mark part. | Learn definitions + 3 features each; do not over-invest. |
| **R packages MCQ trap** | `matplotlib` is Python, not R; `shiny` is a web app framework, not a visualisation package. | Memorise the package list. |
| **Time pressure in Excel answers** | Writing nested formulas by hand is slow. | Practise until the name-extraction and lookup formulas are automatic. |

---

## M. CONFIDENCE

**Very high for Units I–II** — 8 distinct papers, 2024–2026, with consistent, strongly repeating question types, plus an official faculty solution document that confirms expected answer format.

**Medium for Unit III (R)** — only the Dec-2025 SEE. The topic list is reliable (it is what the paper asked) but the *weighting* within Unit III is uncertain. Treat all four R topics as compulsory.

**High confidence in the subject-identity correction** — every document, without exception, says "Introduction to Data Science".
