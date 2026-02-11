package com.george.model;

public class Teacher extends User {
    private Subject subject;
    private String qualification;

    public Teacher(Subject subject, String qualification, int id, String firstName, String middleName, String lastName,
            String email, String gender, String phoneNumber, String password, String role, String active) {
        super(id, firstName, middleName, lastName, email, gender, phoneNumber, password, role, active);
        this.subject = subject;
        this.qualification = qualification;
    }

    public Subject getSubject() {
        return subject;
    }

    public String getQualification() {
        return qualification;
    }
}
