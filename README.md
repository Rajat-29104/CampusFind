# CampusFind – Campus Lost & Found Portal

A web-based platform built to simplify the process of reporting, searching, and recovering lost belongings within a college campus.

CampusFind provides a centralized platform where students can report lost or found items and access item-related information through an organized web interface.

---

## Project Overview

Finding lost belongings in a college campus can be difficult when there is no centralized reporting system. CampusFind aims to solve this problem by providing a common platform for managing lost and found item information.

## Features

- **Lost & Found Management:** Report and manage lost and found items.
- **Item Information:** Maintain item details and descriptions.
- **User Management:** Handle user-related information.
- **Database Connectivity:** Store and retrieve application data using MySQL.
- **Web Interface:** Access the application through a browser.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java | Backend development |
| Java Servlets | Request handling |
| JSP | Dynamic web pages |
| JDBC | Database connectivity |
| MySQL | Database management |
| HTML & CSS | Frontend development |
| Apache Tomcat | Web application server |
| Eclipse IDE | Development environment |
| Git & GitHub | Version control |

## Project Structure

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
│   ├── WEB-INF/
│   ├── css/
│   ├── js/
│   ├── images/
│   └── JSP / HTML files
│
├── campus_lost_found.sql
├── .classpath
├── .project
├── .gitignore
└── README.md
```

*Note: The tree illustrates the known project packages and expected web-resource locations. Adjust the webapp entries to match the actual files in your repository.*

## Application Architecture

The application follows a basic Java Servlet-based architecture using DAO and Model components.

```mermaid
flowchart TD
    A[User / Browser] --> B[Web Interface - JSP]
    B --> C[PortalServlet]
    C --> D[PortalDAO]
    D --> E[DBConnection]
    E --> F[(MySQL Database)]
    F --> E
    E --> D
    D --> C
    C --> B
```

### Architecture Components

- **Controller:** Handles incoming HTTP requests through Java Servlets.
- **DAO:** Manages database operations and data access.
- **Model:** Represents application entities such as User and Item.
- **Util:** Provides database connectivity.
- **Webapp:** Contains the application's web interface and resources.

## Database Setup

1. Install and configure MySQL Server.
2. Open MySQL Workbench.
3. Create or select the database required by the application.
4. Import the provided `campus_lost_found.sql` file.
5. Configure the database connection details in `DBConnection.java` according to your local MySQL setup.

Make sure the database name, username, password, and connection URL match your local configuration.

**Important:** Never commit personal database credentials or real user data to a public repository.

## How to Run the Project

1. Clone the repository:

   ```bash
   git clone https://github.com/Rajat-29104/CampusFind.git
   ```

2. Open Eclipse IDE.

3. Select **File → Import → Existing Projects into Workspace**.

4. Select the cloned `CampusFind` directory.

5. Configure Apache Tomcat as the application server.

6. Configure the MySQL database connection.

7. Import the SQL database file.

8. Right-click the project and select **Run As → Run on Server**.

9. Open the application in your browser using the local Tomcat URL.

## Future Improvements

- Improved search and filtering functionality.
- Email notifications for item-related updates.
- Enhanced user dashboard.
- Improved security and authentication.
- Responsive user interface.

## Author

**Rajat Tailor**

GitHub: [@Rajat-29104](https://github.com/Rajat-29104)

---

*CampusFind – Making lost and found management easier, smarter, and more organized.*
