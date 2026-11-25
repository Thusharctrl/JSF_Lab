EXPERIMENT 5 - MOBILE REST API (SIMPLIFIED, QUESTION-COMPLIANT)

WHAT IT DOES
- Spring Boot REST API using Spring Data JPA/Hibernate and MySQL.
- Mobile fields required by the question: model name, model number, operating system, manufacturer, country of origin.
- CRUD endpoints return JSON for successful data operations.
- GET-one, UPDATE and DELETE return HTTP 404 with an error message when the ID does not exist.

FILES TO COPY INTO YOUR EXISTING ECLIPSE SPRING BOOT PROJECT
- src/main/java/com/example/demo/*.java -> same package under src/main/java
- Merge application.properties.example into src/main/resources/application.properties
- curl_cmd.txt contains the demonstration commands.

DATABASE
The example properties use database spring, MySQL username root and password root123.
Run in MySQL:
  CREATE DATABASE IF NOT EXISTS spring;
Hibernate creates/updates the mobile table because ddl-auto=update is enabled.
Change username/password/database in application.properties if your lab setup differs.

DEPENDENCIES REQUIRED IN YOUR EXISTING pom.xml
- spring-boot-starter-web
- spring-boot-starter-data-jpa
- mysql-connector-j (runtime)
Use your existing Spring Boot version. These sources use jakarta.persistence, so they are intended for Spring Boot 3.x (or another Jakarta-based Spring Boot version).

ECLIPSE
1. Keep your existing @SpringBootApplication main class in package com.example.demo or a parent package.
2. Copy the files to the paths above. Do not add a second main class if one already exists.
3. Configure application.properties and create database spring.
4. Right-click the project > Maven > Update Project.
5. Run the existing main application class as Spring Boot App.
6. Use the commands in curl_cmd.txt after the application starts on port 8080.

API ROUTES
GET    /mobile       - list all mobiles
GET    /mobile/{id}  - get one mobile, or 404
POST   /mobile       - create a mobile
PUT    /mobile       - update a mobile; include its id in JSON body, matching lecturer's sample
DELETE /mobile/{id}  - delete a mobile, or 404

NOTE
This is a source pack for merging into the existing Spring Boot project. The lecturer's ZIP did not include pom.xml or the main @SpringBootApplication class, so those existing project files are intentionally not replaced.
