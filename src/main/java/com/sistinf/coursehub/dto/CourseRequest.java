package com.sistinf.coursehub.dto;

public class CourseRequest {
    /*
     * TODO Step-by-step
     * 1) Aggiungere getter/setter.
     * 2) Validare title/category.
     * 3) Validare maxSeats >= 1.
     */
    public String title;
    public String category;
    public int maxSeats;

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
        if (maxSeats < 1) {
            throw new IllegalArgumentException("maxSeats deve essere almeno 1");
        }

        this.maxSeats = maxSeats;
    }
}
