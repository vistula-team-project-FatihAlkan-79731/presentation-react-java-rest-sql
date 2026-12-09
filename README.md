# React Frontend with a Java REST Backend and a Relational SQL Database

**Team Project – IT · Vistula University · Technical presentation (advanced track, 120+ minutes)**

The presentation combines the two topics assigned to our team: **A03 – React Frontend with a Java REST Backend**
and **B04 – Relational Databases and SQL**. Everything is demonstrated with one small, fully working application,
*Bookshelf* (React + Vite → Spring Boot REST API → SQL database).

## Authors and contributions

| Student | Student ID | GitHub | Contribution |
|---|---|---|---|
| Fatih Alkan | **79731** | [vistula-team-project-FatihAlkan-79731](https://github.com/vistula-team-project-FatihAlkan-79731) | Part 1 (React frontend, Spring Boot REST API, validation and error handling, frontend and API tests, CI, build/deployment, demo), introduction and conclusions, repository and README |
| Helin Agze Gulec | **79879** | [helingulec79879](https://github.com/helingulec79879) | Part 2 (relational model, keys, constraints, normalisation, SQL queries, indexes and EXPLAIN, transactions and isolation, SQL injection, JDBC/JPA/Hibernate, N+1), database schema and demo data, SQL tests, SQL demo |

The Git history of this repository shows the individual steps (backend, tests, frontend, slides, documentation).

## Links

- GitHub repository: https://github.com/vistula-team-project-FatihAlkan-79731/presentation-react-java-rest-sql
- YouTube recording: https://www.youtube.com/watch?v=eOF8da-i9Ks
- PowerPoint (editable, full speaker notes): [presentation.pptx](presentation.pptx) – https://github.com/vistula-team-project-FatihAlkan-79731/presentation-react-java-rest-sql/blob/main/presentation.pptx
- PDF (viewing copy): [presentation.pdf](presentation.pdf)
- Demo application source: [examples/backend](examples/backend) and [examples/frontend](examples/frontend)

The recording uses **AI-generated narration** (allowed by the course rules): a male voice for Fatih's part and a
female voice for Helin's part. The narration text is exactly the speaker notes of `presentation.pptx`.
The video shows the slides, both presenters with their names and student IDs, and synchronised subtitles.

## Learning objectives

After watching the presentation, a viewer should be able to:

1. Explain the three-tier architecture of a single-page application with a REST backend and a SQL database.
2. Design a REST API with resources, HTTP methods, status codes and one consistent JSON error format.
3. Structure a Spring Boot backend into controllers, services (transactions) and repositories, with DTOs and Bean Validation.
4. Build React components with props, state, effects (with cleanup), custom hooks, controlled forms and React Router.
5. Handle loading, empty and error states and keep data fresh after mutations.
6. Model relational data with primary keys, foreign keys, constraints and normalisation (3NF).
7. Write SQL with joins, aggregates, GROUP BY/HAVING and subqueries; use indexes and read EXPLAIN plans.
8. Explain transactions (ACID), isolation levels, pagination, optimistic locking and SQL injection prevention.
9. Explain how JPA/Hibernate map objects to tables and how to avoid the N+1 query problem.
10. Test the API, the UI and the SQL automatically and run everything with one command.

## Contents and timestamps

Total length: about **2:06:08** (91 slides).

- 0:00:00 Introduction and demo application
- 0:05:32 Part 1 – Architecture, HTTP and REST
- 0:12:54 Part 1 – Java REST backend (Spring Boot)
- 0:28:03 Part 1 – React fundamentals
- 0:50:01 Part 1 – Request lifecycle and testing
- 0:57:27 Part 1 – Build, deployment and live demo
- 1:14:42 Part 2 – Relational model, keys, normalisation
- 1:21:35 Part 2 – SQL: DDL, DML, SELECT, JOINs, aggregates
- 1:35:14 Part 2 – Indexes and EXPLAIN
- 1:39:06 Part 2 – Transactions, isolation, pagination, locking
- 1:46:23 Part 2 – SQL injection, JDBC/JPA/Hibernate, N+1
- 1:56:17 Part 2 – SQL testing and demo
- 2:00:19 Conclusions, trade-offs, how to run, references

<details>
<summary>Timestamp of every slide</summary>

| Time | Slide | Title | Speaker |
|---|---|---|---|
| 0:00:00 | 1 | React Frontend with a Java REST Backend and a Relational SQL Database | Fatih Alkan |
| 0:01:07 | 2 | What you will learn | Fatih Alkan |
| 0:02:23 | 3 | Agenda | Fatih Alkan |
| 0:03:41 | 4 | The demo application: Bookshelf | Fatih Alkan |
| 0:05:08 | 5 | Part 1 | Fatih Alkan |
| 0:05:32 | 6 | Architecture at a glance | Fatih Alkan |
| 0:06:52 | 7 | Single-page application vs. classic web pages | Fatih Alkan |
| 0:08:19 | 8 | HTTP in one slide | Fatih Alkan |
| 0:09:45 | 9 | REST: resources, not actions | Fatih Alkan |
| 0:11:20 | 10 | The Bookshelf REST API contract | Fatih Alkan |
| 0:12:54 | 11 | Backend project structure (Spring Boot 4, Java 21) | Fatih Alkan |
| 0:14:32 | 12 | Layers inside the backend | Fatih Alkan |
| 0:16:04 | 13 | The entity: Book mapped to the books table | Fatih Alkan |
| 0:17:34 | 14 | DTOs: what goes over the wire | Fatih Alkan |
| 0:19:04 | 15 | The REST controller | Fatih Alkan |
| 0:20:33 | 16 | The service: business rules and transactions | Fatih Alkan |
| 0:22:01 | 17 | Validation: never trust the client | Fatih Alkan |
| 0:23:32 | 18 | One error format for the whole API | Fatih Alkan |
| 0:25:04 | 19 | CORS and the same-origin policy | Fatih Alkan |
| 0:26:42 | 20 | API documentation with Swagger UI (OpenAPI) | Fatih Alkan |
| 0:28:03 | 21 | Why React? | Fatih Alkan |
| 0:29:31 | 22 | Frontend project: Vite + React | Fatih Alkan |
| 0:31:09 | 23 | Components and JSX | Fatih Alkan |
| 0:32:37 | 24 | Component tree of the Bookshelf frontend | Fatih Alkan |
| 0:34:02 | 25 | Props: passing data to child components | Fatih Alkan |
| 0:35:31 | 26 | State with useState | Fatih Alkan |
| 0:36:57 | 27 | Rendering lists, keys and conditional UI | Fatih Alkan |
| 0:38:21 | 28 | Side effects with useEffect: loading data | Fatih Alkan |
| 0:39:50 | 29 | The API client: one place for HTTP | Fatih Alkan |
| 0:41:15 | 30 | Loading, error and empty states | Fatih Alkan |
| 0:42:36 | 31 | Controlled forms and submitting | Fatih Alkan |
| 0:44:06 | 32 | Routing with React Router | Fatih Alkan |
| 0:45:32 | 33 | Filters in the URL with useSearchParams | Fatih Alkan |
| 0:46:58 | 34 | After a mutation: keeping data fresh | Fatih Alkan |
| 0:48:26 | 35 | Accessibility and user experience details | Fatih Alkan |
| 0:50:01 | 36 | One click, end to end: the request lifecycle | Fatih Alkan |
| 0:51:43 | 37 | Testing strategy | Fatih Alkan |
| 0:53:05 | 38 | Backend tests: Spring Boot + MockMvc | Fatih Alkan |
| 0:54:38 | 39 | Frontend tests: Vitest + React Testing Library | Fatih Alkan |
| 0:56:04 | 40 | Continuous integration with GitHub Actions | Fatih Alkan |
| 0:57:27 | 41 | Build and deployment | Fatih Alkan |
| 0:59:03 | 42 | Demo: the application running locally | Fatih Alkan |
| 1:00:33 | 43 | Demo: book list with categories | Fatih Alkan |
| 1:01:52 | 44 | Demo: search and filter (state in the URL) | Fatih Alkan |
| 1:03:18 | 45 | Demo: details page (route parameter) | Fatih Alkan |
| 1:04:27 | 46 | Demo: client-side validation | Fatih Alkan |
| 1:05:39 | 47 | Demo: creating a book | Fatih Alkan |
| 1:06:40 | 48 | Demo: the new book was saved | Fatih Alkan |
| 1:07:23 | 49 | Demo: editing and deleting | Fatih Alkan |
| 1:08:35 | 50 | Demo: error scenarios (409 and 404) | Fatih Alkan |
| 1:09:57 | 51 | Demo: statistics from SQL aggregates | Fatih Alkan |
| 1:11:21 | 52 | Part 1 summary | Fatih Alkan |
| 1:12:52 | 53 | Part 2 | Helin Agze Gulec |
| 1:13:33 | 54 | SQL demo: the data behind the application | Helin Agze Gulec |
| 1:14:42 | 55 | Why a relational database? | Helin Agze Gulec |
| 1:16:10 | 56 | Tables, rows, columns and data types | Helin Agze Gulec |
| 1:17:37 | 57 | Primary keys: identifying every row | Helin Agze Gulec |
| 1:18:59 | 58 | Foreign keys and relationship types | Helin Agze Gulec |
| 1:20:25 | 59 | The Bookshelf schema (ER diagram) | Helin Agze Gulec |
| 1:21:35 | 60 | DDL: creating the schema (schema.sql) | Helin Agze Gulec |
| 1:23:04 | 61 | Constraints: the database protects the data | Helin Agze Gulec |
| 1:24:34 | 62 | Normalisation: one fact in one place | Helin Agze Gulec |
| 1:26:02 | 63 | DML: INSERT, UPDATE, DELETE | Helin Agze Gulec |
| 1:27:23 | 64 | SELECT: filtering, sorting, pattern matching | Helin Agze Gulec |
| 1:28:46 | 65 | INNER JOIN: combining related tables | Helin Agze Gulec |
| 1:29:59 | 66 | INNER JOIN vs. LEFT JOIN | Helin Agze Gulec |
| 1:31:15 | 67 | Aggregates: COUNT, SUM, AVG with GROUP BY | Helin Agze Gulec |
| 1:32:37 | 68 | HAVING and subqueries | Helin Agze Gulec |
| 1:33:52 | 69 | The logical order of a SELECT statement | Helin Agze Gulec |
| 1:35:14 | 70 | Indexes: finding rows fast | Helin Agze Gulec |
| 1:36:34 | 71 | EXPLAIN: how the database runs a query | Helin Agze Gulec |
| 1:37:46 | 72 | Designing many-to-many: books and authors | Helin Agze Gulec |
| 1:39:06 | 73 | Transactions and ACID | Helin Agze Gulec |
| 1:40:30 | 74 | Rollback in practice (automated test) | Helin Agze Gulec |
| 1:41:45 | 75 | Isolation levels and concurrency problems | Helin Agze Gulec |
| 1:43:10 | 76 | Pagination: OFFSET vs. keyset | Helin Agze Gulec |
| 1:44:46 | 77 | Concurrent edits: the lost update and optimistic locking | Helin Agze Gulec |
| 1:46:23 | 78 | SQL injection and parameterised queries | Helin Agze Gulec |
| 1:47:50 | 79 | Common SQL mistakes and how to avoid them | Helin Agze Gulec |
| 1:49:12 | 80 | From SQL to Java: JDBC, JPA and Hibernate | Helin Agze Gulec |
| 1:50:42 | 81 | Repository queries: derived, JPQL and JOIN FETCH | Helin Agze Gulec |
| 1:52:04 | 82 | The N+1 query problem | Helin Agze Gulec |
| 1:53:27 | 83 | Aggregates in JPQL: books per category | Helin Agze Gulec |
| 1:54:49 | 84 | H2 for development, PostgreSQL for production | Helin Agze Gulec |
| 1:56:17 | 85 | Testing the SQL itself | Helin Agze Gulec |
| 1:57:38 | 86 | SQL demo: the database rejects invalid data | Helin Agze Gulec |
| 1:58:57 | 87 | Part 2 summary | Helin Agze Gulec |
| 2:00:19 | 88 | Design decisions and trade-offs | Fatih Alkan |
| 2:01:47 | 89 | How to run everything yourself | Fatih Alkan |
| 2:03:15 | 90 | References | Fatih Alkan |
| 2:04:38 | 91 | Thank you | Fatih Alkan |

</details>

## Application overview

```
Browser (React SPA, Vite)  --HTTP + JSON-->  Spring Boot REST API  --JDBC/JPA-->  SQL database (H2 / PostgreSQL)
                                             controller -> service -> repository
```

- **Frontend** (`examples/frontend`): React 19, React Router, Vite, Vitest + React Testing Library.
  Pages: book list with search and category filter (state in the URL), book details, create/edit form (controlled,
  client + server validation), categories (409 conflicts), statistics (SQL aggregates).
- **Backend** (`examples/backend`): Spring Boot 4, Java 21, Spring Web MVC, Spring Data JPA (Hibernate), Bean Validation,
  springdoc-openapi (Swagger UI), H2 (PostgreSQL mode) and a `postgres` profile for PostgreSQL.
- **Database**: `categories 1 : N books`, foreign key with `ON DELETE RESTRICT`, `UNIQUE` and `CHECK` constraints,
  indexes on `books.category_id` and `books.author`. Schema: [schema.sql](examples/backend/src/main/resources/db/schema.sql),
  data: [data.sql](examples/backend/src/main/resources/db/data.sql).
- The production build of the React app is placed in `examples/backend/src/main/resources/static`, so **one jar serves the UI and the API**.

**Design decisions:** DTO records instead of exposing entities; hand-written SQL schema instead of Hibernate DDL;
`JOIN FETCH` to avoid N+1; one global `@RestControllerAdvice` error format; filters stored in the URL.
**Limitations:** no authentication, no pagination, the demo database is rebuilt on every start (Flyway would be used in production).

## Prerequisites and setup

- JDK **21** or newer (Maven is downloaded by the Maven Wrapper)
- Node.js **20+** only if you want to run the frontend dev server or its tests

```bash
git clone https://github.com/vistula-team-project-FatihAlkan-79731/presentation-react-java-rest-sql
cd presentation-react-java-rest-sql/examples/backend

./mvnw spring-boot:run          # Windows: mvnw.cmd spring-boot:run
```

| URL | What |
|---|---|
| http://localhost:8080 | React application (served by Spring Boot) |
| http://localhost:8080/api/books | REST API |
| http://localhost:8080/swagger-ui.html | Swagger UI |
| http://localhost:8080/h2-console | H2 console – JDBC URL `jdbc:h2:mem:bookshelf`, user `sa`, empty password |

Frontend development with hot reload (API calls are proxied to port 8080):

```bash
cd examples/frontend
npm install
npm run dev                     # http://localhost:5173
```

PostgreSQL instead of H2:

```bash
export DB_URL=jdbc:postgresql://localhost:5432/bookshelf DB_USER=bookshelf DB_PASSWORD=...
./mvnw spring-boot:run -Dspring-boot.run.profiles=postgres
```

## API and database

| Method | URL | Success | Errors |
|---|---|---|---|
| GET | `/api/books?categoryId=&q=` | 200 | 400 |
| GET | `/api/books/{id}` | 200 | 404, 400 |
| POST | `/api/books` | 201 + Location | 400, 404 |
| PUT | `/api/books/{id}` | 200 | 400, 404 |
| DELETE | `/api/books/{id}` | 204 | 404 |
| GET | `/api/categories` | 200 | – |
| POST | `/api/categories` | 201 | 400, 409 |
| DELETE | `/api/categories/{id}` | 204 | 404, 409 |
| GET | `/api/stats` | 200 | – |
| GET | `/api/info` | 200 | – |

```bash
curl "http://localhost:8080/api/books?categoryId=2&q=lem"
curl -X POST http://localhost:8080/api/books -H "Content-Type: application/json" \
     -d '{"title":"Foundation","author":"Isaac Asimov","publicationYear":1951,"pages":255,"categoryId":2}'
curl -i http://localhost:8080/api/books/999          # 404 with JSON error
curl -i -X DELETE http://localhost:8080/api/categories/1   # 409: category still has books
```

Error format (all errors):

```json
{"timestamp":"2026-12-09T09:41:12Z","status":400,"error":"Bad Request","message":"Validation failed",
 "path":"/api/books","fieldErrors":{"title":"Title is required","categoryId":"Category is required"}}
```

SQL examples from the presentation (all verified by `SqlQueriesTests`):

```sql
SELECT c.name, COUNT(b.id) AS books
FROM categories c LEFT JOIN books b ON b.category_id = c.id
GROUP BY c.name;                                          -- History has 0 books

SELECT title, pages FROM books
WHERE pages > (SELECT AVG(pages) FROM books);             -- 6 books

EXPLAIN SELECT title FROM books WHERE author = 'Stanislaw Lem';   -- uses idx_books_author
```

## Verification

```bash
cd examples/backend  && ./mvnw test     # 29 tests: API (MockMvc) + SQL (JdbcTemplate)
cd examples/frontend && npm test        # 12 tests: API client, list page, form page
```

GitHub Actions ([build.yml](.github/workflows/build.yml)) runs both test suites and the production build on every push and pull request.

### Diagrams

[Architecture](doc/architecture.png) · [Backend layers](doc/backend-layers.png) · [Database schema](doc/database-schema.png) · [Build and deployment](doc/build-and-deployment.png)

![Architecture](doc/architecture.png)

### Screenshots (`doc/screenshots/`, taken from the running application)

| | |
|---|---|
| [00 Backend running locally](doc/screenshots/00-backend-running-locally.png) | [01 Book list](doc/screenshots/01-book-list.png) |
| [02 Filter + search](doc/screenshots/02-filter-and-search.png) | [03 Book details](doc/screenshots/03-book-details.png) |
| [04 Client-side validation](doc/screenshots/04-form-validation.png) | [05 Filled form](doc/screenshots/05-form-filled.png) |
| [06 Created book](doc/screenshots/06-created-book-details.png) | [07 Edit form](doc/screenshots/07-edit-form.png) |
| [08 Delete confirmation](doc/screenshots/08-delete-confirm.png) | [09 After delete](doc/screenshots/09-after-delete.png) |
| [10 Duplicate category – 409](doc/screenshots/10-category-duplicate-409.png) | [11 Delete used category – 409](doc/screenshots/11-category-delete-409.png) |
| [12 Statistics](doc/screenshots/12-statistics.png) | [13 Book not found – 404](doc/screenshots/13-book-not-found-404.png) |
| [14 Swagger UI](doc/screenshots/14-swagger.png) | [15 JSON response](doc/screenshots/15-api-json-response.png) |
| [16 SQL SELECT](doc/screenshots/16-sql-select-books.png) | [17 INNER JOIN](doc/screenshots/17-sql-inner-join.png) |
| [18 LEFT JOIN + GROUP BY](doc/screenshots/18-sql-left-join-group-by.png) | [19 Subquery](doc/screenshots/19-sql-having-subquery.png) |
| [20 Foreign key error](doc/screenshots/20-sql-foreign-key-error.png) | [21 CHECK error](doc/screenshots/21-sql-check-error.png) |
| [22 EXPLAIN uses the index](doc/screenshots/22-sql-explain-index.png) | |

## References

- React documentation – https://react.dev
- React Router – https://reactrouter.com
- Vite – https://vite.dev · Vitest – https://vitest.dev · Testing Library – https://testing-library.com
- Spring Boot reference – https://docs.spring.io/spring-boot/
- Spring Data JPA reference – https://docs.spring.io/spring-data/jpa/reference/
- Jakarta Persistence and Bean Validation – https://jakarta.ee/specifications/
- Hibernate ORM documentation – https://hibernate.org/orm/documentation/
- PostgreSQL documentation (SQL, indexes, EXPLAIN, transaction isolation) – https://www.postgresql.org/docs/
- H2 Database Engine – https://www.h2database.com
- MDN Web Docs: HTTP, Fetch API, CORS – https://developer.mozilla.org
- OWASP SQL Injection Prevention Cheat Sheet – https://cheatsheetseries.owasp.org/cheatsheets/SQL_Injection_Prevention_Cheat_Sheet.html
- springdoc-openapi – https://springdoc.org
