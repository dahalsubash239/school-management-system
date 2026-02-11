package com.george.dao;

import com.george.model.Mark;
import com.george.model.Subject;

import java.util.List;

public interface SubjectDao {
    public void save(Subject subject);

    public void changeSubjectName(String name, Subject subject);

    public void changeFullMarks(int mark, Subject subject);

    public void changePassMarks(int mark, Subject subject);

    public int count();

    public List<Subject> findAll();
}
