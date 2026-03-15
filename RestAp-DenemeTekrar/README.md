# 🚀 Employee Management System - REST API

![Java](https://img.shields.io/badge/Java-25-orange?style=for-the-badge&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.3-brightgreen?style=for-the-badge&logo=springboot)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Local-blue?style=for-the-badge&logo=postgresql)
![Lombok](https://img.shields.io/badge/Lombok-Enabled-red?style=for-the-badge&logo=lombok)

This project is a modern, robust, and scalable **Employee Management System** built with **Spring Boot**. It provides a full set of RESTful APIs to manage employee records with ease, ensuring data integrity through JPA and a PostgreSQL backend.

---

## ✨ Key Features

- **✅ Full CRUD Operations**: Create, Read, Update, and Delete employees.
- **🛡️ Data Validation**: Robust input validation using Jakarta Validation.
- **🏗️ DTO Pattern**: Clean separation between data transfer objects and internal entities.
- **🧠 Global Exception Handling**: Centralized error management for consistent API responses.
- **📊 Database Integration**: Automated schema updates and SQL logging with Hibernate.

---

## 🛠️ Tech Stack

*   **Backend:** Java 25, Spring Boot 4.0.3
*   **Database:** PostgreSQL
*   **ORM:** Spring Data JPA (Hibernate)
*   **Utilities:** Lombok, Maven
*   **Validation:** Spring Boot Starter Validation

---

## 🚀 Getting Started

### Prerequisites

*   **JDK 25** or higher
*   **Maven** 3.x
*   **PostgreSQL** instance running locally

### Configuration

Update your `src/main/resources/application.properties` with your PostgreSQL credentials:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/your_database
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### Installation

1. Clone the repository:
   ```bash
   git clone https://github.com/yourusername/RestAp-DenemeTekrar.git
   ```
2. Navigate to the project directory:
   ```bash
   cd RestAp-DenemeTekrar
   ```
3. Build and run the application:
   ```bash
   mvn spring-boot:run
   ```

---

## 🔗 API Endpoints

The base URL for all endpoints is: `http://localhost:8080/rest/api/employee`

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/save-employee` | Create a new employee |
| `GET` | `/get-employee` | Retrieve all employees |
| `GET` | `/get-employee/{id}` | Get employee details by ID |
| `PUT` | `/update-employee/{id}` | Update existing employee records |
| `DELETE` | `/delete-employee/{id}` | Remove an employee by ID |

---

## 🔮 Future Roadmap

This project is part of a continuous learning and development journey. 

> [!IMPORTANT]
> **🚀 Exciting Update Coming Soon!**
> A much more advanced and feature-rich version of this project will be shared in a very short time. Stay tuned for updates including security integrations, advanced filtering, and more!

---

## 👨‍💻 Author

**SK** – *Initial work*

---
⭐ Feel free to star this repository if you find it helpful!
