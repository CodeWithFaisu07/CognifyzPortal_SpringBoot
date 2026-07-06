# 🎓 Cognifyz Student Registration & Activity Management Portal

A full-stack **Student Registration & Activity Management Portal** built using **Java Spring Boot**, **Thymeleaf**, and **REST APIs**. The application allows students to register, view records through an interactive dashboard, and perform complete CRUD operations. It demonstrates Spring Boot MVC architecture, Bean Validation, layered architecture, and frontend integration using HTML, CSS, Bootstrap, and JavaScript.

---

## 📌 Project Information

**Author:** Md Faisal Khan

**Intern ID:** CTI/A1/C358305

**Organisation:** Cognifyz IT Solutions Pvt. Ltd.

**Domain:** Full Stack Development

---

## ✨ Features

- ✅ Student Registration Form
- ✅ Client-side Form Validation
- ✅ Server-side Bean Validation
- ✅ Interactive Dashboard
- ✅ Complete CRUD Operations
- ✅ RESTful API
- ✅ Live Search & Filter
- ✅ Edit Student Details
- ✅ Delete Student Records
- ✅ Responsive Bootstrap UI
- ✅ Global Exception Handling
- ✅ Thread-safe In-Memory Storage
- ✅ DTO-based API Responses (Password Hidden)

---

# 🏗 Architecture Overview

```
                    Client (Browser)
                           │
        ┌──────────────────┴──────────────────┐
        │                                     │
        ▼                                     ▼
 Thymeleaf Pages                        REST API
(WebController)                 (StudentApiController)
        │                                     │
        └──────────────┬──────────────────────┘
                       ▼
                Student Service
              (Business Logic Layer)
                       │
                       ▼
             Student Repository
      (ConcurrentHashMap + AtomicLong)
```

---

# 🏛 MVC Layered Architecture

```
Presentation Layer
        │
        ▼
Controller Layer
        │
        ▼
Service Layer
        │
        ▼
Repository Layer
        │
        ▼
In-Memory Storage
```

---

# 📁 Project Structure

```
student-portal/
│
├── backend/
│   ├── pom.xml
│   └── src/
│       ├── main/
│       │
│       ├── java/com/cognifyz/studentportal/
│       │   │
│       │   ├── StudentPortalApplication.java
│       │   │
│       │   ├── controller/
│       │   │   ├── StudentApiController.java
│       │   │   └── WebController.java
│       │   │
│       │   ├── service/
│       │   │   └── StudentService.java
│       │   │
│       │   ├── repository/
│       │   │   └── StudentRepository.java
│       │   │
│       │   ├── model/
│       │   │   └── Student.java
│       │   │
│       │   ├── dto/
│       │   │   ├── StudentResponseDTO.java
│       │   │   └── ApiResponse.java
│       │   │
│       │   └── exception/
│       │       ├── StudentNotFoundException.java
│       │       └── GlobalExceptionHandler.java
│       │
│       └── resources/
│           ├── templates/
│           │   ├── index.html
│           │   ├── result.html
│           │   └── dashboard.html
│           │
│           ├── static/
│           │   ├── css/
│           │   └── js/
│           │
│           └── application.properties
│
└── README.md
```

---

# 🔄 Node.js → Spring Boot Migration

| Node.js | Spring Boot |
|----------|-------------|
| server.js | StudentPortalApplication.java |
| express() | @SpringBootApplication |
| Express Router | Spring MVC Controllers |
| controllers | Service Layer |
| Plain JS Array | ConcurrentHashMap Repository |
| express-validator | Jakarta Bean Validation |
| EJS Templates | Thymeleaf Templates |
| res.json() | ResponseEntity |
| app.locals | Spring Beans |
| nextId++ | AtomicLong |

---

# 🛠 Technologies Used

| Layer | Technology |
|--------|------------|
| Language | Java 17 |
| Framework | Spring Boot 3.2.5 |
| Architecture | MVC + Layered Architecture |
| Backend | Spring MVC |
| Frontend | HTML5, CSS3, Bootstrap 5 |
| Template Engine | Thymeleaf |
| Validation | Jakarta Bean Validation |
| API | REST API |
| JavaScript | Vanilla JavaScript |
| Build Tool | Maven |
| Storage | ConcurrentHashMap |
| IDE | IntelliJ IDEA |

---

# 🌱 Spring Boot Concepts Used

- Spring Boot
- Spring MVC
- Dependency Injection
- REST Controllers
- Bean Validation
- DTO Pattern
- Repository Pattern
- Service Layer
- MVC Architecture
- Global Exception Handling
- ResponseEntity
- ConcurrentHashMap
- AtomicLong
- Thymeleaf Integration

---

# 🚀 Getting Started

## Prerequisites

- Java 17+
- Maven 3.8+

Check installation

```bash
java -version
mvn -version
```

---

## Clone Project

```bash
git clone <repository-url>
```

---

## Navigate to Backend

```bash
cd student-portal/backend
```

---

## Build Project

```bash
mvn clean install
```

---

## Run Application

```bash
mvn spring-boot:run
```

---

## Open in Browser

```
http://localhost:8080
```

---

# 🌐 REST API Reference

**Base URL**

```
http://localhost:8080/api
```

| Method | Endpoint | Description |
|---------|----------|-------------|
| GET | /students | Get All Students |
| GET | /students/{id} | Get Student by ID |
| POST | /students | Register Student |
| PUT | /students/{id} | Update Student |
| DELETE | /students/{id} | Delete Student |

---

# 📥 Sample POST Request

```json
{
  "name": "Arjun Sharma",
  "email": "arjun@example.com",
  "phone": "9876543210",
  "branch": "CSE",
  "year": 2,
  "activity": "Web Development",
  "password": "Secure@123"
}
```

---

# ✅ Successful Response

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

---

# ❌ Validation Error Response

```json
{
  "success": false,
  "message": "Validation failed.",
  "errors": [
    "Name must be at least 2 characters.",
    "Please enter a valid email address."
  ]
}
```

---

# ✔ Validation Rules

| Field | Rule |
|--------|------|
| Name | Minimum 2 Characters |
| Email | Valid Email Address |
| Phone | 10 Digit Number |
| Password | Minimum 8 Characters |
| Year | 1 to 4 |
| Branch | Required |
| Activity | Required |

---

# 🧪 API Testing

REST APIs were tested using:

- Postman
- Browser Fetch API

---

# 📸 Screenshots

> Add your screenshots inside a **screenshots/** folder.

```
screenshots/
│
├── registration-form.png
├── validation-errors.png
├── success-page.png
├── dashboard.png
├── edit-modal.png
├── api-post.png
└── api-delete.png
```

Example:

```md
## Registration Form

![Registration](screenshots/registration-form.png)

## Dashboard

![Dashboard](screenshots/dashboard.png)
```

---

# 🔮 Future Improvements

- MySQL Integration
- Spring Data JPA
- Hibernate
- Spring Security
- Login & Registration
- JWT Authentication
- Docker Support
- AWS Deployment
- Pagination
- File Upload
- Unit Testing
- Email Verification

---

# 👨‍💻 Author

**Md Faisal Khan**

Intern ID: **CTI/A1/C358305**

Organisation: **Cognifyz IT Solutions Pvt. Ltd.**

Domain: **Full Stack Development**

GitHub: **https://github.com/yourusername**

LinkedIn: **https://linkedin.com/in/yourprofile**

---

# 📄 License

This project was developed as part of the **Cognifyz Technologies Full Stack Development Internship Program** for educational and learning purposes.

---

## ❤️ Thank You

Thank you for visiting this project.

If you found it helpful, don't forget to ⭐ the repository.
