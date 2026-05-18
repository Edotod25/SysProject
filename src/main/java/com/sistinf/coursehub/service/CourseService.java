package com.sistinf.coursehub.service;

import com.sistinf.coursehub.dto.CourseRequest;
import com.sistinf.coursehub.exception.ApiException;
import com.sistinf.coursehub.model.Course;
import com.sistinf.coursehub.repository.CourseRepository;

import java.time.LocalDate;
import java.util.List;

public class CourseService {
    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    /* TODO Step-by-step: recuperare tutti i corsi ordinati */
    public List<Course> getAll() {

        return courseRepository.findAllOrdered();

    }

    /* TODO Step-by-step: recuperare solo corsi attivi */
    public List<Course> getActive() {

        return courseRepository.findActiveOrdered();

    }

    /* TODO Step-by-step: validare request e creare corso */
    public Course create(CourseRequest request) {

        try {
            if (request.title == null || request.title.isEmpty()) {
                throw new ApiException(400, "BAD_REQUEST", "title è obbligatorio");
            }
            if (request.category == null || request.category.isEmpty()) {
                throw new ApiException(400, "BAD_REQUEST", "category è obbligatoria");
            }
            if (request.maxSeats < 1) {
                throw new ApiException(400, "BAD_REQUEST", "maxSeats deve essere >= 1");
            }

        } catch (IllegalArgumentException e) {
            throw new ApiException(400, "BAD_REQUEST", e.getMessage());
        }

        return courseRepository.insert(request.title, request.category, request.maxSeats, LocalDate.now(), true);


    }

    /* TODO Step-by-step: trovare corso per id o lanciare 404 */
    public Course findById(Long id) {

        if (!courseRepository.findById(id).isPresent()) {
            throw new ApiException(404, "NOT_FOUND", "Corso con id " + id + " non trovato");
        }
        return courseRepository.findById(id).get();

    }

    /* TODO Step-by-step: count totale corsi */
    public long countAll() {

        return courseRepository.countAll();

    }

    /* TODO Step-by-step: count corsi attivi */
    public long countActive() {

        return courseRepository.countActive();

    }
}
