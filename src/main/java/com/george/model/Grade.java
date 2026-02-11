package com.george.model;

public class Grade{
    private int gradeId;
    private int gradeNumber;
    private int room;
    private String section;
    public Grade(int gradeId,int gradeNumber,int room,String section){
        this.gradeId = gradeId;
        this.gradeNumber = gradeNumber;
        this.room = room;
        this.section = section;
    }
    public int getId(){
        return gradeId;
    }
    public int getRoom(){
        return room;
    }
    public String getSection(){
        return section;
    }
    public int getGradeNumber(){return gradeNumber;}
}
