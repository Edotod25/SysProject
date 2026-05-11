package com.sistinf.coursehub.controller;

import com.sistinf.coursehub.dto.EnrollmentRequest;
import com.sistinf.coursehub.dto.EnrollmentResponse;
import com.sistinf.coursehub.dto.EnrollmentRow;
import com.sistinf.coursehub.service.EnrollmentService;

import java.util.List;

public class EnrollmentController {
    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    /* TODO Step-by-step: GET /api/enrollments */
    public List<EnrollmentRow> all() { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: GET /api/enrollments/student/{id} */
    public List<EnrollmentRow> byStudent(Long studentId) { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: GET /api/enrollments/course/{id} */
    public List<EnrollmentRow> byCourse(Long courseId) { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: POST /api/enrollments */
    public EnrollmentResponse enroll(EnrollmentRequest request) { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: PATCH /api/enrollments/{id}/cancel */
    public EnrollmentResponse cancel(Long id) { throw new UnsupportedOperationException("TODO"); }
}
