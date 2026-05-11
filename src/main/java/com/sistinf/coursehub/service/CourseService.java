package com.sistinf.coursehub.service;

import com.sistinf.coursehub.dto.CourseRequest;
import com.sistinf.coursehub.model.Course;
import com.sistinf.coursehub.repository.CourseRepository;

import java.util.List;

public class CourseService {
    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    /* TODO Step-by-step: recuperare tutti i corsi ordinati */
    public List<Course> getAll() { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: recuperare solo corsi attivi */
    public List<Course> getActive() { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: validare request e creare corso */
    public Course create(CourseRequest request) { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: trovare corso per id o lanciare 404 */
    public Course findById(Long id) { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: count totale corsi */
    public long countAll() { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: count corsi attivi */
    public long countActive() { throw new UnsupportedOperationException("TODO"); }
}
