UserEntity Project

This is a simple Spring Boot project where I created a User Entity and basic API for user registration.

Features
Create User (Name, Email, Password)
Used DTO (Request & Response)
Validation for input fields
Global Exception Handling
H2 in-memory database
Technologies Used
Java 17
Spring Boot
Spring Data JPA
H2 Database
Maven
How to Run
Open project in VS Code 
Run:
mvn spring-boot:run
Open browser:
http://localhost:8081
API
Create User

POST /api/users

Sample Request
{
  "name": "Divya",
  "email": "divya@gmail.com",
  "password": "12345"
}

Screenshot: 
<img width="1852" height="760" alt="image" src="https://github.com/user-attachments/assets/8d419e08-7a8a-41a8-bc30-7eb7afee11cc" />


