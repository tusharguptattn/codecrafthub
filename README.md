# CodeCraftHub

CodeCraftHub is a simple Spring Boot REST API project designed for developers who want to track courses they plan to learn.

This project is intentionally built without a database to help beginners focus on understanding REST APIs, Spring Boot fundamentals, JSON processing, and file-based data storage.

---

## Features

* Create a new course
* View all courses
* View a course by ID
* Update course details
* Delete a course
* Store data in a local JSON file (`courses.json`)
* Auto-generate course IDs
* Auto-generate creation timestamps
* Input validation
* Custom error handling
* Beginner-friendly Spring Boot architecture

---

## Technology Stack

* Java 17+
* Spring Boot
* Maven
* Jackson JSON Processor
* Bean Validation (Jakarta Validation)

---

## Project Structure

```text
CodeCraftHub
│
├── src/main/java/com/codecrafthub
│   ├── controller
│   │   └── CourseController.java
│   │
│   ├── service
│   │   └── CourseService.java
│   │
│   ├── model
│   │   └── Course.java
│   │
│   ├── exception
│   │   ├── CourseNotFoundException.java
│   │   └── InvalidCourseException.java
│   │
│   └── CodeCraftHubApplication.java
│
├── courses.json
├── pom.xml
└── README.md
```

---

# Installation

## Prerequisites

Make sure the following software is installed:

* Java 17 or later
* Maven 3.8+
* Git (optional)
* Postman (recommended for API testing)

---

## Clone the Project

```bash
git clone https://github.com/your-username/CodeCraftHub.git
```

```bash
cd CodeCraftHub
```

---

## Build the Project

```bash
mvn clean install
```

---

# Running the Application

Start the Spring Boot application:

```bash
mvn spring-boot:run
```

Or run the generated JAR:

```bash
java -jar target/codecrafthub-1.0.0.jar
```

---

## Verify Application Startup

If the application starts successfully, you should see logs similar to:

```text
Started CodeCraftHubApplication in 2.5 seconds
```

The API will be available at:

```text
http://localhost:8080
```

---

# Data Storage

This project stores all course data in a file named:

```text
courses.json
```

If the file does not exist, it will be automatically created when the application starts.

Example:

```json
[
  {
    "id": 1,
    "name": "Spring Boot",
    "description": "Learn REST APIs",
    "target_date": "2026-08-01",
    "status": "In Progress",
    "created_at": "2026-06-09T10:15:30"
  }
]
```

---

# API Documentation

Base URL:

```text
http://localhost:8080/api/courses
```

---

## Create Course

### Request

```http
POST /api/courses
```

### Request Body

```json
{
  "name": "Spring Boot",
  "description": "Learn REST APIs",
  "target_date": "2026-08-01",
  "status": "Not Started"
}
```

### Success Response

```json
{
  "id": 1,
  "name": "Spring Boot",
  "description": "Learn REST APIs",
  "target_date": "2026-08-01",
  "status": "Not Started",
  "created_at": "2026-06-09T10:15:30"
}
```

---

## Get All Courses

### Request

```http
GET /api/courses
```

### Response

```json
[
  {
    "id": 1,
    "name": "Spring Boot",
    "description": "Learn REST APIs",
    "target_date": "2026-08-01",
    "status": "In Progress",
    "created_at": "2026-06-09T10:15:30"
  }
]
```

---

## Get Course By ID

### Request

```http
GET /api/courses/1
```

### Response

```json
{
  "id": 1,
  "name": "Spring Boot",
  "description": "Learn REST APIs",
  "target_date": "2026-08-01",
  "status": "In Progress",
  "created_at": "2026-06-09T10:15:30"
}
```

---

## Update Course

### Request

```http
PUT /api/courses/1
```

### Request Body

```json
{
  "name": "Spring Boot Advanced",
  "description": "Master Spring Boot",
  "target_date": "2026-09-01",
  "status": "Completed"
}
```

### Response

```json
{
  "id": 1,
  "name": "Spring Boot Advanced",
  "description": "Master Spring Boot",
  "target_date": "2026-09-01",
  "status": "Completed",
  "created_at": "2026-06-09T10:15:30"
}
```

---

## Delete Course

### Request

```http
DELETE /api/courses/1
```

### Response

```json
{
  "message": "Course deleted successfully"
}
```

---

# Validation Rules

| Field       | Required | Notes                 |
| ----------- | -------- | --------------------- |
| name        | Yes      | Cannot be blank       |
| description | Yes      | Cannot be blank       |
| target_date | Yes      | Format YYYY-MM-DD     |
| status      | Yes      | Must be a valid value |

---

## Allowed Status Values

Only the following values are accepted:

```text
Not Started
In Progress
Completed
```

Any other value will result in a validation error.

---

# Error Handling

## Course Not Found

Response Code:

```http
404 Not Found
```

Response:

```json
{
  "error": "Course with id 99 not found"
}
```

---

## Invalid Status

Response Code:

```http
400 Bad Request
```

Response:

```json
{
  "error": "Status must be one of: Not Started, In Progress, Completed"
}
```

---

## Missing Required Fields

Response Code:

```http
400 Bad Request
```

Response:

```json
{
  "name": "name is required",
  "description": "description is required"
}
```

---

## File Read/Write Error

Response Code:

```http
500 Internal Server Error
```

Response:

```json
{
  "error": "Error writing courses.json"
}
```

---

# Testing with Postman

### Create Course

1. Open Postman
2. Select POST
3. Enter:

```text
http://localhost:8080/api/courses
```

4. Choose Body → Raw → JSON
5. Paste request JSON
6. Click Send

---

# Troubleshooting

## Application Won't Start

### Cause

Java version is too old.

### Solution

Verify Java version:

```bash
java -version
```

Use Java 17 or later.

---

## Port 8080 Already In Use

### Cause

Another application is using port 8080.

### Solution

Change the port in:

```properties
src/main/resources/application.properties
```

```properties
server.port=8081
```

---

## courses.json Not Created

### Cause

Application lacks file system permissions.

### Solution

Ensure the application has write permissions in the project directory.

---

## Maven Build Fails

### Solution

Clear Maven cache and rebuild:

```bash
mvn clean
mvn install
```

---

## Invalid Date Format

### Incorrect

```json
{
  "target_date": "01-08-2026"
}
```

### Correct

```json
{
  "target_date": "2026-08-01"
}
```

---

# Future Enhancements

* Add Swagger/OpenAPI documentation
* Add course search functionality
* Add filtering by status
* Add pagination
* Integrate MySQL/PostgreSQL
* Add Spring Security authentication
* Add user-specific course tracking

---

# Author

CodeCraftHub was created as a beginner-friendly Spring Boot REST API project for learning backend development concepts including:

* REST APIs
* Spring Boot
* File-based persistence
* JSON processing with Jackson
* Validation and exception handling
