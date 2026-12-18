Book Management System

A RESTful backend application built with Java, Spring Boot, and PostgreSQL to manage book inventory and catalog records. The entire project is containerized using Docker and Docker Compose so it can be built and run reliably on any machine with a single command.

Tech Stack

• Backend: Java 21, Spring Boot, Spring Web, Spring Data JPA, Hibernate, Lombok
• Database: PostgreSQL 15
• Containerization & Build: Docker, Docker Compose, Maven
• Testing: Postman

Project Architecture

The application follows a standard layered architecture to keep request handling, business logic, and database access separate and easy to maintain:
• Controller Layer: Exposes REST endpoints (/api/book) and handles incoming HTTP requests and JSON responses.
• Service Layer: Contains core business logic and validation rules.
• Repository Layer: Uses Spring Data JPA to handle database queries and CRUD operations.
• Entity & Exception Handling: Maps the Book model to PostgreSQL and returns structured JSON responses with clear HTTP status codes (such as 404 Not Found when a record doesn't exist).

How to Run with Docker (Recommended)

You don't need to install Java, Maven, or PostgreSQL locally to run this project—just make sure Docker Desktop is running.
1. Clone the repository:bash
git clone https://github.com/riachembra308/SpringBootBookProject.git
cd SpringBootBookProject
Use code with caution.
2. Build and start the application and database containers:bash
docker compose up --build
Use code with caution.
3. Test the API:
Once Spring Boot finishes starting up, the API is available at http://localhost:8080/api/book. You can test endpoints using Postman or curl.
4. Stop the containers:bash
docker compose down
Use code with caution.

Sample API Endpoints


Method	Endpoint	Description
POST
	/api/book	Add a new book record
GET
	/api/book	Retrieve all books
GET
	/api/book/{id}	Retrieve a specific book by ID
PUT
	/api/book/{id}	Update an existing book record
DELETE
	/api/book/{id}	Delete a book record


Sample JSON Payload (POST /api/book)

json
{
  "title": "The Da Vinci Code",
  "author": "Dan Brown",
  "genre": "Thriller",
  "price": 14.99,
  "publishedYear": 2003,
  "availability": true
}
Use code with caution.

Troubleshooting & Container Inspection

To inspect the running services or debug logs locally:
• Check running containers: docker ps
• View live application logs: docker logs -f book-springboot
• Open a shell inside the app container: docker exec -it book-springboot sh
