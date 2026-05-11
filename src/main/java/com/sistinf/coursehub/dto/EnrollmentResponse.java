package com.sistinf.coursehub.dto;

public record EnrollmentResponse(Long enrollmentId, Long studentId, Long courseId, String status) {
    /*
     * TODO Step-by-step
     * 1) Usare questo DTO come output per POST/CANCEL enrollment.
     */
}
