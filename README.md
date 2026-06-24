# QueueLess 🍽️

QueueLess is a smart cafeteria queue management system developed using Java Full Stack technologies.
The application helps students place food orders digitally and reduces waiting time during college lunch breaks by managing queues efficiently.

---

# 🚀 Features

## 👨‍🎓 Student Features

* Student Login
* View Menu Items
* Place Orders
* Get Token Number
* View Estimated Waiting Time
* Track Queue Status

## 👨‍💼 Admin Features

* Admin Login
* View All Orders
* Update Order Status
* Manage Queue Workflow
* Live Queue Monitoring

---

# 🛠️ Tech Stack

## Frontend

* React
* React Router
* Axios
* CSS

## Backend

* Java
* Spring Boot
* Spring Security
* REST APIs
* JWT Authentication

## Database

* MySQL

## Tools & Platforms

* VS Code
* IntelliJ IDEA
* MySQL Workbench
* Postman
* Git & GitHub

---

# 📂 Project Structure

```text id="m4x8tp"
QueueLess/
│
├── queueless-frontend/   # React Frontend
│
└── queueless/            # Spring Boot Backend
```

---

# 🔐 Authentication & Authorization

* JWT-based authentication
* Role-based access control
* Protected Admin Dashboard
* Protected Student Dashboard

---

# 🔑 Demo Credentials

## Admin Login

Email: [loukika@gmail.com](mailto:loukika@gmail.com)
Password: 12345

## Student Login

Email: [student@gmail.com](mailto:student@gmail.com)
Password: 12345

---

# ⚙️ How to Run the Project

## 1️⃣ Clone Repository

```bash id="q7k2wc"
git clone https://github.com/loukikainkollu/QueueLess.git
```

---

# ▶️ Backend Setup

## Open Backend Folder

```bash id="v1q9zb"
cd queueless
```

## Configure MySQL Database

Create a database named:

```text id="u5m3qa"
queueless_db
```

Update:

```text id="r8k1wc"
src/main/resources/application.properties
```

Example:

```properties id="f2q7zb"
spring.datasource.url=jdbc:mysql://localhost:3306/queueless_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

## Run Backend

Using Maven:

```bash id="x9m4tp"
mvn spring-boot:run
```

Backend runs on:

```text id="k6v2wc"
http://localhost:9090
```

---

# ▶️ Frontend Setup

## Open Frontend Folder

```bash id="n3q8zb"
cd queueless-frontend
```

## Install Dependencies

```bash id="p5m1qa"
npm install
```

## Run Frontend

```bash id="r7v4wc"
npm run dev
```

Frontend runs on:

```text id="u1k9tp"
http://localhost:5173
```

---

# 📌 API Endpoints

## Authentication APIs

| Method | Endpoint        | Description |
| ------ | --------------- | ----------- |
| POST   | /api/auth/login | User Login  |

## Menu APIs

| Method | Endpoint  | Description        |
| ------ | --------- | ------------------ |
| GET    | /api/menu | Get All Menu Items |

## Order APIs

| Method | Endpoint                | Description         |
| ------ | ----------------------- | ------------------- |
| POST   | /api/orders             | Place Order         |
| GET    | /api/orders             | Get All Orders      |
| PUT    | /api/orders/{id}/status | Update Order Status |

---

# 🌟 Future Enhancements

* Real-time updates using WebSockets
* QR-based token system
* Push notifications
* Payment integration
* Analytics dashboard
* Mobile responsive UI
* Docker deployment

---

# 🎯 Project Objective

The main objective of QueueLess is to reduce cafeteria waiting time during college lunch breaks by providing a digital queue management system that improves efficiency for both students and cafeteria staff.

---

# 👨‍💻 Author

Loukika Inkollu

GitHub:
https://github.com/loukikainkollu

---
