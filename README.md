# Login Service
A simple object-oriented login and user management system that allows users to create accounts and securely access personalised workout and calorie tracking features. The project uses an H2 in-memory database for data storage and Swagger for API testing and documentation.

<img width="1681" height="746" alt="image" src="https://github.com/user-attachments/assets/82567114-79c7-4274-a115-baf73b0c1405" />

# Features: 
* User account creation with username and password
* Basic login authentication
* Links each user account to personal workout and calorie data
* Simple error handling for invalid login attempts
* Stores user data in an H2 database
* REST API testing and documentation using Swagger UI

# OOP Concepts Used:
* Encapsulation – User data and fitness information are stored within classes
* Abstraction – Login and data handling are managed through simple methods
* Separation of Concerns – Authentication and tracking features are handled separately

# Tech Stack:
* Java (Spring Boot)
* H2 Database
* Spring Data JPA
* Swagger

# Future Improvements:
* Add password hashing for improved security
* Move from H2 to a persistent database (e.g. PostgreSQL)
* Add JWT-based authentication
* Improve frontend or build a web/mobile interface

