package com.sistinf.coursehub.service;

import com.sistinf.coursehub.dto.StudentRequest;
import com.sistinf.coursehub.exception.ApiException;
import com.sistinf.coursehub.model.Student;
import com.sistinf.coursehub.repository.StudentRepository;

import java.time.LocalDate;
import java.util.List;

public class StudentService {
    private final StudentRepository studentRepository;
    private EnrollmentService enrollmentService;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public void setEnrollment(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    /* TODO Step-by-step: recuperare tutti gli studenti ordinati */
    public List<Student> getAll() {
        return studentRepository.findAllOrdered();
    }

    /* TODO Step-by-step: recuperare solo studenti attivi */
    public List<Student> getActive() {
        return studentRepository.findActiveOrdered();
    }

    /* TODO Step-by-step: validare request e creare studente */
    public Student create(StudentRequest request) {

        try {
            if (request.fullName == null || request.fullName.isEmpty()) {
                throw new ApiException(400, "BAD_REQUEST", "fullName è obbligatorio");
            }
            if (request.email == null || request.email.isEmpty()) {
                throw new ApiException(400, "BAD_REQUEST", "email è obbligatoria");
            }

            String email = request.email;
            if (!email.contains("@")) {
                throw new ApiException(400, "BAD_REQUEST", "email non valida");
            } else if (!email.split("@")[1].contains(".")) {
                throw new ApiException(400, "BAD_REQUEST", "email non valida");
            }

        } catch (IllegalArgumentException e) {
            throw new ApiException(400, "BAD_REQUEST", e.getMessage());
        }

        return studentRepository.insert(request.fullName.trim(), request.email.trim(), LocalDate.now(), true);
    }

    /* TODO Step-by-step: trovare studente per id o lanciare 404 */
    public Student findById(Long id) {
        if (!studentRepository.findById(id).isPresent()) {
            throw new ApiException(404, "NOT_FOUND", "Studente con id " + id + " non trovato");
        }
        return studentRepository.findById(id).get();
    }

    /* TODO Step-by-step: disattivare studente */
    public Student disable(Long id) {

        enrollmentService.cancelByStudentId(id);
        return studentRepository.updateActive(id, false);

    }

    /* TODO Step-by-step: count totale */
    public long countAll() {

        return studentRepository.countAll();

    }

    /* TODO Step-by-step: count attivi */
    public long countActive() {

        return studentRepository.countActive();

    }
}
