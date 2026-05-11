package com.sistinf.coursehub.controller;

import com.sistinf.coursehub.dto.CourseRequest;
import com.sistinf.coursehub.model.Course;
import com.sistinf.coursehub.service.CourseService;

import java.util.List;

public class CourseController {
    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    /* TODO Step-by-step: GET /api/courses */
    public List<Course> all() { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: GET /api/courses/active */
    public List<Course> active() { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: GET /api/courses/{id} */
    public Course byId(Long id) { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: POST /api/courses */
    public Course create(CourseRequest request) { throw new UnsupportedOperationException("TODO"); }
}
