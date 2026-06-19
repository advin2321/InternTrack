# InternTrack - Internship Application Tracker API

A Java Spring Boot REST API for tracking internship and job applications.

InternTrack helps users manage applications by storing company details, role information, application status, platform, applied date, and notes. The project follows a clean layered backend architecture and provides REST APIs for CRUD operations, status filtering, and company search.

## Tech Stack

* Java 17
* Spring Boot
* Spring Web
* Spring Data JPA
* H2 Database
* Maven

## Features

* Add internship/job applications
* View all applications
* View a single application by ID
* Update application details and status
* Delete application records
* Filter applications by status
* Search applications by company name
* Input validation
* Centralized exception handling
* H2 database console for development/testing

## Project Structure

```text
src/main/java/com/example/internshiptracker
├── controller   -> Handles REST API requests
├── dto          -> Request and response objects
├── entity       -> Database model/entity
├── exception    -> Custom exceptions and global exception handling
├── repository   -> Data access layer
├── service      -> Business logic layer
└── InternshipTrackerApplication.java
```

## How to Run

### Prerequisites

Install:

* Java 17 or newer
* Maven

### Start the application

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

Use these exact status values:

```text
APPLIED
SHORTLISTED
INTERVIEW
OFFER
REJECTED
```

## API Endpoints

### Get all applications

```http
GET /api/applications
```

### Get application by ID

```http
GET /api/applications/{id}
```

### Create application

```http
POST /api/applications
Content-Type: application/json
```

Example request:

```json
{
  "companyName": "Amazon",
  "role": "Software Development Intern",
  "platform": "Company Careers Page",
  "status": "APPLIED",
  "appliedDate": "2026-06-10",
  "notes": "Prepare Java basics and project explanation."
}
```

### Update application

```http
PUT /api/applications/{id}
Content-Type: application/json
```

Example request:

```json
{
  "companyName": "Amazon",
  "role": "Software Development Intern",
  "platform": "Company Careers Page",
  "status": "SHORTLISTED",
  "appliedDate": "2026-06-10",
  "notes": "Shortlisted for next round."
}
```

### Delete application

```http
DELETE /api/applications/{id}
```

### Filter by status

```http
GET /api/applications/status/{status}
```

Example:

```http
GET /api/applications/status/SHORTLISTED
```

### Search by company name

```http
GET /api/applications/search?companyName=amazon
```

## Example cURL Commands

Create an application:

```bash
curl -X POST http://localhost:8080/api/applications \
  -H "Content-Type: application/json" \
  -d '{
    "companyName": "Amazon",
    "role": "Software Development Intern",
    "platform": "Company Careers Page",
    "status": "APPLIED",
    "appliedDate": "2026-06-10",
    "notes": "Prepare Java basics and project explanation."
  }'
```

Get all applications:

```bash
curl http://localhost:8080/api/applications
```

Update an application:

```bash
curl -X PUT http://localhost:8080/api/applications/1 \
  -H "Content-Type: application/json" \
  -d '{
    "companyName": "Amazon",
    "role": "Software Development Intern",
    "platform": "Company Careers Page",
    "status": "SHORTLISTED",
    "appliedDate": "2026-06-10",
    "notes": "Shortlisted for next round."
  }'
```

Delete an application:

```bash
curl -X DELETE http://localhost:8080/api/applications/1
```

## Request Flow

```text
Client / Postman
        ↓
Controller
        ↓
Service
        ↓
Repository
        ↓
H2 Database
```

## Future Improvements

* Add user authentication
* Add JWT-based authorization
* Replace H2 with MySQL/PostgreSQL for production use
* Add frontend dashboard
* Add analytics for application status
* Add reminders for interviews and follow-ups
