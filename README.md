# 🔎 CampusFind — Campus Lost & Found Portal

\<div align="center">

\<img src="[https://capsule-render.vercel.app/api?type=waving&color=0:0F2027,50:203A43,100:2C5364&height=220&section=header&text=CampusFind&fontSize=65&fontColor=ffffff&animation=fadeIn&fontAlignY=38&desc=Lost%20%26%20Found%20Management%20System&descAlignY=58&descSize=20](https://capsule-render.vercel.app/api?type=waving\&color=0:0F2027,50:203A43,100:2C5364\&height=220\&section=header\&text=CampusFind\&fontSize=65\&fontColor=ffffff\&animation=fadeIn\&fontAlignY=38\&desc=Lost%20%26%20Found%20Management%20System\&descAlignY=58\&descSize=20)" width="100%" alt="CampusFind animated banner"/>

### Find What's Lost. Return What's Found.

*A centralized web application designed to simplify lost and found item management within a college campus.*

\<p>   \<img src="[https://img.shields.io/badge/Java-Backend-orange?style=for-the-badge&logo=openjdk](https://img.shields.io/badge/Java-Backend-orange?style=for-the-badge\&logo=openjdk)" alt="Java"/>   \<img src="[https://img.shields.io/badge/JSP-Dynamic%20Web-blue?style=for-the-badge](https://img.shields.io/badge/JSP-Dynamic%20Web-blue?style=for-the-badge)" alt="JSP"/>   \<img src="[https://img.shields.io/badge/Servlets-Controller-green?style=for-the-badge](https://img.shields.io/badge/Servlets-Controller-green?style=for-the-badge)" alt="Servlets"/>   \<img src="[https://img.shields.io/badge/MySQL-Database-4479A1?style=for-the-badge&logo=mysql&logoColor=white](https://img.shields.io/badge/MySQL-Database-4479A1?style=for-the-badge\&logo=mysql\&logoColor=white)" alt="MySQL"/>   \<img src="[https://img.shields.io/badge/JDBC-Connectivity-orange?style=for-the-badge](https://img.shields.io/badge/JDBC-Connectivity-orange?style=for-the-badge)" alt="JDBC"/> \</p>

\<p>   \<a href="[https://github.com/Rajat-29104/CampusFind](https://github.com/Rajat-29104/CampusFind)">Repository\</a> •   \<a href="#features">Features\</a> •   \<a href="#architecture">Architecture\</a> •   \<a href="#installation--setup">Installation\</a> \</p>

\</div>

---

## 📌 About The Project

CampusFind is a Java-based web application developed to provide a centralized platform for reporting, searching, and managing lost and found belongings within a college campus.

In a college environment, students frequently lose personal belongings such as ID cards, books, wallets, keys, and other valuable items. Finding these belongings can become difficult without an organized reporting system.

CampusFind aims to make this process easier by providing a common digital platform where lost and found item information can be managed efficiently.

The project uses Java Servlets for request handling, JSP for dynamic web pages, JDBC for database connectivity, and MySQL for data storage.

## 🎯 Project Objectives

- Provide a centralized lost and found management platform.
- Simplify the process of reporting lost and found belongings.
- Maintain organized item and user information.
- Reduce the difficulty of recovering misplaced belongings.
- Demonstrate practical implementation of Java web development and database connectivity.

---

## ✨ Features

- **Lost & Found Management:** Centralized management of lost and found item information.
- **User Management:** User-related information handling.
- **Item Management:** Structured representation of users and items.
- **Database Integration:** MySQL database connectivity through JDBC.
- **Servlet-Based Backend:** Handles web application requests using Java Servlets.
- **Dynamic Web Interface:** JSP-based web application interface.

---

## 🛠️ Technology Stack

| Technology    | Application                                  |
| ------------- | -------------------------------------------- |
| Java          | Backend programming                          |
| Java Servlets | Request and response handling                |
| JSP           | Dynamic web pages                            |
| JDBC          | Database connectivity                        |
| MySQL         | Relational database                          |
| HTML5         | Web page structure                           |
| CSS3          | Styling and layout                           |
| JavaScript    | Client-side functionality, where implemented |
| Apache Tomcat | Web server                                   |
| Eclipse IDE   | Development environment                      |
| Git & GitHub  | Version control                              |

---

## 🏗️ Project Architecture

CampusFind follows a layered Java web application structure using the Servlet, DAO, Model, and Database Connectivity components.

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

    style A fill:#203A43,color:#fff
    style G fill:#4479A1,color:#fff
```

### Architecture Components

| Component  | Responsibility                                         |
| ---------- | ------------------------------------------------------ |
| Controller | Handles application requests through Servlets.         |
| DAO        | Manages database access and SQL operations.            |
| Model      | Represents application entities such as User and Item. |
| Util       | Provides database connection functionality.            |
| Webapp     | Contains the web interface and application resources.  |
| MySQL      | Stores application data.                               |

---

## 📂 Project Structure

```text
CampusFind/
│
├── src/
│   │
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
│   ├── WEB-INF/
│   ├── CSS / Stylesheets
│   ├── JavaScript
│   ├── Images
│   └── JSP / HTML Pages
│
├── campus_lost_found.sql
│
├── .classpath
├── .project
├── .gitignore
└── README.md
```

*The webapp subfolder names above are illustrative. The actual files and directories should match the repository.*

### Folder Description

- `src/controller/` – Java Servlet controller.
- `src/dao/` – Database access logic.
- `src/model/` – Java model classes.
- `src/util/` – Database connection utility.
- `webapp/` – Frontend pages and web resources.
- `campus_lost_found.sql` – Database initialization script.
- `.gitignore` – Excludes generated and private files.

---

## 🗄️ Database

CampusFind uses MySQL as its relational database and JDBC to communicate with the database.

**Database script:** `campus_lost_found.sql`

The SQL file is included in the repository to help developers initialize the database locally.

### Database Setup

1. Install MySQL Server.
2. Open MySQL Workbench.
3. Open the `campus_lost_found.sql` file.
4. Execute the SQL script.
5. Verify that the database and required tables have been created.
6. Configure the database connection in `DBConnection.java`.

### Database Connection

The application uses JDBC to establish a connection with MySQL.

Example connection format:

```java
String url = "jdbc:mysql://localhost:3306/campus_lost_found";
String username = "root";
String password = "YOUR_LOCAL_PASSWORD";

Connection connection = DriverManager.getConnection(
    url, username, password
);
```

**Security Note:** Replace the example credentials with your local configuration. Never commit real database passwords, private credentials, or personal user data to GitHub.

---

## 🚀 Installation & Setup

Follow these steps to run CampusFind locally.

### Prerequisites

Make sure you have installed:

- Java JDK
- Eclipse IDE for Enterprise Java and Web Developers
- Apache Tomcat Server
- MySQL Server
- MySQL Workbench
- Git

### Step 1 — Clone the Repository

```bash
git clone https://github.com/Rajat-29104/CampusFind.git
```

### Step 2 — Import into Eclipse

1. Open Eclipse IDE.
2. Select `File → Import`.
3. Select `General → Existing Projects into Workspace`.
4. Browse to the cloned `CampusFind` directory.
5. Select the project and click Finish.

### Step 3 — Configure MySQL

1. Start your MySQL server.
2. Import `campus_lost_found.sql`.
3. Verify the database name.
4. Configure your local database credentials in `DBConnection.java`.

### Step 4 — Configure Apache Tomcat

1. Open Eclipse Server configuration.
2. Add your installed Apache Tomcat server.
3. Configure the project to use the appropriate Tomcat runtime.
4. Check that the required MySQL JDBC driver is available.

### Step 5 — Run the Application

1. Right-click the project in Eclipse.
2. Select `Run As → Run on Server`.
3. Select your configured Tomcat server.
4. Start the application.
5. Open the local application URL displayed by Eclipse.

---

## 🖥️ Application Screenshots

Visual previews of the actual application will be added here after capturing the running website.

\<div align="center">

|        Home Page        |          Lost & Found          |
| :---------------------: | :----------------------------: |
|  `screenshots/home.png` |     `screenshots/items.png`    |
|   Login / Registration  |          Item Details          |
| `screenshots/login.png` | `screenshots/item-details.png` |

\</div>

> Add actual screenshots inside a `screenshots/` folder and replace these placeholders with their GitHub image paths.

---

## 🔄 Application Workflow

```mermaid
flowchart TD
    A([Start]) --> B[Open CampusFind]
    B --> C[Access Web Interface]
    C --> D{User Action}
    D --> E[Report Lost or Found Item]
    D --> F[Browse Item Information]
    E --> G[Servlet Processing]
    F --> G
    G --> H[DAO Database Operations]
    H --> I[(MySQL Database)]
    I --> J[Return Application Response]
    J --> K([Display Result])
```

---

## 🔐 Security & Configuration

- Keep database credentials private.
- Do not commit local configuration files containing passwords.
- Avoid uploading real personal information.
- Keep generated build files and compiled `.class` files out of version control.
- Use `.gitignore` to exclude unnecessary and sensitive files.

---

## 🚧 Future Enhancements

Potential improvements for future versions include:

- Advanced item search and filtering.
- Image-based item reporting.
- Email notifications for item-related updates.
- Improved user dashboard.
- Enhanced authentication and authorization.
- Responsive interface for mobile devices.
- Better item status tracking.

---

## 👨‍💻 Author

\<div align="center">

### Rajat Tailor

Java Developer | Engineering Student | Web Development Enthusiast

\<a href="[https://github.com/Rajat-29104](https://github.com/Rajat-29104)">   \<img src="[https://img.shields.io/badge/GitHub-Rajat--29104-181717?style=for-the-badge&logo=github](https://img.shields.io/badge/GitHub-Rajat--29104-181717?style=for-the-badge\&logo=github)" alt="GitHub Profile"/> \</a>

\<a href="[https://github.com/Rajat-29104/CampusFind](https://github.com/Rajat-29104/CampusFind)">   \<img src="[https://img.shields.io/badge/Project-CampusFind-2C5364?style=for-the-badge&logo=github](https://img.shields.io/badge/Project-CampusFind-2C5364?style=for-the-badge\&logo=github)" alt="CampusFind Repository"/> \</a>

\</div>

---

\<div align="center">

### ⭐ If you find this project useful, consider giving it a star!

**CampusFind — Making campus lost and found management easier.**

\<img src="[https://capsule-render.vercel.app/api?type=waving&color=0:0F2027,50:203A43,100:2C5364&height=110&section=footer](https://capsule-render.vercel.app/api?type=waving\&color=0:0F2027,50:203A43,100:2C5364\&height=110\&section=footer)" width="100%" alt="Footer banner"/>

\</div>
