# 🔎 CampusFind — Campus Lost & Found Portal

\<div align="center">

\<img src="[https://capsule-render.vercel.app/api?type=waving&color=0:0F2027,50:203A43,100:2C5364&height=220&section=header&text=CampusFind&fontSize=65&fontColor=ffffff&animation=fadeIn&fontAlignY=38&desc=Lost%20%26%20Found%20Management%20System&descAlignY=60&descSize=18](https://capsule-render.vercel.app/api?type=waving\&color=0:0F2027,50:203A43,100:2C5364\&height=220\&section=header\&text=CampusFind\&fontSize=65\&fontColor=ffffff\&animation=fadeIn\&fontAlignY=38\&desc=Lost%20%26%20Found%20Management%20System\&descAlignY=60\&descSize=18)" width="100%" alt="CampusFind animated banner"/>

### Find What's Lost. Return What's Found.

*A centralized Java-based web application for managing lost and found belongings within a college campus.*

\<p> \<img src="[https://img.shields.io/badge/Java-Backend-orange?style=for-the-badge&logo=openjdk](https://img.shields.io/badge/Java-Backend-orange?style=for-the-badge\&logo=openjdk)" alt="Java"/> \<img src="[https://img.shields.io/badge/JSP-Dynamic%20Web-blue?style=for-the-badge](https://img.shields.io/badge/JSP-Dynamic%20Web-blue?style=for-the-badge)" alt="JSP"/> \<img src="[https://img.shields.io/badge/Servlets-Controller-green?style=for-the-badge](https://img.shields.io/badge/Servlets-Controller-green?style=for-the-badge)" alt="Servlets"/> \<img src="[https://img.shields.io/badge/MySQL-Database-4479A1?style=for-the-badge&logo=mysql&logoColor=white](https://img.shields.io/badge/MySQL-Database-4479A1?style=for-the-badge\&logo=mysql\&logoColor=white)" alt="MySQL"/> \<img src="[https://img.shields.io/badge/JDBC-Connectivity-orange?style=for-the-badge](https://img.shields.io/badge/JDBC-Connectivity-orange?style=for-the-badge)" alt="JDBC"/> \</p>

[Repository](https://github.com/Rajat-29104/CampusFind) · [Features](#-features) · [Architecture](#-system-architecture) · [Setup](#-installation--setup)

\</div>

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

| Technology    | Purpose                                      |
| ------------- | -------------------------------------------- |
| Java          | Backend programming                          |
| Java Servlets | Request and response handling                |
| JSP           | Dynamic web pages                            |
| JDBC          | Database connectivity                        |
| MySQL         | Relational database                          |
| HTML5         | Web page structure                           |
| CSS3          | Styling and layout                           |
| JavaScript    | Client-side functionality, where implemented |
| Apache Tomcat | Web application server                       |
| Eclipse IDE   | Development environment                      |
| Git & GitHub  | Version control                              |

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

| Layer      | Responsibility                               |
| ---------- | -------------------------------------------- |
| Controller | Processes requests using Java Servlets       |
| DAO        | Handles database operations                  |
| Model      | Represents entities such as User and Item    |
| Util       | Provides database connection functionality   |
| Webapp     | Contains web pages and application resources |
| Database   | Stores application information               |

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

CampusFind uses MySQL as its relational database and JDBC for database connectivity.

**Database script:** `campus_lost_found.sql`

### Setup

1. Install and start MySQL Server.
2. Open MySQL Workbench.
3. Import or execute `campus_lost_found.sql`.
4. Verify that the database and tables are created.
5. Configure the local database connection.

Example JDBC connection format:

```java
String url = "jdbc:mysql://localhost:3306/campus_lost_found";
String username = "root";
String password = "YOUR_LOCAL_PASSWORD";

Connection connection = DriverManager.getConnection(
    url, username, password
);
```

> 🔐 Security: Use your own local database credentials. Never publish actual passwords or private configuration files on GitHub.

---

## 🚀 Installation & Setup

### Prerequisites

- Java JDK
- Eclipse IDE for Enterprise Java and Web Developers
- Apache Tomcat
- MySQL Server
- MySQL Workbench
- MySQL JDBC Driver
- Git

### 1. Clone the repository

```bash
git clone https://github.com/Rajat-29104/CampusFind.git
cd CampusFind
```

### 2. Import into Eclipse

1. Open Eclipse.
2. Select `File → Import`.
3. Choose `General → Existing Projects into Workspace`.
4. Browse to the cloned project directory.
5. Select CampusFind and finish importing.

### 3. Configure the database

1. Start MySQL Server.
2. Execute `campus_lost_found.sql`.
3. Configure the database credentials locally.
4. Verify JDBC driver availability.

### 4. Configure Apache Tomcat

1. Add your installed Tomcat server in Eclipse.
2. Configure the project runtime.
3. Ensure the project is associated with the correct server.

### 5. Run the application

1. Right-click the project.
2. Select `Run As → Run on Server`.
3. Select your Tomcat server.
4. Start the application and open its local URL.

---

## 🖥️ Application Preview

Add actual screenshots of the running CampusFind application here.

Create a `screenshots` folder in the repository and place your images inside it.

| Home Page              | Lost & Found            |
| ---------------------- | ----------------------- |
| `screenshots/home.png` | `screenshots/items.png` |

| Login Page              | Item Details                   |
| ----------------------- | ------------------------------ |
| `screenshots/login.png` | `screenshots/item-details.png` |

*Replace these placeholders with real application screenshots.*

---

## 🔄 Application Workflow

```mermaid
flowchart TD
    A([Start]) --> B[Open CampusFind]
    B --> C[Access Web Interface]
    C --> D{User Action}
    D --> E[Submit Item Information]
    D --> F[Browse Item Information]
    E --> G[Servlet Processing]
    F --> G
    G --> H[DAO Operations]
    H --> I[(MySQL Database)]
    I --> J[Return Response]
    J --> K[Display Result]
```

---

## 🔐 Security Considerations

- Keep database credentials private.
- Do not upload personal user information.
- Exclude generated build files from version control.
- Keep local configuration files out of the public repository.
- Validate user input before database operations.

---

## 🚧 Future Enhancements

- Advanced item search and filtering.
- Image upload for lost and found reports.
- Email notifications.
- Improved user dashboard.
- Enhanced authentication and authorization.
- Responsive mobile-friendly interface.
- Item recovery and status tracking.

---

## 👨‍💻 Author

\<div align="center">

### Rajat Tailor

Engineering Student | Java Developer | Web Development Enthusiast

\<a href="[https://github.com/Rajat-29104](https://github.com/Rajat-29104)"> \<img src="[https://img.shields.io/badge/GitHub-Rajat--29104-181717?style=for-the-badge&logo=github](https://img.shields.io/badge/GitHub-Rajat--29104-181717?style=for-the-badge\&logo=github)" alt="GitHub Profile"/> \</a>

\<a href="[https://github.com/Rajat-29104/CampusFind](https://github.com/Rajat-29104/CampusFind)"> \<img src="[https://img.shields.io/badge/Explore-CampusFind-203A43?style=for-the-badge&logo=github](https://img.shields.io/badge/Explore-CampusFind-203A43?style=for-the-badge\&logo=github)" alt="CampusFind Repository"/> \</a>

\</div>

---

\<div align="center">

### ⭐ If you find this project useful, consider giving it a star!

**CampusFind — Making campus lost and found management easier.**

\<img src="[https://capsule-render.vercel.app/api?type=waving&color=0:0F2027,50:203A43,100:2C5364&height=120&section=footer](https://capsule-render.vercel.app/api?type=waving\&color=0:0F2027,50:203A43,100:2C5364\&height=120\&section=footer)" width="100%" alt="Animated footer"/>

\</div>
