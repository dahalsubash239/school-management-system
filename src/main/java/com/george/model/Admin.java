package com.george.model;

public class Admin extends User {
    public Admin(int id, String firstName, String middleName, String lastName, String email, String gender,
            String phoneNumber, String password, String role, String active) {
        super(id, firstName, middleName, lastName, email, gender, phoneNumber, password, role, active);
    }
}
