# 🚀 Pagination, Sorting & Filtering API (Spring Boot)

A Spring Boot backend project demonstrating Pagination, Sorting, and Dynamic Filtering using Spring Data JPA Specifications.

This project is part of my backend learning journey where I focus on implementing real-world scalable concepts, not just theory.

---

## 📌 Features

- Pagination using Spring Data JPA
- Sorting (ascending & descending)
- Dynamic Filtering using Specifications
- Clean layered architecture (Controller → Service → Repository)
- RESTful API design

---

## 🧠 Concepts Covered

| Concept     | Implementation |
|------------|----------------|
| Pagination | Pageable interface |
| Sorting    | Sort class |
| Filtering  | JPA Specification |
| Database   | Spring Data JPA |

---

## 🏗️ Project Structure
```
src/
 └── main/
     └── java/com/theCuriousCoder/interview_practice_service/
         ├── controller/        # API endpoints
         ├── services/          # Business logic
         ├── repository/        # Data access layer
         ├── model/             # Entity classes
         ├── specification/     # Dynamic filtering logic
         └── InterviewPracticeServiceApplication.java
```
---

## ⚙️ Tech Stack

- Java 17+
- Spring Boot
- Spring Data JPA
- Maven
- H2 / MySQL (based on config)

---

## 🚀 How to Run

### 🔧 Prerequisites
- Java 17+
- Maven installed

### ▶️ Steps

git clone https://github.com/your-username/repo-name.git
cd repo-name
mvn spring-boot:run

App will start at:
http://localhost:8080

---

## 📡 API Endpoints

### Get Employees with Pagination, Sorting & Filtering

GET /employees

### Query Params

| Param      | Description |
|-----------|------------|
| page      | Page number (default: 0) |
| size      | Page size |
| sortBy    | Field to sort |
| direction | asc / desc |
| filters   | Dynamic filters |

---

## 🧪 Example Request

GET /employees?page=0&size=5&sortBy=name&direction=asc

---

## 🔍 Filtering Example

GET /employees?name=John&department=IT

---

## 💡 Key Learning

- How pagination improves performance
- How sorting enhances usability
- How dynamic filtering works internally using Specifications
- How to design scalable backend APIs

---

## 📌 Future Improvements

- Add caching (Redis)
- Add authentication (JWT)
- Add rate limiting
- Deploy on cloud

---

## 👨‍💻 Author

Sanchit Pawar

---

## ⭐ If you found this useful

Give this repo a star and feel free to fork it!
