package com.sistinf.coursehub.service;

import com.sistinf.coursehub.dto.EnrollmentRequest;
import com.sistinf.coursehub.dto.EnrollmentResponse;
import com.sistinf.coursehub.dto.EnrollmentRow;
import com.sistinf.coursehub.exception.ApiException;
import com.sistinf.coursehub.exception.ResourceNotFoundException;
import com.sistinf.coursehub.model.Course;
import com.sistinf.coursehub.model.Enrollment;
import com.sistinf.coursehub.model.EnrollmentStatus;
import com.sistinf.coursehub.model.Student;
import com.sistinf.coursehub.repository.EnrollmentRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;
    private final StudentService studentService;
    private final CourseService courseService;

    public EnrollmentService(EnrollmentRepository enrollmentRepository, StudentService studentService, CourseService courseService) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentService = studentService;
        this.courseService = courseService;
    }

    public EnrollmentResponse enroll(EnrollmentRequest request) {

        if (request.getStudentId() == null || request.getStudentId() <= 0) {
            throw new ApiException(400, "BAD_REQUEST", "Errore inserimento student_id");
        }
        if (request.getCourseId() == null || request.getCourseId() <= 0) {
            throw new ApiException(400, "BAD_REQUEST", "Errore inserimento course_id");
        }

        Student student = studentService.findById(request.getStudentId());
        Course course = courseService.findById(request.getCourseId());

         if (!student.isActive()) {
            throw new ApiException(400, "BAD_REQUEST", "Studente non attivo");
        }
        if (!course.isActive()) {
            throw new ApiException(400, "BAD_REQUEST", "Corso non attivo");
        }

        if (enrollmentRepository.existsByStudentIdAndCourseId(request.getStudentId(), request.getCourseId())) {
            throw new ApiException(400, "BAD_REQUEST", "Errore inserimento enrollment");
        }

        long activeEnrollments = enrollmentRepository.countByCourseIdAndStatus(request.getCourseId(), "active");
        if (activeEnrollments >= course.getMaxSeats()) {
            throw new ApiException(400, "BAD_REQUEST", "Posti esauriti");
        }

        Enrollment enrollment = enrollmentRepository.insert(request.getStudentId(), request.getCourseId(), LocalDateTime.now(), EnrollmentStatus.ACTIVE.name().toLowerCase());

        return new EnrollmentResponse(enrollment.getId(), enrollment.getStudentId(), enrollment.getCourseId(), enrollment.getStatus().toString());
    }

    /* TODO Step-by-step: cambiare status a CANCELLED */
    public EnrollmentResponse cancel(Long enrollmentId) {

        Optional<Enrollment> enrollment = enrollmentRepository.findById(enrollmentId);

        if (enrollment.isEmpty()) {
            throw new ResourceNotFoundException("Enrollment non trovato: " + enrollmentId);
        }

        if (enrollment.get().getStatus() == EnrollmentStatus.CANCELLED) {
            throw new ApiException(400, "BAD_REQUEST", "Errore inserimento enrollment");
        }

        Enrollment cancelledEnrollment = enrollmentRepository.updateStatus(
                enrollmentId,
                EnrollmentStatus.CANCELLED.name()
        );

        return new EnrollmentResponse(
                cancelledEnrollment.getId(),
                cancelledEnrollment.getStudentId(),
                cancelledEnrollment.getCourseId(),
                cancelledEnrollment.getStatus().toString()
        );
    }

    /* TODO Step-by-step: cambiare status a CANCELLED con student_ID*/
    public void cancelByStudentId(Long studentId) {

        List<Enrollment> enrollment = enrollmentRepository.findByStudentId(studentId);

        if (enrollment.isEmpty()) {
            return;
        }

        enrollment.forEach(e -> {enrollmentRepository.updateStatus(e.getId(), EnrollmentStatus.CANCELLED.name());});
    }

    /* TODO Step-by-step: elenco completo joinato */
    public List<EnrollmentRow> getAllRows() {

        return enrollmentRepository.findAllRows();

    }

    /* TODO Step-by-step: elenco filtrato per studente */
    public List<EnrollmentRow> getByStudentId(Long studentId) {

        return enrollmentRepository.findByStudentIdRows(studentId);

    }

    /* TODO Step-by-step: elenco filtrato per corso */
    public List<EnrollmentRow> getByCourseId(Long courseId) {

        return enrollmentRepository.findByCourseIdRows(courseId);

    }

    /* TODO Step-by-step: count totale iscrizioni */
    public long countAll() {

        return enrollmentRepository.countAll();

    }

    /* TODO Step-by-step: count iscrizioni ACTIVE */
    public long countActive() {

        return enrollmentRepository.countActive();

    }
}
