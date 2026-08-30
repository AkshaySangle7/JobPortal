# 🚀 JobPortal

<div align="center">
  <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white" alt="Java" />
  <img src="https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white" alt="Spring Boot" />
  <img src="https://img.shields.io/badge/Hibernate-59666C?style=for-the-badge&logo=Hibernate&logoColor=white" alt="Hibernate" />
  <img src="https://img.shields.io/badge/MySQL-005C84?style=for-the-badge&logo=mysql&logoColor=white" alt="MySQL" />
  <img src="https://img.shields.io/badge/JWT-000000?style=for-the-badge&logo=JSON%20web%20tokens&logoColor=white" alt="JWT" />
</div>

<br/>

A robust and scalable backend API for a modern job platform. This system connects job seekers with employers by providing secure authentication, dynamic job posting management, and a streamlined application tracking system. 

## 🛠️ Tech Stack

*   **Core:** Java 17, Spring Boot 3.x
*   **Data Access:** Spring Data JPA, Hibernate
*   **Database:** MySQL
*   **Security:** Spring Security, JWT (JSON Web Tokens)
*   **Build Tool:** Maven
*   **API Documentation:** Swagger / OpenAPI 3.0

## 🏗️ Architecture Overview

The application follows a standard **N-Tier Layered Architecture** to ensure clean separation of concerns and easy maintainability:

1.  **Controller Layer (`@RestController`):** Handles incoming HTTP requests, validates input payloads, and routes them to the appropriate service.
2.  **Service Layer (`@Service`):** Encapsulates the core business logic. Acts as a bridge between controllers and repositories.
3.  **Repository Layer (`@Repository`):** Manages data persistence and database interactions using Spring Data JPA.
4.  **Security Layer:** Intercepts requests using a custom JWT filter to authenticate and authorize users based on roles (e.g., `ROLE_JOB_SEEKER`, `ROLE_EMPLOYER`).
5.  **DTOs & Mappers:** Data Transfer Objects (DTOs) are used to prevent over-posting and securely transfer data between the client and server.

## 🌐 API Endpoints

Here is a high-level overview of the exposed REST endpoints:

### Authentication
| Method | Endpoint | Description | Access |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/auth/register` | Register a new user | Public |
| `POST` | `/api/auth/login` | Authenticate user & return JWT | Public |

### Jobs
| Method | Endpoint | Description | Access |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/jobs` | Fetch all active job listings | Public |
| `GET` | `/api/jobs/{id}` | Get job details by ID | Public |
| `POST` | `/api/jobs` | Create a new job posting | Employer |
| `PUT` | `/api/jobs/{id}` | Update an existing job | Employer |
| `DELETE` | `/api/jobs/{id}` | Delete a job posting | Employer / Admin |

### Applications
| Method | Endpoint | Description | Access |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/applications/{jobId}` | Apply for a specific job | Job Seeker |
| `GET` | `/api/applications/user` | View applied jobs | Job Seeker |
| `GET` | `/api/applications/job/{jobId}` | View candidates for a job | Employer |

*(Note: Protected routes require the JWT token in the `Authorization` header formatted as `Bearer <token>`)*.

## ⚙️ How To Run

### Prerequisites
*   JDK 17 or higher installed.
*   Maven installed.
*   MySQL Server running locally.

### Installation Steps

1.  **Clone the repository:**
    ```bash
    git clone [https://github.com/AkshaySangle7/JobPortal.git](https://github.com/AkshaySangle7/JobPortal.git)
    cd JobPortal
    ```

2.  **Configure the Database:**
    Open `src/main/resources/application.properties` and update your database credentials:
    ```properties
    spring.datasource.url=jdbc:mysql://localhost:3306/jobportal_db
    spring.datasource.username=your_mysql_username
    spring.datasource.password=your_mysql_password
    
    # Hibernate settings
    spring.jpa.hibernate.ddl-auto=update
    ```
    *Make sure to create the `jobportal_db` schema in your local MySQL instance before running.*

3.  **Build the project:**
    ```bash
    mvn clean install
    ```

4.  **Run the application:**
    ```bash
    mvn spring-boot:run
    ```
    The application will start on `http://localhost:8080`.

## 🔮 Future Enhancements

*   **Resume Parsing Integration:** Extract skills and experience automatically from uploaded PDFs.
*   **Advanced Search & Filtering:** Implement Elasticsearch for fuzzy search on job titles and descriptions.
*   **Email Notifications:** Trigger automated emails for application status updates using Spring Mail.
*   **Caching with Redis:** Cache frequently accessed data (like the latest job listings) to reduce database load.
*   **Dockerization:** Containerize the application for seamless deployment across environments.

---
