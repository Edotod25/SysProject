package com.sistinf.coursehub.model;

import java.time.LocalDate;

public class Course {
    /*
     * TODO Step-by-step
     * 1) Aggiungere costruttori utili (vuoto + completo).
     * 2) Aggiungere getter/setter.
     * 3) Validare maxSeats > 0 lato service.
     */
    public Long id;
    public String title;
    public String category;
    public int maxSeats;
    public LocalDate createdAt;
    public boolean active;
}
