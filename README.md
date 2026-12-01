# Hospital Management System (HMS)

A Hospital Management System developed using Java and Spring Boot to manage hospital operations through RESTful APIs.

## Project Overview

The Hospital Management System is a backend application designed to manage patients, doctors, appointments, and prescriptions. It provides secure authentication and authorization using JWT and stores application data in a MySQL database.

## Technologies Used

- **Programming Language:** Java 21
- **Backend Framework:** Spring Boot
- **Build Tool:** Gradle
- **Database:** MySQL
- **ORM:** Spring Data JPA and Hibernate
- **Authentication:** Spring Security and JWT
- **API Testing:** Postman
- **IDE:** IntelliJ IDEA

## Features

### 1. Patient Management
- Register new patients.
- Retrieve patient details.
- Update patient information.
- Delete patient records.

### 2. Doctor Management
- Add doctor details.
- View doctor information.
- Update doctor records.
- Delete doctor records.

### 3. Appointment Management
- Book appointments.
- Retrieve appointment details.
- Manage appointment records.

### 4. Prescription Management
- Create prescriptions.
- Manage prescription details.
- Add prescription medicines.

### 5. Authentication and Authorization
- User registration and login.
- JWT-based authentication.
- Secure API endpoints.
- Role-based access control.

## Project Structure

```text
hospital-management-system
│
├── src
│   └── main
│       ├── java
│       │   └── com
│       │       └── hospital
│       └── resources
│           └── application.yaml
│
├── gradle
├── build.gradle
├── settings.gradle
├── gradlew
├── gradlew.bat
└── .gitignore
```

## Installation and Setup

### Prerequisites

- Java JDK 21
- MySQL
- IntelliJ IDEA
- Postman

### Steps to Run the Project

1. Clone the repository:

```bash
git clone https://github.com/harshraj747ece/hospital-management-system.git
```

2. Open the project in IntelliJ IDEA.

3. Configure your MySQL database.

4. Set the required database credentials and JWT secret as environment variables according to `application.yaml`.

5. Run the application using IntelliJ IDEA or Gradle:

```bash
./gradlew bootRun
```

On Windows:

```bash
gradlew.bat bootRun
```

6. Test the REST APIs using Postman.

## API Testing

All REST APIs were tested using Postman.

The project includes endpoints for:

- Patient Management
- Doctor Management
- Appointment Management
- Prescription Management
- User Authentication

## Security

- JWT-based authentication.
- Password protection.
- Environment variables for sensitive configuration.
- Secure API access.

## Author

**Harsh Raj**

B.Tech - Electronics and Communication Engineering

GitHub: https://github.com/harshraj747ece

---

If you find this project useful, feel free to explore the repository.
