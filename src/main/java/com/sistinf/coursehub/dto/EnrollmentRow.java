package com.sistinf.coursehub.dto;

import java.time.LocalDateTime;

public record EnrollmentRow(
        Long enrollmentId,
        Long studentId,
        String studentName,
        Long courseId,
        String courseTitle,
        String status,
        LocalDateTime enrolledAt
) {
    /*
     * TODO Step-by-step
     * 1) Popolare questo DTO nelle query join delle iscrizioni.
     */
}
