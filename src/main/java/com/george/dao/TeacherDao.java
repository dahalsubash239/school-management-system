package com.george.dao;

import com.george.model.Teacher;
import com.george.model.Subject;

import java.util.List;

public interface TeacherDao {
    public void save(Teacher teacher);

    public Teacher findByPhone(String phoneNumber);

    public Teacher findById(int id);

    public List<Teacher> findTeacherByName(String firstName);

    public List<Teacher> findAll();

    public void changeSubject(Teacher teacher, Subject subject);

    public boolean deleteById(int id);

    public int count();
}
