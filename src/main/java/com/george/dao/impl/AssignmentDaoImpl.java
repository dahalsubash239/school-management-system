package com.george.dao.impl;

import com.george.dao.AssignmentDao;
import com.george.model.Assignment;
import com.george.model.Grade;
import com.george.model.Subject;
import com.george.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AssignmentDaoImpl implements AssignmentDao {

    @Override
    public void save(Assignment assignment) {
        String sql = "INSERT INTO assignments(title, description, deadline, grade_id, subject_id) VALUES(?, ?, ?, ?, ?)";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, assignment.getTitle());
            ps.setString(2, assignment.getDescription());
            ps.setString(3, assignment.getDeadline());
            ps.setInt(4, assignment.getGrade().getId());
            ps.setInt(5, assignment.getSubject().getSubjectId());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("Error saving assignment", e);
        }
    }

    @Override
    public List<Assignment> findAll() {
        String sql = "SELECT a.id, a.title, a.description, a.deadline, " +
                "g.id as grade_id, g.grade, g.room_no, g.section, " +
                "s.id as subject_id, s.subject_name, s.fullmarks, s.passmarks, s.subject_code " +
                "FROM assignments a " +
                "JOIN grades g ON a.grade_id = g.id " +
                "JOIN subjects s ON a.subject_id = s.id";
        List<Assignment> assignments = new ArrayList<>();
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Grade grade = new Grade(
                        rs.getInt("grade_id"),
                        rs.getInt("grade"),
                        rs.getInt("room_no"),
                        rs.getString("section"));

                Subject subject = new Subject(
                        rs.getInt("subject_id"),
                        rs.getString("subject_name"),
                        rs.getInt("fullmarks"),
                        rs.getInt("passmarks"),
                        rs.getString("subject_code"));

                Assignment assignment = new Assignment(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("description"),
                        rs.getString("deadline"),
                        grade,
                        subject);
                assignments.add(assignment);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error finding assignments", e);
        }
        return assignments;
    }

    @Override
    public List<Assignment> findByGrade(int gradeId) {
        String sql = "SELECT a.id, a.title, a.description, a.deadline, " +
                "g.id as grade_id, g.grade, g.room_no, g.section, " +
                "s.id as subject_id, s.subject_name, s.fullmarks, s.passmarks, s.subject_code " +
                "FROM assignments a " +
                "JOIN grades g ON a.grade_id = g.id " +
                "JOIN subjects s ON a.subject_id = s.id " +
                "WHERE a.grade_id = ?";
        List<Assignment> assignments = new ArrayList<>();
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, gradeId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Grade grade = new Grade(
                        rs.getInt("grade_id"),
                        rs.getInt("grade"),
                        rs.getInt("room_no"),
                        rs.getString("section"));

                Subject subject = new Subject(
                        rs.getInt("subject_id"),
                        rs.getString("subject_name"),
                        rs.getInt("fullmarks"),
                        rs.getInt("passmarks"),
                        rs.getString("subject_code"));

                Assignment assignment = new Assignment(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("description"),
                        rs.getString("deadline"),
                        grade,
                        subject);
                assignments.add(assignment);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error finding assignments by grade", e);
        }
        return assignments;
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM assignments WHERE id = ?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            throw new RuntimeException("Error deleting assignment", e);
        }
    }

    @Override
    public List<Assignment> findBySubject(int subjectId) {
        List<Assignment> assignments = new ArrayList<>();
        String sql = "SELECT a.id, a.title, a.description, a.deadline, " +
                "g.id as grade_id, g.grade as grade_number, g.room_no, g.section, " +
                "s.id as subject_id, s.subject_name, s.fullmarks, s.passmarks, s.subject_code " +
                "FROM assignments a " +
                "JOIN grades g ON a.grade_id = g.id " +
                "JOIN subjects s ON a.subject_id = s.id " +
                "WHERE a.subject_id = ?";

        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, subjectId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Grade grade = new Grade(
                        rs.getInt("grade_id"),
                        rs.getInt("grade_number"),
                        rs.getInt("room_no"),
                        rs.getString("section"));

                Subject subject = new Subject(
                        rs.getInt("subject_id"),
                        rs.getString("subject_name"),
                        rs.getInt("fullmarks"),
                        rs.getInt("passmarks"),
                        rs.getString("subject_code"));

                Assignment assignment = new Assignment(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("description"),
                        rs.getString("deadline"),
                        grade,
                        subject);
                assignments.add(assignment);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error finding assignments by subject", e);
        }
        return assignments;
    }

    @Override
    public int count() {
        String sql = "SELECT COUNT(*) FROM assignments";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
            return 0;
        } catch (Exception e) {
            throw new RuntimeException("Error counting assignments", e);
        }
    }
}
