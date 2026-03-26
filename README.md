# 📇 Smart Contact Manager

## 📌 Overview

**Smart Contact Manager** is a secure web application built using **Spring Boot** that allows users to manage their personal contacts efficiently.

It provides features like:

* User authentication & authorization
* Add, update, delete contacts
* Secure storage of user data

The application helps users **store and access contacts anytime, anywhere** ([GitHub][1])

---

## 🏗️ Architecture

```text
Client (Browser)
        ↓
Spring Boot MVC Application
        ↓
Service Layer
        ↓
Repository (JPA/Hibernate)
        ↓
MySQL Database
```

---

## 🔥 Features

* ✅ User Registration & Login (Spring Security)
* ✅ Add / Update / Delete Contacts
* ✅ View all contacts
* ✅ Search contacts
* ✅ Secure authentication system
* ✅ Responsive UI using Thymeleaf

---

## ⚙️ Technologies Used

* Java 21
* Spring Boot
* Spring MVC
* Spring Data JPA
* Spring Security
* Thymeleaf
* Hibernate
* MySQL
* Maven
* Lombok

---

## 📂 Project Structure

```text
src/main/java
 ├── controller       → Handles HTTP requests
 ├── service          → Business logic
 ├── repository       → JPA repositories
 ├── entity           → Database entities
 ├── config           → Security & app config
 └── helper/util      → Utility classes
```

---

## 🧠 Key Concepts Used

* MVC Architecture
* Spring Security (Authentication & Authorization)
* JPA & Hibernate ORM
* Form Handling with Thymeleaf
* Session Management

---

## 📡 API / URL Endpoints

```text
/               → Home Page
/signup         → Register User
/signin         → Login
/user/index     → Dashboard
/user/add-contact → Add Contact
/user/show-contacts → View Contacts
```

---

## 🧪 Sample Contact Data

```json
{
  "name": "Chandan Patel",
  "email": "chandan@gmail.com",
  "phone": "9876543210",
  "description": "Friend from college"
}
```

---

## 🛠️ Setup Instructions

### 1️⃣ Clone Repository

```bash
git clone https://github.com/chandansinghpatel007/SmartContactManager.git
cd SmartContactManager
```

---

### 2️⃣ Configure Database

Create MySQL DB:

```sql
CREATE DATABASE smart_contact_manager;
```

---

### 3️⃣ Update application.properties

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/smart_contact_manager
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

### 4️⃣ Run Application

```bash
mvn clean install
mvn spring-boot:run
```

---

### 5️⃣ Access Application

```text
http://localhost:8080
```

---

## 🔐 Security Features

* Login authentication
* Password encryption
* Role-based access control
* Session handling

---

## ⚠️ Common Issues & Fixes

### ❌ Database connection error

✔ Check MySQL running and credentials

---

### ❌ Login not working

✔ Verify Spring Security config

---

### ❌ Thymeleaf template not loading

✔ Check template path:

```text
src/main/resources/templates/
```

---

## 🚀 Future Enhancements

* Email verification
* Profile picture upload
* Pagination & search optimization
* REST API support
* Microservices migration

---

## 👨‍💻 Author

**Chandan Singh Patel**

---

## ⭐ Support

If you like this project, give it a ⭐ on GitHub!
