# 🏏 Cricket Management System – REST API

A Spring Boot RESTful application designed to manage cricket player information. This project demonstrates CRUD (Create, Read, Update, Delete) operations using Spring Boot, Spring Data JPA, Hibernate, and MySQL.

## 📌 Project Overview

The Cricket Management System provides REST APIs to manage cricket player records. Users can create new player records, retrieve all players, search for a player by ID, update existing player details, and delete player records.

The application follows a layered architecture consisting of Entity, Repository, Service, and Controller layers.

## 🚀 Technologies Used

- **Java** – Programming language
- **Spring Boot** – Application development framework
- **Spring Web** – REST API development
- **Spring Data JPA** – Database interaction and persistence
- **Hibernate** – ORM implementation
- **MySQL** – Relational database
- **Lombok** – Reduces boilerplate code
- **Maven** – Dependency management

## 🏗️ Project Architecture

```text
com.msn.cricketmanagementsystem
│
├── entity
│   └── CricketEntity.java
│
├── repository
│   └── CricketRepo.java
│
├── service
│   ├── CricketService.java
│   └── CricketImpl.java
│
└── controller
    └── CricketController.java
```

### Layer Responsibilities

| Layer | Responsibility |
|---|---|
| Entity | Represents the Cricket Player database table |
| Repository | Handles database operations using JpaRepository |
| Service | Contains business logic and CRUD operations |
| Controller | Exposes REST endpoints and handles HTTP requests |

## 🗄️ Player Entity Attributes

The application maintains the following player information:

| Field | Data Type | Description |
|---|---|---|
| playerId | Long | Unique player ID (Primary Key) |
| cricketerName | String | Player's name |
| jerseyNumber | int | Jersey number |
| cricketerRole | String | Player's cricketing role |
| cricketerAge | int | Player's age |
| countryName | String | Player's country |
| matchesPlayed | int | Total matches played |
| strikeRate | double | Player's strike rate |
| iplTeam | String | IPL team name |

## 🔗 REST API Endpoints

**Base URL:**

```text
http://localhost:8431/cricket
```

### 1. Create a Cricket Player

- HTTP Method: `POST`
- Endpoint: `/cricket`

Request Body:

```json
{
  "cricketerName": "Virat Kohli",
  "jerseyNumber": 18,
  "cricketerRole": "Batsman",
  "cricketerAge": 37,
  "countryName": "India",
  "matchesPlayed": 300,
  "strikeRate": 93.5,
  "iplTeam": "Royal Challengers Bengaluru"
}
```

### 2. Get All Cricket Players

- HTTP Method: `GET`
- Endpoint: `/cricket/getAllCricketers`

Retrieves all available cricket player records.

### 3. Get Player By ID

- HTTP Method: `GET`
- Endpoint: `/cricket/getById/{id}`

Example:

```text
GET /cricket/getById/1
```

Retrieves a specific player using their unique ID.

### 4. Update Player Details

- HTTP Method: `PUT`
- Endpoint: `/cricket/updateById/{id}`

Example:

```text
PUT /cricket/updateById/1
```

Request Body:

```json
{
  "cricketerName": "Virat Kohli",
  "jerseyNumber": 18,
  "cricketerRole": "Batsman",
  "cricketerAge": 38,
  "countryName": "India",
  "matchesPlayed": 320,
  "strikeRate": 95.2,
  "iplTeam": "Royal Challengers Bengaluru"
}
```

Updates an existing player's information based on their ID.

### 5. Delete Player By ID

- HTTP Method: `DELETE`
- Endpoint: `/cricket/deleteById/{id}`

Example:

```text
DELETE /cricket/deleteById/1
```

Deletes a player record using their unique ID.

## ⚙️ Application Configuration

Configure the following properties in `application.properties`:

```properties
server.port=8431

spring.datasource.url=jdbc:mysql://localhost:3306/cricketmanagementsystem
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

**Note:** Create the MySQL database before starting the application. Replace the database credentials with your local configuration.

## ▶️ How to Run the Project

1. Clone this repository.
2. Open the project in IntelliJ IDEA.
3. Configure MySQL database credentials.
4. Make sure the required Maven dependencies are installed.
5. Run the Spring Boot main application class.
6. Test the REST APIs using Postman.

## 🧪 API Testing

All CRUD operations can be tested using:

- Postman
- IntelliJ HTTP Client

## 🎯 Key Concepts Implemented

- RESTful API development
- MVC / Layered Architecture
- Entity mapping using JPA annotations
- Dependency Injection using `@Autowired`
- Spring stereotype annotations
- Repository abstraction using `JpaRepository`
- CRUD operations
- HTTP methods and request mapping
- Path variables and request bodies
- Lombok annotations
- Database persistence using Hibernate

## 🔮 Future Enhancements

- Implement exception handling using `@ControllerAdvice`.
- Add input validation using Bean Validation.
- Replace field injection with constructor injection.
- Introduce DTOs for request and response handling.
- Implement pagination and sorting.
- Add Swagger/OpenAPI documentation.
- Implement Spring Security and JWT authentication.

## 👨‍💻 Author

**M Seshadri Naidu**

Java Backend Developer | MCA Graduate

GitHub: [seshadrinaidu](https://github.com/seshadrinaidu)

LinkedIn: [M Seshadri Naidu](https://www.linkedin.com/in/seshadrinaidu/)

### Project Repository

[Spring Boot Cricket Player Management REST API](https://github.com/seshadrinaidu/spring-boot---cricket-player-management-rest-api)
---

⭐ If you find this project useful, feel free to explore the repository and share your feedback.
