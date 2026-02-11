package com.george.model;

public class Assignment {
    private int id;
    private String title;
    private String description;
    private String deadline;
    private Grade grade;
    private Subject subject;

    public Assignment(int id, String title, String description, String deadline, Grade grade, Subject subject) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.deadline = deadline;
        this.grade = grade;
        this.subject = subject;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDeadline() {
        return deadline;
    }

    public void setDeadline(String deadline) {
        this.deadline = deadline;
    }

    public Grade getGrade() {
        return grade;
    }

    public void setGrade(Grade grade) {
        this.grade = grade;
    }

    public Subject getSubject() {
        return subject;
    }

    public void setSubject(Subject subject) {
        this.subject = subject;
    }
}
