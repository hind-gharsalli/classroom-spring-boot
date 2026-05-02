# 📚 Classroom Management - Spring Boot REST API

![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-brightgreen.svg)
![Java](https://img.shields.io/badge/Java-17%2B-blue.svg)
![MySQL](https://img.shields.io/badge/MySQL-8.0%2B-lightgrey.svg)
![Swagger](https://img.shields.io/badge/Swagger-OpenAPI%203-85EA2D.svg)

A professional Spring Boot REST API for managing university classrooms, courses, and users. This project demonstrates core backend capabilities including MVC architecture, JPA/Hibernate persistence, and automated background tasks.

---

## 🚀 Features
- **User Management:** Create, assign, and track users (students, teachers) across classes.
- **Classroom Management:** Manage class levels and capacities.
- **Course Scheduling:** Add courses, track hours by specialty, and automatically archive inactive courses.
- **Automated Tasks:** Built-in Spring Scheduler (`@Scheduled`) to automatically maintain course statuses.
- **API Documentation:** Interactive Swagger UI for testing and exploring endpoints.

---

## 📐 Logical Architecture (MVC)

The application follows a standard multi-tiered architecture:

```text
┌─────────────────────────────────────────────────────────┐
│                     CLIENT (Swagger / Postman)          │
└──────────────────────────┬──────────────────────────────┘
                           │ HTTP (JSON)
┌──────────────────────────▼──────────────────────────────┐
│              PRESENTATION LAYER (REST)                  │
│              CoursController (@RestController)          │
│              Base URL : /api                            │
└──────────────────────────┬──────────────────────────────┘
                           │
┌──────────────────────────▼──────────────────────────────┐
│              BUSINESS LAYER (Service)                   │
│              IService (Interface)                       │
│              ServiceImpl (@Service @Transactional)      │
│              + @Scheduled (archiverCoursClassrooms)     │
└──────────────────────────┬──────────────────────────────┘
                           │
┌──────────────────────────▼──────────────────────────────┐
│              PERSISTENCE LAYER (JPA)                    │
│              UtilisateurRepository                      │
│              ClasseRepository                           │
│              CoursClassroomRepository                   │
└──────────────────────────┬──────────────────────────────┘
                           │
┌──────────────────────────▼──────────────────────────────┐
│              DATABASE (MySQL)                           │
│              gestion_cours_db                           │
└─────────────────────────────────────────────────────────┘
```

---

## ⚙️ Prerequisites & Setup

### 1. Prerequisites
- **Java 17+**
- **Maven 3.6+**
- **MySQL 8.0+**

### 2. Database Configuration
By default, the application connects to a MySQL instance on `localhost:3307`. 
Create the database in your MySQL server:
```sql
CREATE DATABASE IF NOT EXISTS gestion_cours_db;
```

> **Note on Security:** If you are deploying this application, ensure you update the `spring.datasource.username` and `spring.datasource.password` in your `src/main/resources/application.properties` file. Sensitive files like `application-dev.properties` or `application-secret.properties` should be kept out of version control.

### 3. Running the Application
To run the application locally, use the Maven Spring Boot plugin:
```bash
# Navigate to the project directory
cd gestion-cours

# Run the application
mvn spring-boot:run
```

### 4. Interactive API Documentation (Swagger)
Once the application is running, you can explore and test all available endpoints via the Swagger UI:
- **Swagger UI:** `http://localhost:<YOUR_PORT>/swagger-ui.html`
- **OpenAPI JSON:** `http://localhost:<YOUR_PORT>/api-docs`

*(Default port is usually `8080` unless modified in `application.properties`).*

---

## 🔗 Endpoint Reference

| Resource | Method | Endpoint | Description |
|----------|---------|----------|-------------|
| **Users** | `POST` | `/api/utilisateurs/ajouter` | Add a new user |
| **Users** | `PUT` | `/api/utilisateurs/{id}/affecter-classe/{codeClasse}` | Assign user to class |
| **Users** | `GET` | `/api/utilisateurs/count-par-niveau/{niveau}` | Get total users per level |
| **Classes** | `POST` | `/api/classes/ajouter` | Add a new class |
| **Courses** | `POST` | `/api/cours/ajouter/{codeClasse}` | Add a course to a class |
| **Courses** | `PUT` | `/api/cours/{idCours}/desaffecter` | Unassign a course |
| **Courses** | `PUT` | `/api/cours/archiver-tous` | Manually archive courses |
| **Courses** | `GET` | `/api/cours/heures/{specialite}/{niveau}` | Calculate hours by specialty |

*(See the Swagger UI for detailed request payloads and response structures).*

---

## 📦 Core Dependencies

| Dependency | Purpose |
|-----------|------|
| `spring-boot-starter-web` | REST API Exposition |
| `spring-boot-starter-data-jpa` | Persistence & ORM |
| `mysql-connector-j` | MySQL Database Driver |
| `lombok` | Boilerplate Code Reduction |
| `springdoc-openapi-starter-webmvc-ui` | Swagger API Documentation |
