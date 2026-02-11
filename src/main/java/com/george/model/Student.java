package com.george.model;

public class Student extends User {
    private House house;
    private Grade grade;

    public Student(House h, Grade g, int id, String firstName, String middleName, String lastName, String email,
            String gender, String phoneNumber, String password, String role, String active) {
        super(id, firstName, middleName, lastName, email, gender, phoneNumber, password, role, active);
        house = h;
        grade = g;

    }

    public House getHouse() {
        return house;
    }

    public Grade getGrade() {
        return grade;
    }

    public void setHouse(House h) {
        house = h;
    }

    public void setGrade(Grade g) {
        grade = g;
    }
}
