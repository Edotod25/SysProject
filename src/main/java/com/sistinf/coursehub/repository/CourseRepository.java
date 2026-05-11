package com.sistinf.coursehub.repository;

import com.sistinf.coursehub.model.Course;

import javax.sql.DataSource;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class CourseRepository {
    private final DataSource dataSource;

    public CourseRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    /* TODO Step-by-step: SELECT corsi ordinati */
    public List<Course> findAllOrdered() { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: SELECT corsi attivi ordinati */
    public List<Course> findActiveOrdered() { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: SELECT corso per id */
    public Optional<Course> findById(Long id) { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: INSERT corso con chiave generata */
    public Course insert(String title, String category, int maxSeats, LocalDate createdAt, boolean active) { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: COUNT corsi */
    public long countAll() { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: COUNT corsi attivi */
    public long countActive() { throw new UnsupportedOperationException("TODO"); }
}
