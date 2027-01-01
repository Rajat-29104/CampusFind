# 🔎 CampusFind — Campus Lost & Found Portal

<div align="center">

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:0F2027,50:203A43,100:2C5364&height=220&section=header&text=CampusFind&fontSize=65&fontColor=ffffff&animation=fadeIn&fontAlignY=38&desc=Lost%20%26%20Found%20Management%20System&descAlignY=60&descSize=18" width="100%" alt="CampusFind animated banner"/>

### Find What's Lost. Return What's Found.

*A centralized Java-based web application for managing lost and found belongings within a college campus.*

<p>
<img src="https://img.shields.io/badge/Java-Backend-orange?style=for-the-badge&logo=openjdk" alt="Java"/>
<img src="https://img.shields.io/badge/JSP-Dynamic%20Web-blue?style=for-the-badge" alt="JSP"/>
<img src="https://img.shields.io/badge/Servlets-Controller-green?style=for-the-badge" alt="Servlets"/>
<img src="https://img.shields.io/badge/MySQL-Database-4479A1?style=for-the-badge&logo=mysql&logoColor=white" alt="MySQL"/>
<img src="https://img.shields.io/badge/JDBC-Connectivity-orange?style=for-the-badge" alt="JDBC"/>
</p>

[Repository](https://github.com/Rajat-29104/CampusFind) · [Features](#-features) · [Architecture](#-system-architecture) · [Setup](#-installation--setup)

</div>

---

## 📌 About the Project

CampusFind is a Java-based web application designed to simplify the process of reporting, searching, and managing lost and found belongings within a college campus.

Students often misplace personal belongings such as ID cards, books, wallets, keys, and other valuable items. Without a centralized system, recovering these belongings can become difficult.

CampusFind aims to provide an organized digital platform for managing lost and found information using Java web technologies and a MySQL database.

## 🎯 Project Objectives

- Create a centralized lost and found platform.
- Simplify reporting and searching for misplaced belongings.
- Organize item and user information.
- Improve communication around lost and found items.
- Apply practical Java web development and database concepts.

---

## ✨ Features

- **Lost & Found Management** — Centralized handling of lost and found item information.
- **User Management** — User-related information handling.
- **Item Management** — Structured representation of item information.
- **Database Integration** — MySQL connectivity using JDBC.
- **Servlet-Based Backend** — Java Servlets for request processing.
- **Dynamic Web Interface** — JSP-based web application pages.

---

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Java Servlets | Request and response handling |
| JSP | Dynamic web pages |
| JDBC | Database connectivity |
| MySQL | Relational database |
| HTML5 | Web page structure |
| CSS3 | Styling and layout |
| JavaScript | Client-side functionality, where implemented |
| Apache Tomcat | Web application server |
| Eclipse IDE | Development environment |
| Git & GitHub | Version control |

---

## 🏗️ System Architecture

CampusFind follows a layered Java web application structure.

```mermaid
flowchart TD
    A["👤 User"] --> B["🌐 Web Interface"]
    B --> C["JSP Pages"]
    C --> D["PortalServlet"]
    D --> E["PortalDAO"]
    E --> F["DBConnection"]
    F --> G[("MySQL Database")]

    G --> F
    F --> E
    E --> D
    D --> C
    C --> B
```

### Architecture Components

| Layer | Responsibility |
|---|---|
| Controller | Processes requests using Java Servlets |
| DAO | Handles database operations |
| Model | Represents entities such as User and Item |
| Util | Provides database connection functionality |
| Webapp | Contains web pages and application resources |
| Database | Stores application information |

---

## 📂 Project Structure

```text
CampusFind/
│
├── src/
│   ├── controller/
│   │   └── PortalServlet.java
│   │
│   ├── dao/
│   │   └── PortalDAO.java
│   │
│   ├── model/
│   │   ├── User.java
│   │   └── Item.java
│   │
│   └── util/
│       └── DBConnection.java
│
├── webapp/
│   └── Application pages and resources
│
├── campus_lost_found.sql
├── .classpath
├── .project
├── .gitignore
└── README.md
```

*The webapp directory is summarized here; its exact contents should match the files in the repository.*

---

## 🗄️ Database Configuration

CampusFind uses My
