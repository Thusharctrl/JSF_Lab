# JSF Lab

A collection of Java Server Faces (JSF), JSP, Servlet, Spring-style CRUD, and supporting lab examples. The repository includes detailed and simplified versions of common Java web-programming experiments.

## Contents

| Section | Description |
| --- | --- |
| [`1A`](1A) | Servlet session example |
| [`1B`](1B) | Alternate servlet session example |
| [`2A`](2A) | JSP employee form and result example |
| [`2B`](2B) | Alternate JSP employee form and result example |
| [`3(mam changed final version)`](3(mam%20changed%20final%20version)) | Final student JSP/DAO example |
| [`Exp4_Book`](Exp4_Book) | Book CRUD application example |
| [`Exp5_Mobile`](Exp5_Mobile) | Mobile CRUD and REST-style application example |
| [`C++ `](C%2B%2B%20) | Additional C/C++ lab programs |
| [`EXAM MASTER.md `](exam%20master%20(alternate%20version).md) | Consolidated exam/reference IMP |

The root Markdown files (`01_OS.md` through `05_UHV.md`) contain additional subject notes.

## Technologies

- Java
- JSP and JSF concepts
- Java Servlets
- HTML and HTML templates
- JDBC/JPA-style repository patterns
- Spring application conventions
- Maven-compatible project layout
- Apache Tomcat or another Jakarta/Java EE-compatible application server

## Project overview

### Session management

The `1A` and `1B` directories demonstrate session handling using Java Servlets. These programs are suitable for deployment in a servlet container such as Apache Tomcat.

### JSP form examples

The `2A` and `2B` directories contain JSP forms and response pages that demonstrate data entry and request/result handling.

### Student DAO example

The `3(mam changed final version)` directory contains a JSP view and DAO class for a student-related example.

### Book CRUD example

`Exp4_Book` contains a Java application with:

- Book model and repository classes
- Application controller
- Create, edit, and index HTML templates
- Example database configuration

### Mobile CRUD example

`Exp5_Mobile` contains a Java application with:

- Mobile model, manager, and repository classes
- Application controller
- Example database configuration
- cURL commands for testing endpoints

## Getting started

### Prerequisites

Choose the tools required by the example you want to run:

- JDK 17 or later
- Apache Tomcat 9/10, depending on the Servlet/JSP APIs used
- Maven or Gradle for Spring-style Java projects
- MySQL or another configured relational database
- A Java IDE such as IntelliJ IDEA, Eclipse, or VS Code

## Running servlet and JSP examples

1. Open the relevant directory (`1A`, `1B`, `2A`, `2B`, or `3(mam changed final version)`) as a source reference or add it to a Java web application project.
2. Import the project into Eclipse or configure it in IntelliJ IDEA.
3. Configure Apache Tomcat as the application server.
4. Deploy the web application.
5. Open the corresponding JSP or servlet URL in a browser.

Exact packages, deployment paths, and servlet mappings may vary because some files are standalone lab exercises rather than a complete build-ready project.

## Running the Book and Mobile examples

Each example is organized beneath `src/main` and includes a database configuration template.

1. Copy `application.properties.example` to `application.properties` inside `src/main/resources`.
2. Replace the placeholder database URL, username, and password with your local values.
3. Create or update the required database schema.
4. Open the example in an IDE as a Java application project.
5. Run the application entry point or configured server.

> Do not commit real database credentials. The supplied `.example` files are templates for local configuration.

## Repository structure

```text
JSF_Lab/
├── 1A/                                  Servlet session example
├── 1B/                                  Alternate servlet session example
├── 2A/                                  Employee JSP form example
├── 2B/                                  Alternate employee JSP example
├── 3(mam changed final version)/        Student JSP/DAO example
├── Exp4_Book/                           Book CRUD example
├── Exp5_Mobile/                         Mobile CRUD example
├── C++ /                                Additional C/C++ programs
├── 01_OS.md                             Operating systems imp
├── 02_CNC.md                            CNC imp
├── 03_TOC.md                            Theory of computation imp
├── 04_IDS.md                            Data science imp
├── 05_UHV.md                            Universal human values imp
└── EXAM MASTER .md   Exam/reference imp(ALL IN ONE)
```

## Study notes

The repository combines executable lab programs with subject notes. When revising, compare the detailed and simplified examples within the relevant experiment directories to understand the core concepts and alternate implementations.

## Contributing

Contributions are welcome:

1. Fork the repository.
2. Create a descriptive feature or fix branch.
3. Keep source files organized in the appropriate experiment directory.
4. Do not upload credentials or machine-specific configuration.
5. Open a pull request with a brief description of the change.


## readme inspector !! wont leave u bored
## MOVIATIONAL QUOTES.

### Dont judge a booook by its cover, goooo inside and discoverrrr.

### If your feelig Down , stand up.

### To chase your Dreams, go to sleep.

###  being alone in Dark doesnt mean you need a torch; it means you need to dicover the light within you. 🪔
