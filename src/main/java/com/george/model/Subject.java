package com.george.model;

public class Subject {
    private int subjectId;
    private String name;
    private int fullMarks;
    private int passMarks;
    private String subjectCode;
    public Subject(int subjectId, String name,int fullMarks, int passMarks,String subjectCode){
        this.subjectId = subjectId;
        this.name = name;
        this.fullMarks = fullMarks;
        this.passMarks = passMarks;
        this.subjectCode=subjectCode;
    }

    public int getSubjectId() {
        return subjectId;
    }

    public int getFullMarks() {
        return fullMarks;
    }

    public int getPassMarks() {
        return passMarks;
    }
    public String getName(){
        return name;
    }

    public String getSubjectCode() {
        return subjectCode;
    }

    public void setName(String name){
        this.name = name;
    }
    public void setFullMarks(int fullMarks){
        this.fullMarks = fullMarks;
    }
    public void setPassMarks(int passMarks){
        this.passMarks = passMarks;
    }
}
