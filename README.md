# PulseBridge – Community Health & Care Portal

PulseBridge is a student full-stack web application developed using Java 17, Spring Boot, Spring Data JPA, MySQL, HTML, CSS and JavaScript. It aims to make basic healthcare services and community health resources more accessible through a centralized web platform.

The application supports patient registration, doctor management, appointment booking, community health camp registration and role-based dashboards. It is aligned with **UN Sustainable Development Goal 3 (SDG 3 – Good Health and Well-being)**.

## Technology Stack

- Java 17+
- Spring Boot 3.5.x
- Maven
- Spring Web
- Spring Data JPA
- Bean Validation
- MySQL 8+
- HTML
- CSS
- JavaScript

## 1. Project Setup

Clone the repository:

```bash
git clone YOUR_REPOSITORY_URL
```

Navigate to the project directory containing `pom.xml` and open it in VS Code.

Make sure Java 17+ and Maven are installed.

## 2. Create the Database

Open MySQL Workbench and execute:

```sql
CREATE DATABASE pulsebridge_db;
```

The application uses this database for storing user accounts, patient records, doctors, appointments and health camp information.

## 3. Configure MySQL

Open:

`src/main/resources/application.properties`

Configure your local MySQL credentials:

```properties
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

Make sure your MySQL Server is running before starting the application.

**Important:** Do not commit your actual database password, administrator credentials or registration invite code to GitHub. Keep sensitive configuration in local environment variables or an untracked local configuration file.

## 4. Run the Application

Open the PulseBridge project folder in VS Code (the folder containing `pom.xml`).

Open the terminal and execute:

```bash
mvn clean compile
```

After successful compilation, start the application:

```bash
mvn spring-boot:run
```

Once Spring Boot starts successfully, open the following URL in your browser:

`http://localhost:8080`

The application uses Spring Data JPA to automatically create or update database tables. Sample doctors and free community health camps are loaded during initial startup.

## 5. Main Features

### User Features

- User registration and login.
- Secure password storage using BCrypt hashing.
- User dashboard.
- Patient registration and management.
- Browse available doctor profiles.
- Book doctor appointments.
- Browse free community health camps.
- Register patients for community health camps.

### Administrator Features

- Administrator registration using a secure invite code.
- Administrator login.
- Separate administrator dashboard.
- Add, update and delete doctor profiles.
- Add, update and delete community health camps.
- View patients registered for individual health camps.
- Generate system summary reports.

### Security Features

- Password hashing using BCrypt.
- Server-side session-based authentication.
- Role-based access control for users and administrators.
- Protected API endpoints based on user roles.

## 6. Useful API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/patients` | List patients |
| POST | `/api/patients` | Register a patient |
| GET | `/api/doctors` | List doctors |
| POST | `/api/appointments` | Book an appointment |
| GET | `/api/appointments` | List appointments |
| GET | `/api/camps` | List health camps |
| POST | `/api/camps` | Add a health camp |
| POST | `/api/camps/{campId}/register` | Register for a health camp |
| GET | `/api/reports/summary` | Generate a system summary report |

Administrator-only operations are protected through server-side authorization checks.

## 7. Authentication and Account Management

- User accounts are stored in the MySQL `user_accounts` table.
- Passwords are hashed using BCrypt instead of being stored as plain text.
- Users can create accounts through the registration page.
- Administrator registration requires an invite code configured locally.
- A default administrator account can be initialized during application startup if the configured administrator email does not already exist.
- User and administrator accounts have separate roles and dashboard access.
- The application uses server-side sessions to manage authentication.

Administrator credentials and invite codes must be configured locally. Never publish actual passwords or invite codes in the GitHub repository.

## 8. Java Concepts Demonstrated

The project demonstrates several core Java and advanced Java concepts required for Full Stack Development:

- **Packages and Layered Architecture:** Organizing the application into controller, service, repository, model and configuration packages.
- **Encapsulation:** Using private entity fields with getters and setters.
- **Inheritance:** Using a common `Person` class for entities such as `Patient` and `Doctor`.
- **Abstraction:** Defining common behavior through abstract classes and interfaces.
- **Method Overriding:** Implementing specialized behavior in derived classes.
- **Runtime Polymorphism:** Using parent-class references to access overridden methods.
- **Interfaces:** Defining service contracts and implementing business logic separately.
- **Collections and Generics:** Managing and processing application data.
- **Exception Handling:** Handling errors through custom exceptions and a global exception handler.
- **Multithreading and Asynchronous Programming:** Generating summary reports using Spring's `@Async` and a thread pool.
- **Database Connectivity:** Persisting application data using Spring Data JPA and MySQL.
- **Authentication and Authorization:** Managing user sessions and role-based access.
- **Password Security:** Hashing passwords using BCrypt.

## 9. Database Information

PulseBridge uses MySQL as its relational database.

The same database, `pulsebridge_db`, is used for:

- User accounts
- Patient information
- Doctor information
- Appointment records
- Community health camps
- Health camp registrations

No separate database is required for the health camp suggestion and registration features.

## 10. Project Structure

The application follows a layered architecture:

- **Controller Layer:** Handles HTTP requests and API endpoints.
- **Service Layer:** Contains business logic and application operations.
- **Repository Layer:** Communicates with the database using Spring Data JPA.
- **Model Layer:** Contains entity classes representing database tables.
- **Configuration Layer:** Contains application and security configurations.
- **Static Resources:** Contains the HTML, CSS and JavaScript frontend.

## 11. Project Objective and SDG Alignment

PulseBridge is designed to support **United Nations Sustainable Development Goal 3 – Good Health and Well-being**.

The application aims to:

- Improve access to basic healthcare information.
- Simplify patient registration and appointment booking.
- Encourage participation in free community health camps.
- Provide a centralized platform for managing community healthcare activities.
- Promote awareness and accessibility of healthcare resources.

## 12. Classroom Project Disclaimer

PulseBridge is an educational prototype developed for academic purposes. It is not a production healthcare system and is not intended to replace professional medical services.

Use sample data only. Do not enter real patient information, medical records or sensitive personal information.