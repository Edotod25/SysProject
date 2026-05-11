package com.sistinf.coursehub.model;

import java.time.LocalDateTime;

public class Enrollment {
    /*
     * TODO Step-by-step
     * 1) Aggiungere costruttori utili (vuoto + completo).
     * 2) Aggiungere getter/setter.
     * 3) Valutare enum per status (ACTIVE/CANCELLED).
     */
    public Long id;
    public Long studentId;
    public Long courseId;
    public LocalDateTime enrolledAt;
    public String status;
}
