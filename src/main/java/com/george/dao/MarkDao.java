package com.george.dao;

import com.george.model.Exam;
import com.george.model.Mark;
import com.george.model.Student;
import com.george.model.Subject;

public interface MarkDao {
    public void save(Mark mark);

    public void changeObtainedMark(double mark, int studentId, int examId);

    public Mark getMark(Student student, Exam exam);

    public java.util.List<Mark> getMarksByExam(int examId);
}
