package com.sistinf.coursehub.dto;

import com.sistinf.coursehub.exception.ApiException;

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
            throw new ApiException(400, "BAD_REQUEST", "email non valida");
        } else if (!email.split("@")[1].contains(".")) {
            throw new ApiException(400, "BAD_REQUEST", "email non valida");
        }

        this.email = email;
    }
}
