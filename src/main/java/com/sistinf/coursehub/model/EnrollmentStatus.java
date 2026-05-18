package com.sistinf.coursehub.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum EnrollmentStatus {

    ACTIVE,
    CANCELLED;

    @JsonValue
    @Override
    public String toString() {
        return name().toLowerCase();
    }

    @JsonCreator
    public static EnrollmentStatus fromJson(String value) {
        if (value == null) return null;
        String v = value.trim().toLowerCase();
        switch (v) {
            case "active": return ACTIVE;
            case "cancelled":
            case "canceled": return CANCELLED;
            default:
                try {
                    return EnrollmentStatus.valueOf(value.toUpperCase());
                } catch (IllegalArgumentException e) {
                    throw new IllegalArgumentException("Status sconosciuto: " + value);
                }
        }
    }


}
