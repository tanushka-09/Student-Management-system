# Student Management System

A beginner-friendly Student Management System REST API built with **Java, Spring Boot, Spring Data JPA, and MySQL**.

## Features
- Add a student
- View all students
- View a student by ID
- Update student details
- Delete a student
- Search students by name
- Import students from an Excel `.xlsx` file

## Student fields
- Student Name
- Father Name
- Mother Name
- Date of Birth
- Gender
- Class

## Technologies
- Java 17
- Spring Boot 3
- Spring Data JPA / Hibernate
- MySQL
- Apache POI (Excel import)
- Maven

## Requirements
- JDK 17 or later
- MySQL Server and MySQL Workbench
- IntelliJ IDEA, Eclipse, or VS Code with Java extensions
- Postman (recommended for testing APIs)

## Run the project
1. Clone or download this repository.
2. Open it as a Maven project in your IDE.
3. In MySQL Workbench, create the database:
   ```sql
   CREATE DATABASE student_management;
   ```
4. Open `src/main/resources/application.properties`.
5. Replace `YOUR_MYSQL_PASSWORD` with your MySQL root password. Do not upload your real password to GitHub.
6. Run `StudentManagementApplication.java`.
7. The API starts at `http://localhost:8080`.

## API endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/students` | Get all students |
| GET | `/api/students/{id}` | Get one student |
| GET | `/api/students/search?name=tan` | Search by name |
| POST | `/api/students` | Add a student |
| PUT | `/api/students/{id}` | Update a student |
| DELETE | `/api/students/{id}` | Delete a student |
| POST | `/api/students/import` | Import Excel file |

### Example: Add a student
Send a `POST` request to `http://localhost:8080/api/students` with JSON:

```json
{
  "studentName": "Aarav Sharma",
  "fatherName": "Rajesh Sharma",
  "motherName": "Neha Sharma",
  "dob": "2007-04-15",
  "gender": "Male",
  "className": "10"
}
```

### Import from Excel
Send a `POST` request to `http://localhost:8080/api/students/import` using `multipart/form-data`:
- Key: `file`
- Type: File
- Value: your `.xlsx` file

The first worksheet must have a header row. Use these six columns in this exact order:

| Student Name | Father Name | Mother Name | DOB | Gender | Class |
|---|---|---|---|---|---|
| Aarav Sharma | Rajesh Sharma | Neha Sharma | 2007-04-15 | Male | 10 |

DOB can be an Excel date cell or text in `yyyy-MM-dd` format.

## GitHub upload
Create a repository named `student-management-system`, then upload the project folder. Before publishing, make sure your actual MySQL password is not present in any committed file.

## Future improvements
- Add a web-based user interface
- Add login and role-based access
- Add pagination and input validation messages
- Export student records to Excel/PDF
