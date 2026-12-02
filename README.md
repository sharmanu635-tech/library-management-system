# Library Management System

A REST API for managing a library, built with **Java 21**, **Spring Boot 4.1.1** and **PostgreSQL**.

## Features

- Add, view, update and delete books
- Search books by title or category, with pagination
- Register, view and update users
- Borrow and return books
- Reserve books and cancel reservations
- Add, view and delete book reviews
- Request validation
- English and Nepali message files

## Tech stack

Java 21, Spring Boot, Spring Web MVC, Spring Data JPA, PostgreSQL, Lombok and Maven.

## How to run

1. Install Java 21 and PostgreSQL.
2. Create the database:
   ```sql
   CREATE DATABASE library_db;
   ```
3. Create a `.env` file in the project root:
   ```
   DB_PASSWORD=your_password_here
   ```
   The default database username is `postgres`.
4. Start the application:
   ```bash
   ./mvnw spring-boot:run        # Windows: .\mvnw.cmd spring-boot:run
   ```

The API runs at `http://localhost:8080`.

## API endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/books` | Add a book |
| GET | `/books` | List books |
| GET | `/books/{bookId}` | Get a book |
| GET | `/books/search?title=` | Search by title |
| GET | `/books/category/{category}` | Search by category |
| PUT | `/books/{bookId}` | Update a book |
| DELETE | `/books/{bookId}` | Delete a book |
| POST | `/users` | Register a user |
| GET | `/users` | List users |
| GET | `/users/{userId}` | Get a user |
| PUT | `/users/{userId}` | Update a user * |
| POST | `/records/borrow` | Borrow a book |
| PUT | `/records/{recordId}/return` | Return a book * |
| GET | `/records/user/{userId}` | Records for a user |
| GET | `/records/book/{bookId}` | Records for a book |
| POST | `/reservations` | Reserve a book |
| PUT | `/reservations/{reservationId}/cancel` | Cancel a reservation * |
| GET | `/reservations/user/{userId}` | Reservations for a user |
| GET | `/reservations/book/{bookId}` | Reservations for a book |
| POST | `/reviews` | Add a review |
| GET | `/reviews/book/{bookId}` | Reviews for a book |
| DELETE | `/reviews/{reviewId}` | Delete a review * |

\* Requires the `X-User-Id` header.

## Limitations

This is a learning project. It has no login or token-based authentication: the `X-User-Id` header is supplied by the client and can be faked. It is not ready for production use.