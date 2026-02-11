package com.george.dao;

import com.george.model.Grade;
import com.george.model.Student;

import java.util.List;

public interface StudentDao {
   public void save(Student student);

   public List<Student> findStudentByName(String firstName);

   public List<Student> searchStudents(String keyword);

   public List<Student> findAll();

   public Student findStudentById(int id);

   public void updateGrade(Student student, Grade grade);

   public void setActive(Student student);

   public void setInactive(Student student);

   public boolean deleteById(int id);

   public int count();
}
