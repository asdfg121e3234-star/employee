# Employee Directory + Work Management

A full-featured employee directory and work management web application for organizations. Supports role-based access (Admin, Manager, Employee), project/task management, attendance, leaves, file uploads, and exports.

## Features
- Role-based access: Admin, Manager, Employee
- Employee management, departments, projects, tasks
- Attendance, leave requests, approvals
- File uploads (profile photos, attachments)
- Export to Excel/PDF
- Dashboards and search/filter
- Audit logs

## Tech Stack
- Frontend: HTML, CSS, JavaScript
- Backend: Java 17+, Spring Boot, Spring Data JPA, Spring Security (JWT)
- Database: MySQL
- File Storage: Local filesystem
- Build: Maven
- Tests: JUnit (backend)

## Prerequisites
- Java 17+
- Maven
- MySQL

## Setup
1. Create MySQL database `employee_directory_dev`.
2. Import `database/schema.sql` and `backend/src/main/resources/data/seed.sql`.
3. Copy `.env.example` to `.env` and fill in values.
4. Configure `application.properties` with your environment variables.
5. Build backend:
   ```sh
   mvn clean package
   java -jar target/employee-directory-0.0.1-SNAPSHOT.jar
   ```
6. Serve frontend (open `frontend/index.html` or use a static server).

## Sample Credentials
- Admin: admin@company / Admin@123
- Manager: manager@company / Manager@123
- Employee: employee1@company / Employee@123

## API Endpoints
- Auth: `/api/auth/login`, `/api/auth/register`
- Admin: `/api/admin/employees`, `/api/admin/departments`, `/api/admin/reports`
- Manager: `/api/manager/projects`, `/api/manager/tasks`, `/api/manager/team`, `/api/manager/leaves`
- Employee: `/api/employee/me`, `/api/employee/tasks`, `/api/employee/attendance`, `/api/employee/leaves`
- Public: `/api/public/employees`, `/api/public/projects`
- Files: `/api/files/{type}/{filename}`

## Running Tests
- Backend: `mvn test`
- Frontend: See `tests/frontend/README.md`

## Production Notes
- Use HTTPS, rotate JWT_SECRET, move file storage to S3, enable CORS/rate-limiting, set secure cookie flags for sessions.

## License
MIT
