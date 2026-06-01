# 🎓 Student CRUD REST API

A simple RESTful CRUD application built using **Spring Boot**, **Spring Data JPA**, and **MySQL** for managing student records.

## 🚀 Features

- Create a new student
- Retrieve all students
- Retrieve a student by ID
- Update student details
- Delete a student
- RESTful API design

---

## 🛠️ Tech Stack

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- MySQL
- Lombok
- Maven

---

## 📁 Project Structure

```text
src/main/java
│
├── controller
│   └── StudentController.java
│
├── model
│   └── Student.java
│
├── repository
│   └── StudentRepository.java
│
├── services
│   └── StudentService.java
│
└── StudentRestApplication.java
```

---

## ⚙️ API Endpoints

### Get All Students

```http
GET /student
```

### Get Student By ID

```http
GET /student/{id}
```

### Create Student

```http
POST /student
```

Request Body:

```json
{
  "name": "John Doe",
  "course": "Computer Science",
  "email": "john@example.com"
}
```

### Update Student

```http
PUT /student/{id}
```

Request Body:

```json
{
  "name": "John Updated",
  "course": "Information Technology",
  "email": "johnupdated@example.com"
}
```

### Delete Student

```http
DELETE /student/{id}
```

---

## 🗄️ Database Configuration

Configure MySQL in `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/studentdb
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

## ▶️ Run the Application

### Clone the Repository

```bash
git clone https://github.com/nitinsahu147/student-crud.git
```

### Navigate to Project Directory

```bash
cd student-crud-api
```

### Run Using Maven

```bash
mvn spring-boot:run
```

Or run the main class:

```text
StudentRestApplication.java
```

The application will start on:

```text
http://localhost:8080
```

---

## 🧪 Testing

Use Postman or any API testing tool.

| Method | Endpoint | Description |
|----------|-----------|-------------|
| GET | `/student` | Get all students |
| GET | `/student/{id}` | Get student by ID |
| POST | `/student` | Create student |
| PUT | `/student/{id}` | Update student |
| DELETE | `/student/{id}` | Delete student |

---

## 📌 Sample Response

```json
{
  "id": 1,
  "name": "John Doe",
  "course": "Computer Science",
  "email": "john@example.com"
}
```

---

## 👨‍💻 Author

**Nitin Sahu**

Built for learning Spring Boot REST APIs and CRUD operations.

## 📄 License

This project is licensed under the MIT License.