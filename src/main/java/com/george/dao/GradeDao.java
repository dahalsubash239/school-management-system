package com.george.dao;

import com.george.model.Grade;

import java.util.ArrayList;

public interface GradeDao {
    public void save(Grade grade);

    public void setRoom(int roomNumber, Grade grade);

    public Grade getGradeByClassAndSection(int gradeNumber, String section);

    public ArrayList<Grade> findAll();

    public int count();
}
