# PulseBridge – Community Health & Care Portal

PulseBridge is a student full-stack web application built with Java 17, Spring Boot, Spring Data JPA, MySQL, HTML, CSS and JavaScript. It supports patient registration, doctor directory, appointment booking, and free community health camp registration aligned with UN Sustainable Development Goal 3 (Good Health and Well-being).

## Technology
- Java 17+
- Spring Boot 3.5.x
- Maven
- Spring Web, Spring Data JPA and Bean Validation
- MySQL 8+
- HTML, CSS and JavaScript

## 1. Create the database
Run this in MySQL Workbench:

```sql
CREATE DATABASE pulsebridge_db;
```

## 2. Configure MySQL
Open `src/main/resources/application.properties` and set your local credentials:

```properties
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

Do not commit your actual database password to GitHub.

## 3. Run the website
Open the `PulseBridge_Web` folder in VS Code (the folder containing `pom.xml`). In the terminal run:

```bash
mvn spring-boot:run
```

When Spring Boot starts, open `http://localhost:8080`.

The application creates the database tables automatically and loads sample doctors and free community health camps on first startup.

## 4. Main features
- Register and view patients
- Browse doctor profiles
- Book appointments
- Browse free community health camps
- Register patients for a camp
- Generate a hospital summary report asynchronously

## 5. Useful API endpoints
- `GET /api/patients` – list patients
- `POST /api/patients` – register a patient
- `GET /api/doctors` – list doctors
- `GET /api/appointments` – list appointments
- `POST /api/appointments` – book an appointment
- `GET /api/camps` – list health camps
- `POST /api/camps` – add a health camp
- `POST /api/camps/{campId}/register` – register for a camp
- `GET /api/reports/summary` – request a summary report

## 6. Java concepts demonstrated
- Packages and layered architecture
- Encapsulation through entity fields and accessors
- Inheritance and abstraction through the `Person`, `Patient` and `Doctor` classes
- Method overriding and runtime polymorphism
- Interfaces in the service layer
- Collections and generics
- Exception handling with a custom exception and global handler
- Asynchronous report generation using Spring `@Async` and a thread pool
- Database persistence using Spring Data JPA

## Classroom-project note
This is an educational prototype, not a production healthcare system. It does not currently include authentication or role-based access. Use sample data only; do not enter real patient or medical information.


## PulseBridge upgraded login and dashboards

### Authentication
- User accounts are saved in the MySQL `user_accounts` table.
- Passwords are hashed with BCrypt; plain-text passwords are not stored.
- Users can register from the Create account tab.
- Admin registration requires the invite code configured as `pulsebridge.admin-signup-code`.
- A first administrator is created automatically on startup if the configured admin email does not exist.

### Local demo administrator
- Email: `admin@pulsebridge.local`
- Password: `ChangeMe123!`
- Admin registration invite code: `PB-ADMIN-2026`

Change these values in `src/main/resources/application.properties` before sharing the project or using it outside your own computer. Do not commit real credentials to GitHub.

### Run
1. Make sure MySQL Server is running and the database credentials in `application.properties` are correct.
2. Open the project folder in VS Code.
3. In the terminal, run `mvn clean compile`.
4. Run `mvn spring-boot:run`.
5. Open `http://localhost:8080`.

The first run creates/updates the database tables through JPA. The login feature uses the same `pulsebridge_db` database; no second database is required.

### Role behavior in this student demo
- Users can sign in, create patient entries, browse doctors and camps, book appointments, and register patients for camps.
- Administrators can generate the system summary report.
- The application uses server-side session checks for API access. This is an educational prototype, not a production medical-record system.
