package com.george.dao.impl;

import com.george.dao.AttendanceDao;
import com.george.model.Attendance;
import com.george.util.DBUtil;
import com.george.model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class AttendanceDaoImpl implements AttendanceDao {
    public void save(Attendance attendance) {
        String sql = "insert into attendance(student_id,created_date,present) values(?,?,?)";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, attendance.getStudent().getId());
            ps.setString(2, attendance.getDate());
            ps.setBoolean(3, attendance.getPresent());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void setPresent(int id, boolean present) {
        String sql = "update attendance set present = ? where id = ?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setBoolean(1, present);
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<Attendance> findByStudent(int studentId) {
        String sql = "select * from attendance where student_id = ?";
        List<Attendance> list = new ArrayList<>();
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                // Construct Student placeholder
                Student student = new Student(
                        null, null, studentId, "", "", "", "", "", "", "", "student", "active");

                list.add(new Attendance(
                        rs.getInt("id"),
                        student,
                        rs.getString("created_date"),
                        rs.getBoolean("present")));
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    public List<Attendance> findByDateAndGrade(String date, int gradeId) {
        // Query to find all students in the grade and their attendance for the date.
        // If no attendance record exists, we might normally return "not present" or
        // just the list of existing records.
        // But usually "take attendance" shows all students.
        // However, this DAO method `findByDateAndGrade` implies fetching EXISTING
        // attendance.
        // To show "Take Attendance" form, we usually fetch ALL students of a grade,
        // and if attendance exists, we show it.

        String sql = "SELECT a.*, u.first_name, u.last_name, s_det.user_id as stud_id FROM attendance a " +
                "JOIN student s_det ON a.student_id = s_det.user_id " +
                "JOIN users u ON a.student_id = u.id " +
                "WHERE a.created_date = ? AND s_det.grade_id = ?";

        List<Attendance> list = new ArrayList<>();
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, date);
            ps.setInt(2, gradeId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Student student = new Student(
                        null, null, rs.getInt("stud_id"),
                        rs.getString("first_name"), "", rs.getString("last_name"),
                        "", "", "", "", "student", "active");

                list.add(new Attendance(
                        rs.getInt("id"),
                        student,
                        rs.getString("created_date"),
                        rs.getBoolean("present")));
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return list;
    }
}
