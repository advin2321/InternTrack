# Interview Prep for Internship Application Tracker

## 1. What is this project?

This is a Java Spring Boot backend project that helps track internship and job applications. A user can add an application, view all applications, update status, delete records, filter by status, and search by company name.

## 2. Why did you build this?

I wanted to make a simple backend project that solves a real student problem: managing internship applications. Instead of using Excel or notes, this API stores applications in a database and exposes proper REST endpoints.

## 3. Why Java Spring Boot?

Java is widely used for backend systems, and Spring Boot makes it easier to create REST APIs with less configuration. It also gives good support for database integration through Spring Data JPA.

## 4. What is the architecture?

The project uses layered architecture:

- Controller: handles API requests
- Service: contains business logic
- Repository: communicates with the database
- Entity: represents database table
- DTO: controls request and response data
- Exception Handler: returns clean error responses

## 5. Explain the request flow.

When a user sends a request from Postman, it first reaches the Controller. The Controller passes the data to the Service layer. The Service layer applies the required logic and uses the Repository to save or fetch data from the H2 database. Then the response is returned back to the client.

## 6. What Java concepts did you use?

- Classes and objects
- Encapsulation using private fields and getters/setters
- Enum for fixed status values
- Exception handling
- Collections through List
- OOP-based layered structure

## 7. What Spring Boot concepts did you use?

- @SpringBootApplication
- @RestController
- @RequestMapping
- @GetMapping, @PostMapping, @PutMapping, @DeleteMapping
- @Service
- @Repository through JpaRepository
- @Entity and JPA annotations
- @Valid for validation
- @RestControllerAdvice for exception handling

## 8. What is JPA?

JPA is used to map Java objects to database tables. In this project, the InternshipApplication class is an entity, and Spring Data JPA automatically provides methods like save, findAll, findById, and delete.

## 9. Why did you use H2 database?

I used H2 because it is lightweight and easy for demo/testing. It runs in memory, so I can quickly test the backend without installing MySQL or PostgreSQL.

## 10. What was your main learning?

My main learning was understanding how backend APIs are structured in Java: how a request moves from Controller to Service to Repository, and how data gets stored using JPA.

## 11. Honest answer if they ask your Java level

My strongest language has been C++, but I built this Java Spring Boot project to get hands-on backend exposure. I understand the project flow, OOP usage, REST APIs, and basic database integration. I am still improving advanced Java knowledge, but I can learn quickly because my programming fundamentals are strong.

## 12. If they ask a deep Java question you do not know

I have not used that part deeply yet. My Java exposure is mainly through this project, where I focused on OOP, REST API flow, validation, exception handling, and database integration. I can learn the deeper internals quickly if required.

## 13. 60-second project explanation

This is an Internship Application Tracker API built using Java Spring Boot. It helps users manage internship applications by storing company name, role, platform, status, applied date, and notes. I implemented CRUD APIs, status filtering, company search, validation, exception handling, and database persistence using Spring Data JPA with H2 database. The project follows a layered backend architecture: Controller handles requests, Service handles business logic, Repository interacts with the database, and Entity maps the Java object to a database table.
