package com.george.dao.impl;

import com.george.dao.TeacherDao;
import com.george.model.*;
import com.george.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TeacherDaoImpl implements TeacherDao {
    public void save(Teacher teacher) {
        String sql1 = "insert into users(first_name,middle_name,last_name,email,gender,phone_number,password,role,active) values(?,?,?,?,?,?,?,?,?)";
        String sql2 = "insert into teacher(user_id,subject_id,qualification) values(?,?,?)";
        int generatedUserId;
        try (Connection connection = DBUtil.getConnection()) {
            try (PreparedStatement ps = connection.prepareStatement(sql1, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, teacher.getFirstName());
                ps.setString(2, teacher.getMiddleName());
                ps.setString(3, teacher.getLastName());
                ps.setString(4, teacher.getEmail());
                ps.setString(5, teacher.getGender());
                ps.setString(6, teacher.getPhoneNumber());
                ps.setString(7, teacher.getPassword());
                ps.setString(8, "teacher");
                ps.setString(9, "Active");
                ps.executeUpdate();
                ResultSet rs = ps.getGeneratedKeys();
                if (!rs.next()) {
                    throw new SQLException("Failed to get generated user id");
                }
                generatedUserId = rs.getInt(1);
            }
            try (PreparedStatement ps = connection.prepareStatement(sql2)) {
                ps.setInt(1, generatedUserId);
                ps.setInt(2, teacher.getSubject().getSubjectId());
                ps.setString(3, teacher.getQualification());
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Teacher findByPhone(String phoneNumber) {
        String sql = "SELECT s.id as subject_id,s.subject_name,s.fullmarks,s.passmarks,s.subject_code,t.qualification, "
                +
                "u.id AS user_id, u.first_name, u.middle_name, u.last_name, " +
                "u.email, u.gender, u.phone_number, u.password, u.role, u.active " +
                "FROM teacher t " +
                "JOIN users u ON t.user_id = u.id " +
                "join subjects s on s.id = t.subject_id " +
                "WHERE u.phone_number = ? AND u.role = 'teacher'";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, phoneNumber);
            ResultSet rs = ps.executeQuery();
            if (!rs.next())
                return null;
            Subject subject = new Subject(
                    rs.getInt("subject_id"),
                    rs.getString("subject_name"),
                    rs.getInt("fullmarks"),
                    rs.getInt("passmarks"),
                    rs.getString("subject_code"));

            Teacher teacher = new Teacher(
                    subject,
                    rs.getString("qualification"),
                    rs.getInt("user_id"),
                    rs.getString("first_name"),
                    rs.getString("middle_name"),
                    rs.getString("last_name"),
                    rs.getString("email"),
                    rs.getString("gender"),
                    rs.getString("phone_number"),
                    rs.getString("password"),
                    rs.getString("role"),
                    rs.getString("active"));
            return teacher;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Teacher findById(int user_id) {
        String sql = "SELECT s.id as subject_id,s.subject_name,s.fullmarks,s.passmarks,s.subject_code,t.qualification, "
                +
                "u.id AS user_id, u.first_name, u.middle_name, u.last_name, " +
                "u.email, u.gender, u.phone_number, u.password, u.role, u.active " +
                "FROM teacher t " +
                "JOIN users u ON t.user_id = u.id " +
                "join subject s on s.id = t.subject_id " +
                "WHERE u.user_id = ? AND u.role = 'teacher'";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, user_id);
            ResultSet rs = ps.executeQuery();
            if (!rs.next())
                return null;
            Subject subject = new Subject(
                    rs.getInt("subject_id"),
                    rs.getString("subject_name"),
                    rs.getInt("fullmarks"),
                    rs.getInt("passmarks"),
                    rs.getString("subject_code"));

            Teacher teacher = new Teacher(
                    subject,
                    rs.getString("qualification"),
                    rs.getInt("user_id"),
                    rs.getString("first_name"),
                    rs.getString("middle_name"),
                    rs.getString("last_name"),
                    rs.getString("email"),
                    rs.getString("gender"),
                    rs.getString("phone_number"),
                    rs.getString("password"),
                    rs.getString("role"),
                    rs.getString("active"));
            return teacher;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<Teacher> findTeacherByName(String firstName) {
        String sql = "SELECT s.id as subject_id,s.subject_name,s.fullmarks,s.passmarks,s.subject_code,t.qualification, "
                +
                "u.id AS user_id, u.first_name, u.middle_name, u.last_name, " +
                "u.email, u.gender, u.phone_number, u.password, u.role, u.active " +
                "FROM teacher t " +
                "JOIN users u ON t.user_id = u.id " +
                "join subjects s on s.id = t.subject_id " +
                "WHERE u.first_name = ? AND u.role = 'Teacher'";
        List<Teacher> teachers = new ArrayList<>();
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, firstName);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Subject subject = new Subject(
                        rs.getInt("subject_id"),
                        rs.getString("subject_name"),
                        rs.getInt("fullmarks"),
                        rs.getInt("passmarks"),
                        rs.getString("subject_code"));

                Teacher teacher = new Teacher(
                        subject,
                        rs.getString("qualification"),
                        rs.getInt("user_id"),
                        rs.getString("first_name"),
                        rs.getString("middle_name"),
                        rs.getString("last_name"),
                        rs.getString("email"),
                        rs.getString("gender"),
                        rs.getString("phone_number"),
                        rs.getString("password"),
                        rs.getString("role"),
                        rs.getString("active"));
                teachers.add(teacher);
            }
            return teachers;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<Teacher> findAll() {
        String sql = "SELECT s.id as subject_id,s.subject_name,s.fullmarks,s.passmarks,s.subject_code,t.qualification, "
                +
                "u.id AS user_id, u.first_name, u.middle_name, u.last_name, " +
                "u.email, u.gender, u.phone_number, u.password, u.role, u.active " +
                "FROM teacher t " +
                "JOIN users u ON t.user_id = u.id " +
                "join subjects s on s.id = t.subject_id " +
                "WHERE u.role = 'teacher'";
        List<Teacher> teachers = new ArrayList<>();
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Subject subject = new Subject(
                        rs.getInt("subject_id"),
                        rs.getString("subject_name"),
                        rs.getInt("fullmarks"),
                        rs.getInt("passmarks"),
                        rs.getString("subject_code"));

                Teacher teacher = new Teacher(
                        subject,
                        rs.getString("qualification"),
                        rs.getInt("user_id"),
                        rs.getString("first_name"),
                        rs.getString("middle_name"),
                        rs.getString("last_name"),
                        rs.getString("email"),
                        rs.getString("gender"),
                        rs.getString("phone_number"),
                        rs.getString("password"),
                        rs.getString("role"),
                        rs.getString("active"));
                teachers.add(teacher);
            }
            return teachers;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void changeSubject(Teacher teacher, Subject subject) {
        String sql = "Update teacher set subject_id = ? where user_id = ?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, subject.getSubjectId());
            ps.setInt(2, teacher.getId());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void setActive(Teacher teacher) {
        String sql = "update users set active = 'active' where id = ?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, teacher.getId());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void setInactive(Teacher teacher) {
        String sql = "update users set active = 'inactive' where id = ?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, teacher.getId());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void update(Teacher teacher) {
        String sqlUser = "UPDATE users SET first_name=?, middle_name=?, last_name=?, email=?, gender=?, phone_number=?, password=? WHERE id=?";
        String sqlTeacher = "UPDATE teacher SET subject_id=?, qualification=? WHERE user_id=?";

        try (Connection connection = DBUtil.getConnection()) {
            try (PreparedStatement ps = connection.prepareStatement(sqlUser)) {
                ps.setString(1, teacher.getFirstName());
                ps.setString(2, teacher.getMiddleName());
                ps.setString(3, teacher.getLastName());
                ps.setString(4, teacher.getEmail());
                ps.setString(5, teacher.getGender());
                ps.setString(6, teacher.getPhoneNumber());
                ps.setString(7, teacher.getPassword());
                ps.setInt(8, teacher.getId());
                ps.executeUpdate();
            }
            try (PreparedStatement ps = connection.prepareStatement(sqlTeacher)) {
                ps.setInt(1, teacher.getSubject().getSubjectId());
                ps.setString(2, teacher.getQualification());
                ps.setInt(3, teacher.getId());
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean deleteById(int id) {
        String sql = "Delete from teacher where user_id = ?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            UserDaoImpl userDao = new UserDaoImpl();
            if (ps.execute()) {
                if (userDao.deleteById(id)) {
                    return true;
                } else {
                    return false;
                }
            } else {
                return false;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int count() {
        String sql = "SELECT COUNT(*) FROM teacher t JOIN users u ON t.user_id = u.id WHERE u.role = 'teacher'";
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
