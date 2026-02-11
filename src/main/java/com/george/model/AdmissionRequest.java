package com.george.model;

public class AdmissionRequest {
    private int id;
    private String firstName;
    private String middleName;
    private String lastName;
    private String dob;
    private String gender;
    private int classApplied;
    private String previousSchool;
    private String passedClass;
    private String parentName;
    private String mobile;
    private String email;
    private String address;
    private String status;
    public AdmissionRequest(int id,String firstName,String middleName,String lastName,String dob,String gender,int classApplied,String previousSchool,String passedClass,String parentName,String mobile,String email,String address,String status){
        this.id = id;
        this.firstName =firstName;
        this.middleName = (middleName == null || middleName.trim().isEmpty()) ? "N/A" : middleName;
        this.lastName = lastName;
        this.dob = dob;
        this.gender = gender;
        this.classApplied = classApplied;
        this.previousSchool = (previousSchool == null || previousSchool.trim().isEmpty()) ? "N/A" : previousSchool;
        this.passedClass = (passedClass == null || passedClass.trim().isEmpty()) ? "N/A" : passedClass;
        this.parentName = (parentName == null || parentName.trim().isEmpty()) ? "N/A" : parentName;
        this.mobile = mobile;
        this.email = email;
        this.address = (address == null || address.trim().isEmpty()) ? "N/A" : address;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }
    public String getMiddleName(){
        return middleName;
    }

    public String getAddress() {
        return address;
    }

    public int getClassApplied() {
        return classApplied;
    }

    public String getDob() {
        return dob;
    }

    public String getGender() {
        return gender;
    }

    public String getEmail() {
        return email;
    }

    public String getLastName() {
        return lastName;
    }

    public String getMobile() {
        return mobile;
    }

    public String getParentName() {
        return parentName;
    }

    public String getPassedClass() {
        return passedClass;
    }

    public String getPreviousSchool() {
        return previousSchool;
    }
    public String getStatus(){
        return status;
    }
    public void setStatus(String status){
        this.status = status;
    }

}
