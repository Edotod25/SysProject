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
    public List<EnrollmentRow> all() {

        return enrollmentService.getAllRows();

    }

    /* TODO Step-by-step: GET /api/enrollments/student/{id} */
    public List<EnrollmentRow> byStudent(Long studentId) {

        return enrollmentService.getByStudentId(studentId);

    }

    /* TODO Step-by-step: GET /api/enrollments/course/{id} */
    public List<EnrollmentRow> byCourse(Long courseId) {

        return enrollmentService.getByCourseId(courseId);

    }

    /* TODO Step-by-step: POST /api/enrollments */
    public EnrollmentResponse enroll(EnrollmentRequest request) {

        return enrollmentService.enroll(request);

    }

    /* TODO Step-by-step: PATCH /api/enrollments/{id}/cancel */
    public EnrollmentResponse cancel(Long id) {

        return enrollmentService.cancel(id);

    }
}
