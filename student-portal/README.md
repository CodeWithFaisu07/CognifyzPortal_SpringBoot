# 🎓 Cognifyz Student Registration & Activity Management Portal
### Java Spring Boot Backend · Thymeleaf Frontend · REST API

**Author:** Md Faisal Khan  
**Intern ID:** CTI/A1/C358305  
**Organisation:** Cognifyz IT Solutions Pvt. Ltd.  
**Domain:** Full Stack Development  

---

## 🏗️ Architecture Overview

```
Client (Browser)
     │
     ├── GET  /              →  WebController  →  index.html   (Registration Form)
     ├── POST /register      →  WebController  →  StudentService  →  result.html
     ├── GET  /dashboard     →  WebController  →  StudentService  →  dashboard.html
     │
     └── REST API (called by dashboard.js via Fetch)
          ├── GET    /api/students        →  StudentApiController
          ├── GET    /api/students/{id}   →  StudentApiController
          ├── POST   /api/students        →  StudentApiController
          ├── PUT    /api/students/{id}   →  StudentApiController
          └── DELETE /api/students/{id}  →  StudentApiController
```

## 📁 Project Structure

```
student-portal/
│
├── backend/                              ← Java Spring Boot project
│   ├── pom.xml                           ← Maven dependencies
│   └── src/
│       ├── main/
│       │   ├── java/com/cognifyz/studentportal/
│       │   │   ├── StudentPortalApplication.java   ← Entry point
│       │   │   ├── controller/
│       │   │   │   ├── StudentApiController.java   ← REST API (5 endpoints)
│       │   │   │   └── WebController.java          ← Thymeleaf page routes
│       │   │   ├── model/
│       │   │   │   └── Student.java                ← Entity + Bean Validation
│       │   │   ├── dto/
│       │   │   │   ├── StudentResponseDTO.java     ← Hides password from API
│       │   │   │   └── ApiResponse.java            ← Generic response wrapper
│       │   │   ├── service/
│       │   │   │   └── StudentService.java         ← Business logic layer
│       │   │   ├── repository/
│       │   │   │   └── StudentRepository.java      ← In-memory ConcurrentHashMap
│       │   │   └── exception/
│       │   │       ├── StudentNotFoundException.java
│       │   │       └── GlobalExceptionHandler.java ← Centralised error handling
│       │   └── resources/
│       │       ├── templates/                      ← Thymeleaf HTML templates
│       │       │   ├── index.html                  ← Registration form
│       │       │   ├── result.html                 ← Success page
│       │       │   └── dashboard.html              ← Dashboard + API panel
│       │       ├── static/
│       │       │   ├── css/
│       │       │   │   ├── style.css               ← Main styles
│       │       │   │   └── dashboard.css           ← Dashboard styles
│       │       │   └── js/
│       │       │       ├── validation.js           ← Client-side validation
│       │       │       └── dashboard.js            ← Fetch API + DOM updates
│       │       └── application.properties          ← Spring Boot config
│       └── test/
│           └── java/com/cognifyz/studentportal/
│               └── StudentPortalApplicationTests.java
│
└── README.md
```

## 🔄 Node.js → Spring Boot Migration Map

| Node.js (Original)             | Java Spring Boot (This Project)         |
|--------------------------------|-----------------------------------------|
| `server.js`                    | `StudentPortalApplication.java`         |
| `express()`                    | `@SpringBootApplication`                |
| `routes/studentRoutes.js`      | `WebController.java`                    |
| `routes/apiRoutes.js`          | `StudentApiController.java`             |
| `controllers/studentController.js` | `StudentService.java`               |
| Plain JS array (`students[]`)  | `StudentRepository` (ConcurrentHashMap) |
| `express-validator`            | Jakarta Bean Validation (`@Valid`)      |
| EJS templates (`.ejs`)         | Thymeleaf templates (`.html`)           |
| `app.use(express.json())`      | Built-in Spring Boot JSON handling      |
| `res.json({...})`              | `ResponseEntity<ApiResponse<T>>`        |
| `app.locals.students`          | `@Repository` bean (Spring managed)     |
| `nextId++`                     | `AtomicLong` (thread-safe)              |

## 🚀 How to Run

### Prerequisites
- **Java 17+** → `java -version`
- **Maven 3.8+** → `mvn -version`

### Steps

```bash
# 1. Clone / extract the project
cd student-portal/backend

# 2. Build the project
mvn clean install

# 3. Run the Spring Boot application
mvn spring-boot:run
```

### Open in browser
```
http://localhost:8080
```

---

## 🌐 REST API Reference

**Base URL:** `http://localhost:8080/api`

| Method   | Endpoint              | Description            | Body Required |
|----------|-----------------------|------------------------|---------------|
| `GET`    | `/students`           | Get all students       | ❌            |
| `GET`    | `/students/{id}`      | Get student by ID      | ❌            |
| `POST`   | `/students`           | Register new student   | ✅ JSON       |
| `PUT`    | `/students/{id}`      | Update student         | ✅ JSON       |
| `DELETE` | `/students/{id}`      | Delete student         | ❌            |

### POST /api/students — Request Body
```json
{
  "name":     "Arjun Sharma",
  "email":    "arjun@example.com",
  "phone":    "9876543210",
  "branch":   "CSE",
  "year":     2,
  "activity": "Web Development",
  "password": "Secure@123"
}
```

### Successful Response
```json
{
  "success": true,
  "message": "Student registered successfully!",
  "data": {
    "id": 1,
    "name": "Arjun Sharma",
    "email": "arjun@example.com",
    "phone": "9876543210",
    "branch": "CSE",
    "year": 2,
    "activity": "Web Development",
    "registeredAt": "05/07/2026, 09:12:00"
  }
}
```

### Validation Error Response (400)
```json
{
  "success": false,
  "message": "Validation failed. Please fix the errors below.",
  "errors": [
    "Name must be at least 2 characters.",
    "Please enter a valid email address."
  ]
}
```

---

## 🛠️ Tech Stack

| Layer      | Technology                        |
|------------|-----------------------------------|
| Language   | Java 17                           |
| Framework  | Spring Boot 3.2.5                 |
| Web Layer  | Spring MVC (`@RestController`)    |
| Templates  | Thymeleaf                         |
| Validation | Jakarta Bean Validation (`@Valid`)|
| Build Tool | Maven                             |
| Frontend   | HTML5, CSS3, Bootstrap 5, Vanilla JS |
| Storage    | In-memory (`ConcurrentHashMap`)   |

---

## 📸 Screenshots to Capture for GitHub

1. Registration form → `/`
2. Validation errors triggered
3. Success result page → `/result`
4. Dashboard with student records → `/dashboard`
5. Live search/filter working
6. Edit modal open
7. API Panel — POST request + response log
8. DELETE request in response log

---

*Built with ❤️ for Cognifyz Technologies Internship Program*
