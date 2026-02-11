package com.george.dao.impl;

import com.george.dao.ExamDao;
import com.george.model.Exam;
import com.george.model.Subject;
import com.george.util.DBUtil;
import com.george.model.Grade;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ExamDaoImpl implements ExamDao {
    public void save(Exam exam, Subject subject, Grade grade) {
        String sql = "insert into exam(subject_id,date,grade_id) value(?,?,?)";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, subject.getSubjectId());
            ps.setString(2, exam.getDate());
            ps.setInt(3, grade.getId());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public int getSubjectByDate(String date) {
        String sql = "select * from exam where date = ?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, date);
            ResultSet rs = ps.getResultSet();
            int subjectId = rs.getInt(2);
            return subjectId;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<Exam> findAll() {
        String sql = "SELECT e.id, e.date, e.subject_id, e.grade_id, " +
                "s.subject_name, s.fullmarks, s.passmarks, s.subject_code, " +
                "g.grade, g.room_no, g.section " +
                "FROM exam e " +
                "JOIN subjects s ON e.subject_id = s.id " +
                "JOIN grades g ON e.grade_id = g.id";

        List<Exam> exams = new ArrayList<>();
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                exams.add(mapRow(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error finding all exams: " + e.getMessage(), e);
        }
        return exams;
    }

    public void update(Exam exam) {
        String sql = "update exam set subject_id=?, date=?, grade_id=? where id=?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, exam.getSubject().getSubjectId());
            ps.setString(2, exam.getDate());
            ps.setInt(3, exam.getGrade().getId());
            ps.setInt(4, exam.getId());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Exam findById(int id) {
        String sql = "SELECT e.id, e.date, e.subject_id, e.grade_id, " +
                "s.subject_name, s.fullmarks, s.passmarks, s.subject_code, " +
                "g.grade, g.room_no, g.section " +
                "FROM exam e " +
                "JOIN subjects s ON e.subject_id = s.id " +
                "JOIN grades g ON e.grade_id = g.id " +
                "WHERE e.id = ?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapRow(rs);
            }
            return null;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void delete(int id) {
        String sql = "delete from exam where id=?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int count() {
        String sql = "SELECT COUNT(*) FROM exam";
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

    @Override
    public List<Exam> findByGrade(int gradeId) {
        String sql = "SELECT e.id, e.date, e.subject_id, e.grade_id, " +
                "s.subject_name, s.fullmarks, s.passmarks, s.subject_code, " +
                "g.grade, g.room_no, g.section " +
                "FROM exam e " +
                "JOIN subjects s ON e.subject_id = s.id " +
                "JOIN grades g ON e.grade_id = g.id " +
                "WHERE e.grade_id = ?";
        List<Exam> exams = new ArrayList<>();
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, gradeId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                exams.add(mapRow(rs));
            }
        } catch (Exception e) {
            throw new RuntimeException("Error finding exams by grade", e);
        }
        return exams;
    }

    @Override
    public List<Exam> findBySubject(int subjectId) {
        String sql = "SELECT e.id, e.date, e.subject_id, e.grade_id, " +
                "s.subject_name, s.fullmarks, s.passmarks, s.subject_code, " +
                "g.grade, g.room_no, g.section " +
                "FROM exam e " +
                "JOIN subjects s ON e.subject_id = s.id " +
                "JOIN grades g ON e.grade_id = g.id " +
                "WHERE e.subject_id = ?";
        List<Exam> exams = new ArrayList<>();
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, subjectId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                exams.add(mapRow(rs));
            }
        } catch (Exception e) {
            throw new RuntimeException("Error finding exams by subject", e);
        }
        return exams;
    }

    private Exam mapRow(ResultSet rs) throws java.sql.SQLException {
        int id = rs.getInt("id");
        String date = rs.getString("date");

        Subject subject = new Subject(
                rs.getInt("subject_id"),
                rs.getString("subject_name"),
                rs.getInt("fullmarks"),
                rs.getInt("passmarks"),
                rs.getString("subject_code"));

        Grade grade = new Grade(
                rs.getInt("grade_id"),
                rs.getInt("grade"),
                rs.getInt("room_no"),
                rs.getString("section"));

        return new Exam(id, subject, date, grade);
    }
}
