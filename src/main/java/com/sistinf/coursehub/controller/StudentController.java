package com.sistinf.coursehub.controller;

import com.sistinf.coursehub.dto.StudentRequest;
import com.sistinf.coursehub.model.Student;
import com.sistinf.coursehub.service.StudentService;

import java.util.List;

public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    /* TODO Step-by-step: GET /api/students */
    public List<Student> all() { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: GET /api/students/active */
    public List<Student> active() { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: GET /api/students/{id} */
    public Student byId(Long id) { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: POST /api/students */
    public Student create(StudentRequest request) { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: PATCH /api/students/{id}/disable */
    public Student disable(Long id) { throw new UnsupportedOperationException("TODO"); }
}
