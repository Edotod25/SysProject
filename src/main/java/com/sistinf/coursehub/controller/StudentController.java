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
    public List<Student> all() {

        return studentService.getAll();

    }

    /* TODO Step-by-step: GET /api/students/active */
    public List<Student> active() {

        return studentService.getActive();

    }

    /* TODO Step-by-step: GET /api/students/{id} */
    public Student byId(Long id) {

        return studentService.findById(id);

    }

    /* TODO Step-by-step: POST /api/students */
    public Student create(StudentRequest request) {

        return studentService.create(request);

    }

    /* TODO Step-by-step: PATCH /api/students/{id}/disable */
    public Student disable(Long id) {

        return studentService.disable(id);

    }
}
