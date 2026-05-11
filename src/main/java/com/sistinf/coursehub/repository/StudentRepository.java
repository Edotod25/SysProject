package com.sistinf.coursehub.repository;

import com.sistinf.coursehub.model.Student;

import javax.sql.DataSource;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class StudentRepository {
    private final DataSource dataSource;

    public StudentRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    /* TODO Step-by-step: SELECT studenti ordinati */
    public List<Student> findAllOrdered() { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: SELECT studenti attivi ordinati */
    public List<Student> findActiveOrdered() { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: SELECT studente per id */
    public Optional<Student> findById(Long id) { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: INSERT studente con chiave generata */
    public Student insert(String fullName, String email, LocalDate enrollmentDate, boolean active) { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: UPDATE active per id */
    public Student updateActive(Long id, boolean active) { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: COUNT studenti */
    public long countAll() { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: COUNT studenti attivi */
    public long countActive() { throw new UnsupportedOperationException("TODO"); }
}
