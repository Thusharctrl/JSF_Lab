EXPERIMENT 4 - MINIMAL BOOK CRUD (QUESTION-COMPLIANT)

WHY THIS VERSION IS SHORTER
- 3 main Java classes: Book (entity), BookRepository (JPA), BookController (Spring MVC).
- No separate BookManager/service class: the controller calls the Spring Data JPA repository directly. The question does not require a service layer.
- Only 2 Thymeleaf pages: index.html (list) and book_form.html (used for both add and edit).
- Still uses Spring Boot, Spring MVC, Thymeleaf, Spring Data JPA/Hibernate and MySQL.

REQUIRED BOOK FIELDS
- title
- authors
- edition
- publication
- price

PROJECT IS COMPLETE
This ZIP includes pom.xml, the @SpringBootApplication main class, Java source, Thymeleaf templates and application.properties. Import it as an Existing Maven Project in Eclipse.

MYSQL SETUP
Login to MySQL:
  mysql -u root -p
Then run:
  CREATE DATABASE IF NOT EXISTS bookdb3;
Exit MySQL. The application uses database bookdb3, username root, password root123.
If your lab password differs, edit src/main/resources/application.properties.
Hibernate creates/updates the book table automatically (ddl-auto=update).

ECLIPSE RUN STEPS
1. Extract this ZIP.
2. Eclipse: File > Import > Maven > Existing Maven Projects.
3. Select the extracted Exp4_Book folder (the folder containing pom.xml), then Finish.
4. Wait for Maven dependencies to resolve. Internet or a populated local Maven cache is needed the first time.
5. Check src/main/resources/application.properties for the correct MySQL username/password.
6. Make sure MySQL is running and database bookdb3 exists.
7. Right-click Exp4BookApplication.java > Run As > Java Application (or Spring Boot App, if Spring Tools is installed).
8. Open http://localhost:8080/

CRUD
- Create: Add Book form > Save.
- Read: Home page lists all books.
- Update: Click Edit, change details, Save.
- Delete: Click Delete.

DEPENDENCIES IN pom.xml
- Spring Web
- Thymeleaf
- Spring Data JPA
- MySQL Connector/J

JAVA / SPRING VERSION
- Java 21; Spring Boot 3.5.16; Jakarta Persistence.

NOTE
The removed Manager class is an optional service layer, not one of the explicit requirements in the question. If your lecturer specifically insists on a Manager/Service class, use the earlier four-class version instead.
