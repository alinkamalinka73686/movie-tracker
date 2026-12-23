# Movie Tracker

- **Student ID:** 73686
- **Partner's student ID:** 73795

## Description

Movie Tracker is a Spring Boot web application for managing a list of movies (create, read, update, delete). It stores its movies in its own PostgreSQL database, exposes them through a REST API, and shows books from the partner's Book Tracker application, retrieved from the partner's REST API by the backend.

The web page has two separate sections:

- **Our Movies** – data from this application's database
- **Partner Books** – data from the partner's REST API

If the partner API is unavailable, the movie functions keep working and the page shows a message instead of the books.

## Links

| What | Link |
| --- | --- |
| My application | https://movie-tracker-h48m.onrender.com |
| Partner's application | https://book-tracker-hj9m.onrender.com |
| Partner's repository | https://github.com/73795/book-tracker |

The applications run on free hosting, so the first request after inactivity can take about a minute.

## Technology

Java 21, Spring Boot, Spring Data JPA, Thymeleaf, PostgreSQL, Docker, Render.

## Architecture

```mermaid
flowchart LR
    U[Web browser]
    subgraph A[Movie Tracker - student 73686]
        MA[Web UI and REST API]
        DA[(Movie database<br>PostgreSQL)]
    end
    subgraph B[Book Tracker - student 73795]
        BA[Web UI and REST API]
        DB[(Book database)]
    end
    U --> MA
    U --> BA
    MA --> DA
    BA --> DB
    MA -- GET /api/books --> BA
    BA -- GET /api/movies --> MA
```

Neither application accesses the other's database. They communicate only through REST APIs.

## REST API

Base URL: `https://movie-tracker-h48m.onrender.com`

| Method | Path | Description |
| --- | --- | --- |
| GET | `/api/movies` | List all movies |
| GET | `/api/movies/{id}` | Get one movie |
| POST | `/api/movies` | Create a movie |
| PUT | `/api/movies/{id}` | Update a movie |
| DELETE | `/api/movies/{id}` | Delete a movie |
| GET | `/api/movies/partner-books` | Books retrieved from the partner API |

A request for a movie that does not exist returns `404 Not Found`.

### List movies

`GET /api/movies`

```json
[
  {
    "id": 2,
    "title": "One day",
    "director": "Lone Scherfig",
    "year": 2011,
    "genre": "romantic drama",
    "watched": true
  }
]
```

### Get one movie

`GET /api/movies/2`

```json
{
  "id": 2,
  "title": "One day",
  "director": "Lone Scherfig",
  "year": 2011,
  "genre": "romantic drama",
  "watched": true
}
```

### Create a movie

`POST /api/movies` with header `Content-Type: application/json`

```json
{
  "title": "Inception",
  "director": "Christopher Nolan",
  "year": 2010,
  "genre": "science fiction",
  "watched": false
}
```

The response is the saved movie with its new `id`:

```json
{
  "id": 3,
  "title": "Inception",
  "director": "Christopher Nolan",
  "year": 2010,
  "genre": "science fiction",
  "watched": false
}
```

### Update a movie

`PUT /api/movies/3` with header `Content-Type: application/json`

```json
{
  "title": "Inception",
  "director": "Christopher Nolan",
  "year": 2010,
  "genre": "science fiction",
  "watched": true
}
```

The response is the updated movie, including `"id": 3`.

### Delete a movie

`DELETE /api/movies/3` returns `200 OK` with an empty body.

### Partner books

`GET /api/movies/partner-books` returns the partner's data, for example:

```json
[
  {
    "id": 6,
    "title": "Quo Vadis",
    "author": "Henryk Sienkiewicz",
    "year": 1896,
    "genre": "Historical Fiction",
    "status": "COMPLETED",
    "rating": 10
  }
]
```

## Running locally

Requirements: Java 21 and PostgreSQL.

1. Clone the repository:

   ```bash
   git clone https://github.com/alinkamalinka73686/movie-tracker.git
   cd movie-tracker
   ```

2. Create an empty PostgreSQL database named `movies`.

3. Set the environment variables (Windows PowerShell):

   ```powershell
   $env:DB_URL="jdbc:postgresql://localhost:5432/movies"
   $env:DB_USER="postgres"
   $env:DB_PASSWORD="your_password"
   $env:PARTNER_API_URL="https://book-tracker-hj9m.onrender.com/api/books"
   ```

4. Start the application:

   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

   On Linux or macOS use `export NAME=value` and `./mvnw spring-boot:run`.

5. Open http://localhost:8080

## Screenshot

Local data (Our Movies) and external data (Partner Books):

![Movie Tracker with local and partner data](screenshot.png)

## Screenshots

![Movie Tracker](screenshot.png)
