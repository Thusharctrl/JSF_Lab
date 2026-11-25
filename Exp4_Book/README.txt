EXPERIMENT 4 - BOOK CRUD (SIMPLIFIED, QUESTION-COMPLIANT)

WHAT IT DOES
- Spring Boot + Spring MVC + Thymeleaf + Spring Data JPA/Hibernate + MySQL.
- Book attributes required by the question: title, authors, edition, publication, price.
- Create, read/list, update and delete operations.

FILES TO COPY INTO YOUR EXISTING ECLIPSE SPRING BOOT PROJECT
- src/main/java/com/example/demo/*.java -> same package under src/main/java
- src/main/resources/templates/*.html -> src/main/resources/templates
- application.properties.example -> merge its settings into src/main/resources/application.properties

DATABASE
The provided properties use database bookdb3, MySQL user root and password root123.
Run in MySQL:
  CREATE DATABASE IF NOT EXISTS bookdb3;
Hibernate creates/updates the book table because ddl-auto=update is enabled.
If your MySQL credentials or database name differ, change application.properties.

DEPENDENCIES REQUIRED IN YOUR EXISTING pom.xml
- spring-boot-starter-web
- spring-boot-starter-thymeleaf
- spring-boot-starter-data-jpa
- mysql-connector-j (runtime)
Use the Spring Boot version already configured in your existing project. These sources use jakarta.persistence, so they are intended for Spring Boot 3.x (or another Jakarta-based Spring Boot version).

ECLIPSE
1. Keep your existing @SpringBootApplication main class in package com.example.demo or a parent package.
2. Copy the files to the paths above. Do not create a second main class if one already exists.
3. Configure application.properties and create database bookdb3.
4. Right-click the project > Maven > Update Project.
5. Run the existing main application class as Spring Boot App.
6. Open http://localhost:8080/

NOTE
This is a source pack for merging into the existing Spring Boot project. The lecturer's ZIP did not include pom.xml or the main @SpringBootApplication class, so those existing project files are intentionally not replaced.
