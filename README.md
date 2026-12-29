# Learning Management System (LMS)

## Project Overview
The Learning Management System (LMS) is a web-based application developed to simplify online learning and course management. It allows students to register, log in, view courses, enroll in courses, access assignments, and submit their work. Instructors can create and manage courses and assignments.

## Technologies Used
- **Frontend:** React.js, HTML, CSS, JavaScript
- **Backend:** Java, Spring Boot
- **Database:** MySQL
- **API Testing:** Postman
- **Build Tool:** Maven

## Features
1. Student registration and login.
2. Course creation and course listing.
3. Student course enrollment.
4. Assignment creation and listing.
5. Assignment submission by students.
6. MySQL database integration.
7. REST API communication between frontend and backend.

## Project Structure

```text
learning-management-system/
├── backend/
│   └── auth-service/
│       └── auth-service/
├── frontend/
├── database/
├── docs/
├── .gitignore
└── README.md
```

## Database
Database name: `lms_db`

Main tables:
- users
- courses
- enrollments
- assignments
- submissions
- quizzes
- quiz_questions

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/users/register | Register a user |
| POST | /api/users/login | User login |
| POST | /api/courses | Create a course |
| GET | /api/courses | View courses |
| POST | /api/enrollments | Enroll in a course |
| GET | /api/enrollments | View enrollments |
| POST | /api/assignments | Create an assignment |
| GET | /api/assignments | View assignments |
| POST | /api/submissions | Submit an assignment |
| GET | /api/submissions | View submissions |

## How to Run the Project

### Backend
1. Configure MySQL and create the database `lms_db`.
2. Configure your local database credentials in `application.properties`.
3. Open the backend folder in the terminal.
4. Run:

```powershell
.\mvnw.cmd spring-boot:run
```

Backend runs at: `http://localhost:8081`

### Frontend
1. Open the frontend folder in another terminal.
2. Install dependencies:

```powershell
npm install
```

3. Start the application:

```powershell
npm run dev
```

Frontend runs at: `http://localhost:5173`

## Testing
The REST APIs were tested using Postman. Database operations were verified using MySQL Workbench. Frontend and backend integration was tested through the application.

## Conclusion
The project demonstrates a basic Learning Management System using React, Spring Boot, and MySQL. It provides essential functionalities for user management, course enrollment, and assignment submission.
