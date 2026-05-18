package com.sistinf.coursehub.dto;

public class EnrollmentRequest {

    public Long studentId;
    public Long courseId;

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        if (studentId == null || studentId <= 0) {
            throw new IllegalArgumentException("Errore nell'inserimento di studentId");
        }
        this.studentId = studentId;
    }

    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long courseId) {
        if (courseId == null || courseId <= 0) {
            throw new IllegalArgumentException("Errore nell'inserimento di courseId");
        }
        this.courseId = courseId;
    }
}
