package com.sistinf.coursehub.repository;

import com.sistinf.coursehub.dto.EnrollmentRow;
import com.sistinf.coursehub.model.Enrollment;

import javax.sql.DataSource;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class EnrollmentRepository {
    private final DataSource dataSource;

    public EnrollmentRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    /* TODO Step-by-step: verifica duplicato student+course */
    public boolean existsByStudentIdAndCourseId(Long studentId, Long courseId) { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: count iscrizioni ACTIVE per corso */
    public long countByCourseIdAndStatus(Long courseId, String status) { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: INSERT enrollment */
    public Enrollment insert(Long studentId, Long courseId, LocalDateTime enrolledAt, String status) { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: find enrollment by id */
    public Optional<Enrollment> findById(Long id) { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: update status enrollment */
    public Enrollment updateStatus(Long id, String newStatus) { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: query JOIN per tabella frontend */
    public List<EnrollmentRow> findAllRows() { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: query JOIN filtrata per studente */
    public List<EnrollmentRow> findByStudentIdRows(Long studentId) { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: query JOIN filtrata per corso */
    public List<EnrollmentRow> findByCourseIdRows(Long courseId) { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: COUNT iscrizioni */
    public long countAll() { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: COUNT iscrizioni ACTIVE */
    public long countActive() { throw new UnsupportedOperationException("TODO"); }
}
