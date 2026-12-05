# Hospital Management System

## Project Description

The Hospital Management System is a web-based application developed using Java Spring Boot and MySQL.

It helps manage hospital activities such as patients, doctors, appointments, prescriptions, and billing.

## Technologies Used

- Java 17
- Spring Boot
- Spring Data JPA
- Spring Security
- Thymeleaf
- MySQL
- HTML and CSS
- Maven

## Modules

1. User Registration and Login
2. Patient Management
3. Doctor Management
4. Appointment Management
5. Prescription Management
6. Billing Management

## Project Structure

```text
hospital
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── hospital
│   │   │           ├── controller
│   │   │           ├── model
│   │   │           ├── repository
│   │   │           ├── service
│   │   │           └── config
│   │   └── resources
│   │       ├── templates
│   │       └── application.properties
├── pom.xml
└── README.md
```

## Database Setup

1. Open MySQL Workbench.
2. Create the database:

```sql
CREATE DATABASE hospital_db;
```

3. Open `src/main/resources/application.properties`.
4. Update your MySQL username and password.

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/hospital_db
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
spring.jpa.hibernate.ddl-auto=update
```

Replace `YOUR_MYSQL_PASSWORD` with your actual MySQL password.

## How to Run the Project

1. Open the project in VS Code.
2. Make sure MySQL is running.
3. Open the terminal in the project folder.
4. Run:

```powershell
.\mvnw.cmd spring-boot:run
```

5. Open the application in your browser:

http://localhost:8080/dashboard

## Project Pages

- Dashboard: http://localhost:8080/dashboard
- Patients: http://localhost:8080/patients
- Doctors: http://localhost:8080/doctors
- Appointments: http://localhost:8080/appointments
- Prescriptions: http://localhost:8080/prescriptions
- Billing: http://localhost:8080/bills
- User Registration: http://localhost:8080/users/register
- User Login: http://localhost:8080/users/login

## Conclusion

The Hospital Management System provides basic hospital management functionality through a web application. It uses Spring Boot for backend development, Thymeleaf for web pages, and MySQL for database storage.
