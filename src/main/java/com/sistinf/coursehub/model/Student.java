package com.sistinf.coursehub.model;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;
import java.util.Objects;

public class Student {

    /*
     * TODO Step-by-step
     * 1) Aggiungere costruttori utili (vuoto + completo).
     * 2) Aggiungere getter/setter.
     * 3) Verificare serializzazione JSON.
     */

    public Long id;
    public String fullName;
    public String email;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    public LocalDate enrollmentDate;
    public boolean active;

    public Student(Long id, String fullName, String email, LocalDate enrollmentDate, boolean active) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.enrollmentDate = enrollmentDate;
        this.active = active;
    }

    public Student() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }

    public void setEnrollmentDate(LocalDate enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", fullName='" + fullName + '\'' +
                ", email='" + email + '\'' +
                ", enrollmentDate=" + enrollmentDate +
                ", active=" + active +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return active == student.active && Objects.equals(id, student.id) && Objects.equals(fullName, student.fullName) && Objects.equals(email, student.email) && Objects.equals(enrollmentDate, student.enrollmentDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, fullName, email, enrollmentDate, active);
    }

}
