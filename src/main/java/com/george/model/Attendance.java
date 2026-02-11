package com.george.model;

public class Attendance {
    private int id;
    private Student student;
    private String date;
    private boolean present;

    public Attendance(int id, Student student, String date, boolean present) {
        this.id = id;
        this.student = student;
        this.date = date;
        this.present = present;
    }

    public void setPresent(boolean present) {
        this.present = present;
    }

    public String getDate() {
        return date;
    }

    public boolean getPresent() {
        return present;
    }

    public Student getStudent() {
        return student;
    }

    public int getId() {
        return id;
    }
}
