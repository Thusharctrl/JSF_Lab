EXPERIMENT 5 - MINIMAL MOBILE REST API (QUESTION-COMPLIANT)

WHY THIS VERSION IS SHORTER
- 3 main Java classes: Mobile (entity), MobileRepository (JPA), MobileController (REST API).
- No separate MobileManager/service class: the controller calls Spring Data JPA directly. A service layer is not explicitly required by the question.
- Wildcard imports reduce repeated import lines.
- Still uses Spring Boot, REST endpoints, Spring Data JPA/Hibernate and MySQL.

REQUIRED MOBILE FIELDS
- modelName
- modelNumber
- operatingSystem
- manufacturer
- countryOfOrigin

PROJECT IS COMPLETE
This ZIP includes pom.xml, the @SpringBootApplication main class, Java source, application.properties and curl_cmd.txt. Import it as an Existing Maven Project in Eclipse.

MYSQL SETUP
Login to MySQL:
  mysql -u root -p
Then run:
  CREATE DATABASE IF NOT EXISTS spring;
Exit MySQL. The application uses database spring, username root, password root123.
If your lab password differs, edit src/main/resources/application.properties.
Hibernate creates/updates the mobile table automatically (ddl-auto=update).

ECLIPSE RUN STEPS
1. Extract this ZIP.
2. Eclipse: File > Import > Maven > Existing Maven Projects.
3. Select the extracted Exp5_Mobile folder (the folder containing pom.xml), then Finish.
4. Wait for Maven dependencies to resolve. Internet or a populated local Maven cache is needed the first time.
5. Check src/main/resources/application.properties for the correct MySQL username/password.
6. Make sure MySQL is running and database spring exists.
7. Right-click Exp5MobileApplication.java > Run As > Java Application (or Spring Boot App, if Spring Tools is installed).
8. Use the commands in curl_cmd.txt from a terminal.

API ROUTES
GET    /mobile       - list all mobiles
GET    /mobile/{id}  - get one mobile, 404 if missing
POST   /mobile       - create a mobile (server generates ID)
PUT    /mobile       - update a mobile (send its existing ID in JSON body, matching the lecturer's sample)
DELETE /mobile/{id}  - delete a mobile, 404 if missing

DEPENDENCIES IN pom.xml
- Spring Web
- Spring Data JPA
- MySQL Connector/J

JAVA / SPRING VERSION
- Java 21; Spring Boot 3.5.16; Jakarta Persistence.

NOTE
The removed Manager class is an optional service layer, not one of the explicit requirements in the question. If your lecturer specifically insists on a Manager/Service class, use the earlier four-class version instead.
