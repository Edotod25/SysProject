package com.sistinf.coursehub.dto;

public class StudentRequest {

    public String fullName;
    public String email;

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        if (fullName == null || fullName.isEmpty()) { throw new IllegalArgumentException("Il nome non può essere vuoto"); }
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || email.isEmpty()) { throw new IllegalArgumentException("L'email non può essere vuota"); }
        if (!email.contains("@")) {
            throw new IllegalArgumentException("L'email non è valida");
        } else if (!email.split("@")[1].contains(".")) {
            throw new IllegalArgumentException("L'email non è valida");
        }

        this.email = email;
    }
}
