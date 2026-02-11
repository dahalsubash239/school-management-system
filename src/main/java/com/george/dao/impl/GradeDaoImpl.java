package com.george.dao.impl;

import com.george.dao.GradeDao;
import com.george.model.Grade;
import com.george.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class GradeDaoImpl implements GradeDao {
    public void save(Grade grade) {
        String sql = "insert into grades(grade,room_no,section) values(?,?,?)";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, grade.getGradeNumber());
            ps.setInt(2, grade.getRoom());
            ps.setString(3, grade.getSection());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void update(Grade grade) {
        String sql = "update grades set grade=?, room_no=?, section=? where id=?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, grade.getGradeNumber());
            ps.setInt(2, grade.getRoom());
            ps.setString(3, grade.getSection());
            ps.setInt(4, grade.getId());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void delete(int id) {
        String sql = "delete from grades where id=?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Grade findById(int id) {
        String sql = "select * from grades where id = ?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                int gradeNumber = rs.getInt("grade");
                int room = rs.getInt("room_no");
                String section = rs.getString("section");
                return new Grade(id, gradeNumber, room, section);
            }
            return null;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void setRoom(int roomNumber, Grade grade) {
        String sql = "Update grades set room_no = ? where id = ?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, roomNumber);
            ps.setInt(2, grade.getId());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Grade getGradeByClassAndSection(int gradeNumber, String section) {
        String sql = "select * from grades where grade = ? and section = ?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, gradeNumber);
            ps.setString(2, section);
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) {
                return null;
            }
            int id = rs.getInt("id");
            int roomNumber = rs.getInt("room_no");
            Grade grade = new Grade(id, gradeNumber, roomNumber, section);
            return grade;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ArrayList<Grade> findAll() {
        String sql = "select * from grades";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            ArrayList<Grade> grades = new ArrayList<>();
            while (rs.next()) {
                int id = rs.getInt("id");
                int gradeNumber = rs.getInt("grade");
                int room = rs.getInt("room_no");
                String section = rs.getString("section");
                Grade grade = new Grade(id, gradeNumber, room, section);
                grades.add(grade);
            }
            return grades;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int count() {
        String sql = "SELECT COUNT(*) FROM grades";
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
