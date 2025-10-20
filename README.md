# Kaiburr Assessment – Task 1  
### Spring Boot REST API with MongoDB

---

## 📘 **Task Description**
This project is developed as part of the **Kaiburr Internship Assessment – Task 1**.  
The goal is to create a **REST API** using **Spring Boot** and connect it to **MongoDB Atlas** for persistent storage.  
The API supports all **CRUD operations** and provides functionality to **search tasks by name or ID**.

---

## ⚙️ **Tech Stack**
| Component | Technology Used |
|------------|----------------|
| Backend Framework | Spring Boot 3.5.6 |
| Database | MongoDB Atlas |
| Language | Java 17+ |
| Build Tool | Maven |
| API Testing | Postman |
| Dependencies | Spring Web, Spring Data MongoDB, Lombok |

---

## 🚀 **Setup Instructions**

### 1️⃣ Clone the repository
```bash
git clone https://github.com/YaswanthKan/kaiburr-task1.git
cd kaiburr-task1/taskmanager
````

---

### 2️⃣ Configure MongoDB

Open the file `src/main/resources/application.yml` and update it with your MongoDB connection string:

```yaml
spring:
  data:
    mongodb:
      uri: mongodb+srv://<your-username>:<your-password>@cluster0.jm7dwih.mongodb.net/?retryWrites=true&w=majority&appName=Cluster0
server:
  port: 8080
```

*(Replace `<your-username>` and `<your-password>` with your actual MongoDB credentials.)*

---

### 3️⃣ Run the Spring Boot application

```bash
mvn spring-boot:run
```

Once started, the server will be available at:
👉 **[http://localhost:8080](http://localhost:8080)**

---

## 🔗 **API Endpoints**

| Method     | Endpoint                 | Description                       |
| ---------- | ------------------------ | --------------------------------- |
| **GET**    | `/tasks`                 | Retrieve all tasks                |
| **GET**    | `/tasks/{id}`            | Retrieve a specific task by ID    |
| **GET**    | `/tasks/search?name=xyz` | Search tasks by name              |
| **POST**   | `/tasks`                 | Create a new task                 |
| **PUT**    | `/tasks`                 | Update or create a task           |
| **DELETE** | `/tasks/{id}`            | Delete a task by ID               |
| **PUT**    | `/tasks/{id}/execute`    | Custom endpoint to execute a task |

---

## 📦 **Sample JSON Payloads**

### ➕ Create Task

```json
{
  "name": "Finish Kaiburr Task",
  "description": "Complete the backend API integration",
  "status": "In Progress"
}
```

---

### 🔍 Search Task

`GET http://localhost:8080/tasks/search?name=Kaiburr`

---

### ❌ Delete Task

`DELETE http://localhost:8080/tasks/68f5c276f2d9ad3d023f7d2c`

---

## 🧪 **Testing**

All APIs were tested successfully using **Postman**:

| API                       | Description          | Result           |
| ------------------------- | -------------------- | ---------------- |
| `GET /tasks`              | Retrieve all tasks   | ✅ 200 OK         |
| `POST /tasks`             | Create new task      | ✅ 200 OK         |
| `GET /tasks/{id}`         | Retrieve task by ID  | ✅ 200 OK         |
| `DELETE /tasks/{id}`      | Delete task          | ✅ 204 No Content |
| `GET /tasks/search?name=` | Search tasks by name | ✅ 200 OK         |

---

## 📚 **Project Structure**

```
taskmanager/
 ├── src/
 │   ├── main/
 │   │   ├── java/com/kaiburr/taskmanager/
 │   │   │   ├── controller/        → REST API Controllers
 │   │   │   ├── model/             → Task and related models
 │   │   │   ├── repository/        → MongoDB repository interfaces
 │   │   │   └── service/           → Service layer for business logic
 │   │   └── resources/
 │   │       └── application.yml    → MongoDB configuration
 │   └── test/
 │       └── TaskmanagerApplicationTests.java
 ├── pom.xml
 └── README.md
```

---

## 👨‍💻 **Developer**

**Name:** Yaswanth Kancharla
**GitHub:** [https://github.com/YaswanthKan](https://github.com/YaswanthKan)
**Project Link:** [Kaiburr Task 1 Repository](https://github.com/YaswanthKan/kaiburr-task1)
