package com.george.dao.impl;

import com.george.dao.SubjectDao;
import com.george.model.Subject;
import com.george.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SubjectDaoImpl implements SubjectDao {
    public void save(Subject subject) {
        String sql = "insert into subjects(subject_name,fullmarks,passmarks,subject_code) values(?,?,?,?)";

        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            String name = subject.getName();
            int fullMarks = subject.getFullMarks();
            int passMarks = subject.getPassMarks();
            String subjectCode = subject.getSubjectCode();
            ps.setString(1, name);
            ps.setInt(2, fullMarks);
            ps.setInt(3, passMarks);
            ps.setString(4, subjectCode);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void update(Subject subject) {
        String sql = "update subjects set subject_name=?, fullmarks=?, passmarks=?, subject_code=? where id=?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, subject.getName());
            ps.setInt(2, subject.getFullMarks());
            ps.setInt(3, subject.getPassMarks());
            ps.setString(4, subject.getSubjectCode());
            ps.setInt(5, subject.getSubjectId());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void delete(int id) {
        String sql = "delete from subjects where id=?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Subject findById(int id) {
        String sql = "select * from subjects where id=?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Subject(
                        rs.getInt("id"),
                        rs.getString("subject_name"),
                        rs.getInt("fullmarks"),
                        rs.getInt("passmarks"),
                        rs.getString("subject_code"));
            }
            return null;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<Subject> findAll() {
        List<Subject> subjects = new ArrayList<>();
        String sql = "select * from subjects";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                subjects.add(new Subject(
                        rs.getInt("id"),
                        rs.getString("subject_name"),
                        rs.getInt("fullmarks"),
                        rs.getInt("passmarks"),
                        rs.getString("subject_code")));
            }
            return subjects;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void changeSubjectName(String name, Subject subject) {
        String sql = "update subjects set subject_name = ? where id = ?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            int id = subject.getSubjectId();
            ps.setString(1, name);
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void changeFullMarks(int marks, Subject subject) {
        String sql = "update subjects set fullmarks = ? where id = ?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            int id = subject.getSubjectId();
            ps.setInt(1, marks);
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void changePassMarks(int mark, Subject subject) {
        String sql = "update subjects set passmarks = ? where id = ?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            int id = subject.getSubjectId();
            ps.setInt(1, mark);
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int count() {
        String sql = "SELECT COUNT(*) FROM subjects";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
            return 0;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
