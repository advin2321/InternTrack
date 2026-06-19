# Internship Application Tracker API

A small Java Spring Boot REST API for tracking internship/job applications.

This project is intentionally simple and interview-friendly. It demonstrates Java OOP, REST APIs, layered architecture, validation, exception handling, Spring Data JPA, and an H2 in-memory database.

## Tech Stack

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Maven

## Features

- Add a new internship/job application
- View all applications
- View one application by ID
- Update application status
- Delete an application
- Filter by status
- Search by company name
- Input validation
- Centralized exception handling
- H2 database console for checking stored records

## Project Structure

```text
src/main/java/com/example/internshiptracker
├── controller   -> Handles HTTP requests
├── dto          -> Request and response objects
├── entity       -> Database model/entity
├── exception    -> Custom errors and global exception handler
├── repository   -> Database access layer
├── service      -> Business logic layer
└── InternshipTrackerApplication.java
```

## How to Run

### Prerequisites

Install:

- Java 17 or newer
- Maven

### Run the project

```bash
mvn spring-boot:run
```

The API will run at:

```text
http://localhost:8080
```

## H2 Database Console

Open:

```text
http://localhost:8080/h2-console
```

Use these values:

```text
JDBC URL: jdbc:h2:mem:internship_tracker_db
Username: sa
Password: leave empty
```

## Application Status Values

Use these exact values:

```text
APPLIED
SHORTLISTED
INTERVIEW
OFFER
REJECTED
```

## API Endpoints

### 1. Get all applications

```http
GET /api/applications
```

### 2. Get application by ID

```http
GET /api/applications/1
```

### 3. Create application

```http
POST /api/applications
Content-Type: application/json
```

```json
{
  "companyName": "Amazon",
  "role": "Software Development Intern",
  "platform": "Company Careers Page",
  "status": "APPLIED",
  "appliedDate": "2026-06-10",
  "notes": "Need to prepare Java basics and project explanation."
}
```

### 4. Update application

```http
PUT /api/applications/1
Content-Type: application/json
```

```json
{
  "companyName": "Amazon",
  "role": "Software Development Intern",
  "platform": "Company Careers Page",
  "status": "SHORTLISTED",
  "appliedDate": "2026-06-10",
  "notes": "Shortlisted. Prepare hiring manager round."
}
```

### 5. Delete application

```http
DELETE /api/applications/1
```

### 6. Filter by status

```http
GET /api/applications/status/SHORTLISTED
```

### 7. Search by company name

```http
GET /api/applications/search?companyName=amazon
```

## Example cURL Commands

Create application:

```bash
curl -X POST http://localhost:8080/api/applications \
  -H "Content-Type: application/json" \
  -d '{
    "companyName": "Amazon",
    "role": "Software Development Intern",
    "platform": "Company Careers Page",
    "status": "APPLIED",
    "appliedDate": "2026-06-10",
    "notes": "Need to prepare Java basics and project explanation."
  }'
```

Get all applications:

```bash
curl http://localhost:8080/api/applications
```

Update status:

```bash
curl -X PUT http://localhost:8080/api/applications/1 \
  -H "Content-Type: application/json" \
  -d '{
    "companyName": "Amazon",
    "role": "Software Development Intern",
    "platform": "Company Careers Page",
    "status": "SHORTLISTED",
    "appliedDate": "2026-06-10",
    "notes": "Shortlisted. Prepare hiring manager round."
  }'
```

## Resume Bullet Points

You can write this in your resume:

- Built a Java Spring Boot REST API to manage internship applications with CRUD operations and status tracking.
- Used Spring Data JPA with H2 database for persistence and implemented a layered architecture using Controller, Service, Repository, DTO, and Entity layers.
- Added request validation and centralized exception handling to improve API reliability and maintainability.

Do not write "expert in Java". Safer wording:

- Java Spring Boot project exposure
- Java OOP, REST APIs, CRUD operations
- Basic Spring Data JPA and database integration

## How to Explain This Project in Interview

Use this explanation:

> This project is an Internship Application Tracker. The purpose is to manage applications to different companies and track their current status like Applied, Shortlisted, Interview, Offer, and Rejected. I built it using Java Spring Boot because Spring Boot is commonly used for backend REST APIs. The project follows a layered architecture: Controller receives the request, Service contains business logic, Repository talks to the database, and Entity maps to the database table.

## Request Flow

```text
Client/Postman
    ↓
Controller
    ↓
Service
    ↓
Repository
    ↓
H2 Database
```

Example:

1. User sends POST request to `/api/applications`.
2. Controller receives JSON data.
3. DTO validates the input.
4. Service creates the application object.
5. Repository saves it in the database.
6. API returns the saved application response.

## Future Improvements

- Add user login and JWT authentication
- Add MySQL/PostgreSQL instead of H2
- Add frontend using React
- Add dashboard for application statistics
- Add reminder system for upcoming interviews
