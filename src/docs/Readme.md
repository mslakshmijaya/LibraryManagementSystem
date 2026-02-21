# 📚 Library Management System

A Spring Boot application for managing books in a library.  
It provides RESTful APIs to add, update, delete, and retrieve books.

---

## 🚀 Features
- Add new books with details (title, author, ISBN, etc.)
- Retrieve all books or a specific book by ID
- Update book information
- Delete books
- In-memory H2 database for quick testing

---

## 🛠️ Technologies
- **Java 25+**
- **Spring Boot 3.x**
- **Gradle**
- **H2 Database**
- **IntelliJ IDEA**

---

## 📦 Installation

Clone the repository and build the project:

```bash
git clone https://github.com/mslakshmijaya/LibraryManagementSystem
./gradlew clean build
java -jar build/libs/ java -jar build/libs/LibraryManagementSystem-0.0.1-SNAPSHOT.jar
```

## 📦 BaseURL

http://localhost:1000

---
## 📂 ProjectStructure

library-management/
├── src/main/java/com/example/library/
│   ├── controller/   # REST controllers
│   ├── entity/       # Book entity
│   ├── repository/   # JPA repository
│   └── service/      # Business logic
├── src/main/resources/
│   ├── application.properties
│        
└── build.gradle.kts

----

## 📊 API Endpoints

| Method    | Endpoint               | Description                     |
|-----------|------------------------|---------------------------------|
| POST/ GET | `/books`               | add or get allbooks details     |
| POST/ GET | `/patrons  `           | add or get allpatrons details   |
| POST      | `/lending/checkout`    | add checkout entry for the book |
| POST      | `/lending/return/{id}` | return the book                 |
| GET       | `/inventory/available` | Get all available books         |
| GET       | `/inventory/borrowed`  | Get all borrowed books          |