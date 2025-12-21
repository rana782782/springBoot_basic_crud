# eCom_basic

This is a very simple Spring Boot backend project created to understand how REST APIs work in Spring Boot. The application currently manages **categories** and uses an **in-memory list** instead of a database. The focus of this project is learning request handling, service logic, and clean code structure.

---

## About the Project

This project was built while learning Spring Boot fundamentals. It demonstrates:

* How to create REST controllers
* How service classes handle business logic
* How data flows from controller to service and back

At this stage, the project does **not** use a database or JPA. All data is stored temporarily in memory.

---

## Tech Stack

* Java
* Spring Boot
* Maven

---

## Current Functionality

* Manage product categories
* Add a new category
* Fetch all categories
* Update an existing category

All operations are handled using a simple `List` stored in memory.

---

## Project Structure

```
com.example.eCom_basic
│
├── controller
│   └── CategoryController.java
│
├── service
│   ├── CategoryService.java
│   └── CategorySeviceImpl.java
│
├── model
│   └── Category.java
│
└── EComBasicApplication.java
```

---

## API Endpoints

Base URL: `http://localhost:8080`

| Method | Endpoint         | Description           |
| ------ | ---------------- | --------------------- |
| GET    | /categories      | Get all categories    |
| POST   | /categories      | Add a new category    |
| PUT    | /categories/{id} | Update category by ID |

(Exact mappings can be checked inside `CategoryController`.)

---

## How to Run

1. Clone the repository

```bash
git clone <repository-url>
cd eCom_basic
```

2. Run the application

```bash
mvn spring-boot:run
```

3. Access APIs at

```
http://localhost:8080
```

---

## Notes

* Data is not persisted (resets on application restart)
* No database or JPA is used yet
* This project is meant strictly for learning and practice

---

## Future Improvements

* Add JPA and database integration
* Add validation and proper exception handling
* Introduce DTOs
* Add unit tests

---

## Author

Created as a beginner Spring Boot learning project.
