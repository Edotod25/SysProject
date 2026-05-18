package com.sistinf.coursehub.controller;

import com.sistinf.coursehub.dto.DashboardSummaryResponse;
import com.sistinf.coursehub.service.CourseService;
import com.sistinf.coursehub.service.EnrollmentService;
import com.sistinf.coursehub.service.StudentService;

public class DashboardController {
    private final StudentService studentService;
    private final CourseService courseService;
    private final EnrollmentService enrollmentService;

    public DashboardController(StudentService studentService, CourseService courseService, EnrollmentService enrollmentService) {
        this.studentService = studentService;
        this.courseService = courseService;
        this.enrollmentService = enrollmentService;
    }

    /* TODO Step-by-step: GET /api/dashboard/summary con count dai service */
    public DashboardSummaryResponse summary() {

        return new DashboardSummaryResponse(
                studentService.countAll(),
                studentService.countActive(),
                courseService.countAll(),
                courseService.countActive(),
                enrollmentService.countAll(),
                enrollmentService.countActive()
                );

    }
}
