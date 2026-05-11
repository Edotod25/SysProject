# Guida TODO (JDBC + Servlet)

1. **Bootstrap applicazione**
- File: `src/main/java/com/sistinf/coursehub/CourseHubApplication.java`
- Implementare DataSource, init DB, wiring repository/service/controller, avvio Jetty.

2. **Repository JDBC**
- File: `src/main/java/com/sistinf/coursehub/repository/*.java`
- Completare CRUD base e query con PreparedStatement.
- Usare mapping ResultSet -> model/DTO.

3. **Service layer (business rules)**
- File: `src/main/java/com/sistinf/coursehub/service/*.java`
- Regole chiave su `EnrollmentService`:
  - studente e corso devono essere attivi
  - no iscrizioni duplicate
  - posti disponibili rispetto a `maxSeats`

4. **Servlet REST**
- File: `src/main/java/com/sistinf/coursehub/web/ApiServlet.java`
- Gestire rotte, path variable, query param, parsing JSON, status code.

5. **Error handling unificato**
- File: `src/main/java/com/sistinf/coursehub/exception/*.java`
- Restituire payload JSON uniforme: `timestamp`, `status`, `error`, `message`.

6. **Correggere la gestione degli errori lato FE**
- File: `src/main/resources/static/app.js`

## Endpoint minimi
- `GET /api/students`
- `POST /api/students`
- `PATCH /api/students/{id}/disable`
- `GET /api/courses`
- `POST /api/courses`
- `POST /api/enrollments`
- `PATCH /api/enrollments/{id}/cancel`

## Ulteriori endpoint da rendere funzionanti
- `GET /api/students/active`
- `GET /api/courses/active`
- `GET /api/enrollments/student/{id}`
- `GET /api/enrollments/course/{id}`
- `GET /api/dashboard/summary`

## Checklist finale
- [ ] Progetto avviabile con `mvn exec:java`
- [ ] Frontend operativo su `http://localhost:8080`
- [ ] Regole business iscrizione rispettate
- [ ] Report SQL popolati
- [ ] Errori REST in formato JSON coerente
