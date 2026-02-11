package com.george.model;
public class Mark {
    private Student student;
    private Exam exam;
    private double obtainedMarks;
    public Mark(Student student,Exam exam, double obtainedMarks){
        this.student = student;
        this.exam = exam;
        this.obtainedMarks = obtainedMarks;
    }
    public double getObtainedMarks(){
        return obtainedMarks;
    }
    public void setObtainedMarks(double obtainedMarks){
        this.obtainedMarks =obtainedMarks;
    }
    public Student getStudent(){
        return student;
    }
    public Subject getSubject(){
        return getExam().getSubject();
    }
    public Exam getExam(){
        return exam;
    }
    public double getMark(){
        return obtainedMarks;
    }
}
