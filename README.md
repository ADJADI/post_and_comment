# post-and-comment

A REST API for managing posts and comments, built with Spring Boot 4 and PostgreSQL 18.

## Stack

- **Java 21** + **Spring Boot 4.0.6**
- **Spring Data JPA** + **Hibernate**
- **Flyway** for database migrations
- **PostgreSQL 18**
- **Docker** + **Docker Compose**

## API Endpoints

| Method | Endpoint                        | Description           |
|--------|---------------------------------|-----------------------|
| GET    | `/api/posts`                    | List all posts        |
| POST   | `/api/posts`                    | Create a post         |
| GET    | `/api/posts/{id}`               | Get a post            |
| PUT    | `/api/posts/{id}`               | Update a post         |
| DELETE | `/api/posts/{id}`               | Delete a post         |
| GET    | `/api/posts/{id}/comments`      | List post comments    |
| POST   | `/api/posts/{id}/comments`      | Add a comment         |
| DELETE | `/api/comments/{id}`            | Delete a comment      |
| GET    | `/actuator/health`              | Health check          |

## Getting Started

### Prerequisites

- Docker & Docker Compose

### Run with Docker Compose

```bash
# Copy and adjust environment variables
cp .env.example .env

# Build and start all services
docker compose up --build
```

The API will be available at `http://localhost:8080`.

### Run locally (requires a running PostgreSQL instance)

```bash
mvn spring-boot:run
```

## Example Requests

```bash
# Create a post
curl -X POST http://localhost:8080/api/posts \
  -H "Content-Type: application/json" \
  -d '{"title": "Hello World", "content": "My first post"}'

# List posts
curl http://localhost:8080/api/posts

# Add a comment
curl -X POST http://localhost:8080/api/posts/1/comments \
  -H "Content-Type: application/json" \
  -d '{"content": "Great post!"}'
```
