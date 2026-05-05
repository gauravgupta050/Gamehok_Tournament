Tournament Management System
A simple Spring Boot application to manage tournaments with basic CRUD operations.

Features
Create, update, delete tournaments
View all tournaments
Get tournament by ID
Tech Stack
Java
Spring Boot
Spring Data JPA
PostgreSQL
Maven

Run the Project

Configure PostgreSQL in application.properties:
spring.datasource.url=jdbc:postgresql://localhost:5432/tournament_db
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update


Run:
mvn spring-boot:run
Server starts at port 8080

API
GET /tournaments
GET /tournaments/{id}
POST /tournaments
PUT /tournaments/{id}
DELETE /tournaments/{id}

Notes
Basic version. No security or advanced validation yet.
