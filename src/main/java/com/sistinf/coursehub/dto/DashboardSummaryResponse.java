package com.sistinf.coursehub.dto;

public record DashboardSummaryResponse(
        long totalStudents,
        long activeStudents,
        long totalCourses,
        long activeCourses,
        long totalEnrollments,
        long activeEnrollments
) {
    /*
     * TODO Step-by-step
     * 1) Costruire questo DTO in DashboardController con i count dei service.
     */
}
