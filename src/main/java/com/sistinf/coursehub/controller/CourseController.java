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
    public List<Course> all() {

        return courseService.getAll();

    }

    /* TODO Step-by-step: GET /api/courses/active */
    public List<Course> active() {

        return courseService.getActive();

    }

    /* TODO Step-by-step: GET /api/courses/{id} */
    public Course byId(Long id) {

        return courseService.findById(id);

    }

    /* TODO Step-by-step: POST /api/courses */
    public Course create(CourseRequest request) {

        return  courseService.create(request);

    }
}
