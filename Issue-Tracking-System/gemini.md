# Issue Tracking System Backend

## Overview
This project implements a microservices-based backend for an Issue Tracking System. It is designed to manage users, projects, and issues, providing a robust and scalable foundation for a modern web application.

## Microservices

The backend is composed of the following microservices:

*   **`api-gateway`**: Acts as the entry point for all client requests, handling routing, load balancing, and potentially authentication/authorization.
*   **`eureka-service`**: A service registry that allows microservices to register themselves and discover other services.
*   **`user-service`**: Manages user-related functionalities, including user registration, login, and user profile management.
*   **`project-service`**: Handles all operations related to project management, such as creating, updating, retrieving, and deleting projects.
*   **`issue-service`**: Manages issue-related functionalities, including creating, updating, retrieving, and deleting issues within projects.

## Technologies Used
*   **Spring Boot**: Framework for building stand-alone, production-grade Spring applications.
*   **Java**: Primary programming language.
*   **Maven**: Build automation tool.
*   **Spring Data JPA / Hibernate**: For database interaction and ORM.
*   **Spring Cloud Eureka**: For service discovery.
*   **Lombok**: To reduce boilerplate code.
*   **Swagger/OpenAPI**: For API documentation.
*   **Jakarta Validation**: For data validation.

## Key Findings for Frontend Integration

### Data Models
The following are the JSON structures for the main entities:

*   **User**
    ```json
    {
      "userId": "number",
      "role": "string (Enum: Role)",
      "email": "string",
      "name": "string",
      "password": "string",
      "profile": "string"
    }
    ```

*   **Project**
    ```json
    {
      "projectId": "number",
      "projectOwner": "number",
      "projectName": "string",
      "startDate": "string (date)",
      "endDate": "string (date)"
    }
    ```

*   **Issue**
    ```json
    {
      "issueId": "number",
      "assignee": "number",
      "createdBy": "number",
      "projectId": "number",
      "summary": "string",
      "description": "string",
      "priority": "string (Enum: Priority)",
      "status": "string (Enum: Status)",
      "type": "string (Enum: IssueType)",
      "sprint": "string",
      "storyPoint": "number",
      "tags": "string",
      "createdOn": "string (date)",
      "lastUpdated": "string (date)"
    }
    ```
    The field name for story points is `storyPoint`.

### Enum Mappings
The backend uses **String** values for `Status`, `Priority`, and `Type` fields.

*   **`Status` Enum Values:** `TODO`, `DEVELOPMENT`, `TESTING`, `COMPLETED`
*   **`Priority` Enum Values:** `LOW`, `MEDIUM`, `HIGH`
*   **`IssueType` Enum Values:** `BUG`, `TASK`, `STORY`
*   **`Role` Enum Values:** `ASSIGNEE`, `PROJECT_OWNER`, `ADMIN`

### Validation Logic
*   **Summary Length**: No specific length constraints are enforced by the backend for the `summary` field.
*   **Story Point**: The `storyPoint` field has a minimum value of 1 (`@Min(value=1)`). There is **no backend validation for `storyPoint` being a prime number**; this check must be implemented in the frontend if required.
*   **Missing Validation**: The `createIssue` endpoint in `IssueController` is currently missing the `@Valid` annotation on its `CreateIssueDto` parameter, meaning input validation for new issues is not being applied. This is a potential bug.

### Login Response
The `/api/users/login` endpoint returns the **`User` object** upon successful login, not a JWT token. Frontend should store relevant user details from this object for authentication.

### Search & Filter
The `GET /api/issues` endpoint **does not support search or filter parameters**. For RegEx search on `summary` and `description`, the frontend must fetch all issues and perform the filtering client-side.

### CORS
CORS is already configured for `http://localhost:5173` across all relevant controllers (`IssueController`, `ProjectController`, `UserController`). Your Vite frontend should be able to connect without further configuration.
**Tech Stack:** React (Vite), React Bootstrap, Axios, React Router Dom.
**Backend:** Spring Boot Microservices (Java).

---

## 1. System Architecture & Network
The frontend communicates with three independent backend services.
- **User Service:** `http://localhost:8080/api/users` (Auth, Profile, Admin User Mgmt)
- **Project Service:** `http://localhost:8081/api/projects` (Project CRUD)
- **Issue Service:** `http://localhost:8082/api/issues` (Sprint/Issue/Story Logic)

---

## 2. Core Functional Requirements

### Roles & Permissions
- **ADMIN (Hardcoded):** Can view all users and delete users. Access via `/admin`.
- **PROJECT_OWNER:** Can create projects and issues. Access via `/owner`.
- **ASSIGNEE:** Can view assigned tasks and update status. Access via `/assignee`.

### Business Rules (Frontend Validation)
- **Story Points:** Must be a **PRIME NUMBER**. Validation must happen before form submission.
- **Summary/Title:** No special characters except `{-, / , |, . }`. Max 150 chars.
- **Project Dates:** End Date cannot be earlier than Start Date.
- **Search:** Implement Client-side **RegEx Search** on Summary and Description.
- **Auth:** Use **sessionStorage** to persist `userId` and `role`.

---

## 3. Directory Structure
All development MUST follow this structure:
- `src/services/api.js` -> Axios instances for all 3 ports.
- `src/components/auth/` -> Login.jsx, Signup.jsx.
- `src/components/admin/` -> UserList.jsx.
- `src/components/owner/` -> ProjectForm.jsx, IssueForm.jsx, KanbanBoard.jsx.
- `src/components/assignee/` -> AssigneeDashboard.jsx, IssueDetail.jsx.
- `src/components/shared/` -> Navigation.jsx, ProtectedRoute.jsx.

---

## 4. Implementation Phase Strategy

### Phase 1: The Foundation
- Setup Axios interceptors and instances.
- Setup `BrowserRouter` with Nested Routes.
- Create `ProtectedRoute` logic for session validation.

### Phase 2: Authentication
- **Login:** Handle 3-way routing (Admin/Owner/Assignee).
- **Signup:** Controlled components with URL validation for profile images.

### Phase 3: Role Dashboards
- **Admin:** User management table with Delete action.
- **Owner:** Project dropdown, Project/Issue creation (Uncontrolled vs Controlled).
- **Kanban:** 4-column layout (TODO, DEVELOPMENT, TESTING, COMPLETED).

### Phase 4: Integration
- Search Bar RegEx logic.
- Logout & Session Clearing.