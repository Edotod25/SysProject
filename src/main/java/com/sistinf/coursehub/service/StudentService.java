package com.sistinf.coursehub.service;

import com.sistinf.coursehub.dto.StudentRequest;
import com.sistinf.coursehub.model.Student;
import com.sistinf.coursehub.repository.StudentRepository;

import java.util.List;

public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    /* TODO Step-by-step: recuperare tutti gli studenti ordinati */
    public List<Student> getAll() { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: recuperare solo studenti attivi */
    public List<Student> getActive() { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: validare request e creare studente */
    public Student create(StudentRequest request) { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: trovare studente per id o lanciare 404 */
    public Student findById(Long id) { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: disattivare studente */
    public Student disable(Long id) { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: count totale */
    public long countAll() { throw new UnsupportedOperationException("TODO"); }

    /* TODO Step-by-step: count attivi */
    public long countActive() { throw new UnsupportedOperationException("TODO"); }
}
