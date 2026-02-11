package com.george.dao;

import com.george.model.Attendance;
import com.george.model.Student;

import java.util.List;

public interface AttendanceDao {
    public void save(Attendance attendance);

    public void setPresent(int id, boolean present);

    public List<Attendance> findByStudent(int studentId);

    public List<Attendance> findByDateAndGrade(String date, int gradeId);
}
