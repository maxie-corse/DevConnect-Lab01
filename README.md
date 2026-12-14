# DevConnect - Lab 01

## Group
Group C

## Project Description

DevConnect is a Spring Boot REST API application that manages developer profiles and collaborative projects.

This lab implements the Developer and Project modules using Spring Boot, Java, PostgreSQL, Spring Data JPA and DTOs.

## Technologies Used

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- Postman

## Prerequisites

- Java JDK 17 or newer
- PostgreSQL
- Git
- Postman (for API testing)

## Database Setup

Create a PostgreSQL database named:

`devconnectc`

Configure the following environment variables before running the application:

- DB_URL
- DB_USERNAME
- DB_PASSWORD

Example JDBC URL:

`jdbc:postgresql://localhost:5432/devconnectc`

Do not commit database passwords or credentials.

## Running the Application

Open the project directory in VS Code.

Set the database environment variables in PowerShell, then execute:

`.\mvnw.cmd clean test`

To start the application:

`.\mvnw.cmd spring-boot:run`

The application runs on:

`http://localhost:8080`

## Developer API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/v1/developers | Create developer |
| GET | /api/v1/developers | Retrieve all developers |
| GET | /api/v1/developers/{id} | Retrieve developer by ID |
| GET | /api/v1/developers/search?skill=Java | Search developers by skill |
| PUT | /api/v1/developers/{id} | Full update |
| PATCH | /api/v1/developers/{id} | Partial update |

## Project API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/v1/projects | Create project |
| GET | /api/v1/projects | Retrieve all projects |
| GET | /api/v1/projects/{projectId} | Retrieve project by ID |
| GET | /api/v1/projects/search?skill=Java | Search projects by skill |
| GET | /api/v1/projects/developer/{developerId} | Retrieve projects associated with a developer |
| PUT | /api/v1/projects/{projectId} | Full update |
| PATCH | /api/v1/projects/{projectId} | Partial update |

## DTO Contracts

### Developer

Create and update requests support:

- name
- email
- phoneNumber
- bio
- city
- yearsOfExperience
- githubUrl
- linkedInUrl
- skillIds

Developer responses include server-generated IDs, timestamps and skill summaries.

### Project

Create and update requests support:

- projectTitle
- projectDescription
- ownerDeveloperId
- skills
- techStackIds
- gitHubUrl

Project responses include project details, owner summary, tech-stack summaries and member developer IDs.

## Update Behaviour

PUT replaces the permitted editable fields.

PATCH updates only supplied fields.

Under the implemented PATCH contract, omitted and explicitly null fields remain unchanged. Empty arrays clear the corresponding collections.

## Testing

Testing was performed using Postman.

The following operations were checked:

- Developer creation, retrieval and listing
- Developer full and partial updates
- Developer skill search
- Project creation, retrieval and listing
- Project full and partial updates
- Project skill search
- Projects by developer ID
- Unknown ID and applicable conflict cases
- Database persistence across application restart
- Response DTO structure

See the Postman collection in the `postman` directory.

## Repository Structure

The application follows a layered architecture:

- Controller
- Service
- Repository
- Entity / Model
- DTO

