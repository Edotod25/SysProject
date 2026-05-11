package com.sistinf.coursehub.service;

import com.sistinf.coursehub.dto.EnrollmentRequest;
import com.sistinf.coursehub.dto.EnrollmentResponse;
import com.sistinf.coursehub.dto.EnrollmentRow;
import com.sistinf.coursehub.repository.EnrollmentRepository;

import java.util.List;

public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;
    private final StudentService studentService;
    private final CourseService courseService;

    public EnrollmentService(EnrollmentRepository enrollmentRepository, StudentService studentService, CourseService courseService) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentService = studentService;
        this.courseService = courseService;
    }

    /*
     * TODO Step-by-step
     * 1) Validare payload (studentId/courseId).
     * 2) Recuperare studente e corso.
     * 3) Verificare entrambi attivi.
     * 4) Bloccare duplicati student+course.
     * 5) Bloccare posti esauriti.
     * 6) Inserire enrollment ACTIVE.
     * 7) Restituire EnrollmentResponse.
     */
    public EnrollmentResponse enroll(EnrollmentRequest request) { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: cambiare status a CANCELLED */
    public EnrollmentResponse cancel(Long enrollmentId) { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: elenco completo joinato */
    public List<EnrollmentRow> getAllRows() { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: elenco filtrato per studente */
    public List<EnrollmentRow> getByStudentId(Long studentId) { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: elenco filtrato per corso */
    public List<EnrollmentRow> getByCourseId(Long courseId) { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: count totale iscrizioni */
    public long countAll() { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: count iscrizioni ACTIVE */
    public long countActive() { throw new UnsupportedOperationException("TODO"); }
}
