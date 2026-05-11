package com.sistinf.coursehub.model;

import java.time.LocalDate;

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
    public LocalDate enrollmentDate;
    public boolean active;
}
