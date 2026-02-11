package com.george.dao;

import com.george.model.Exam;
import com.george.model.Grade;
import com.george.model.Subject;

public interface ExamDao {
    public void save(Exam exam, Subject subject, Grade grade);

    public int getSubjectByDate(String date);

    public int count();

    public java.util.List<Exam> findByGrade(int gradeId);

    public java.util.List<Exam> findBySubject(int subjectId);
}
