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

    public Course() {}

    public Course(Long id, String title, String category, int maxSeats, LocalDate createdAt, boolean active) {
        this.id = id;
        this.title = title;
        this.category = category;
        setMaxSeats(maxSeats);
        this.createdAt = createdAt;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getMaxSeats() {
        return maxSeats;
    }

    public void setMaxSeats(int maxSeats) {

        if (maxSeats <= 0) {
            throw new IllegalArgumentException("maxSeats deve essere > 0");
        }

        this.maxSeats = maxSeats;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
