package com.george.dao.impl;

import com.george.dao.MarkDao;
import com.george.model.Exam;
import com.george.model.Mark;
import com.george.model.Student;
import com.george.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MarkDaoImpl implements MarkDao {
    public void save(Mark mark) {
        String sql = "insert into marks(student_id,exam_id,obtained,subject_id) values(?,?,?,?)";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, mark.getStudent().getId());
            ps.setInt(2, mark.getExam().getId());
            ps.setDouble(3, mark.getMark());
            ps.setInt(4, mark.getSubject().getSubjectId());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void changeObtainedMark(double mark, int studentId, int examId) {
        String sql = "update marks set obtained = ? where student_id = ? AND exam_id = ?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setDouble(1, mark);
            ps.setInt(2, studentId);
            ps.setInt(3, examId);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Mark getMark(Student student, Exam exam) {
        String sql = "Select * from marks where student_id = ? AND exam_id = ? ";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, student.getId());
            ps.setInt(2, exam.getId());
            ResultSet rs = ps.executeQuery();
            if (!rs.next())
                return null;
            double obtainedMark = rs.getDouble("obtained"); // Fixed column name from obtained_mark to obtained based on
                                                            // save
            return new Mark(student, exam, obtainedMark);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public java.util.List<Mark> getMarksByExam(int examId) {
        String sql = "SELECT m.*, u.first_name, u.last_name, u.middle_name, u.email, u.gender, u.phone_number, u.role, u.active "
                +
                "FROM marks m " +
                "JOIN users u ON m.student_id = u.id " +
                "WHERE m.exam_id = ?";

        java.util.List<Mark> marks = new java.util.ArrayList<>();
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, examId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Student student = new Student(
                        null, // House
                        null, // Grade
                        rs.getInt("student_id"),
                        rs.getString("first_name"),
                        rs.getString("middle_name"),
                        rs.getString("last_name"),
                        rs.getString("email"),
                        rs.getString("gender"),
                        rs.getString("phone_number"),
                        "", // password
                        "student",
                        "active");

                // Construct Exam placeholder
                Exam exam = new Exam(examId, null, null, null);

                marks.add(new Mark(student, exam, rs.getDouble("obtained")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return marks;
    }
}
