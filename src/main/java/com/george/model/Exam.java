package com.george.model;

public class Exam {
    private int id;
    private Subject subject;
    private String date;
    private Grade grade;

    public Exam(int id, Subject subject, String date, Grade grade) {
        this.id = id;
        this.subject = subject;
        this.date = date;
        this.grade = grade;
    }

    public String getDate() {
        return date;
    }

    public int getId() {
        return id;
    }

    public Subject getSubject() {
        return subject;
    }

    public Grade getGrade() {
        return grade;
    }
}
