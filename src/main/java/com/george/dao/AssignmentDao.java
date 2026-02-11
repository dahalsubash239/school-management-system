package com.george.dao;

import com.george.model.Assignment;
import java.util.List;

public interface AssignmentDao {
    public void save(Assignment assignment);

    public List<Assignment> findAll();

    public List<Assignment> findByGrade(int gradeId);

    public List<Assignment> findBySubject(int subjectId);

    public boolean delete(int id);

    public int count();
}
