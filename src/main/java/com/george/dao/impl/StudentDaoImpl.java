package com.george.dao.impl;

import com.george.dao.StudentDao;
import com.george.model.Grade;
import com.george.model.House;
import com.george.model.Student;
import com.george.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDaoImpl implements StudentDao {
    public void save(Student student) {
        String sql1 = "insert into users(first_name,middle_name,last_name,email,gender,phone_number,password,role,active) values(?,?,?,?,?,?,?,?,?)";
        String sql2 = "insert into student(user_id,house_id,grade_id) values(?,?,?)";
        int generatedUserId;
        try (Connection connection = DBUtil.getConnection()) {
            try (PreparedStatement ps = connection.prepareStatement(sql1, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, student.getFirstName());
                ps.setString(2, student.getMiddleName());
                ps.setString(3, student.getLastName());
                ps.setString(4, student.getEmail());
                ps.setString(5, student.getGender());
                ps.setString(6, student.getPhoneNumber());
                ps.setString(7, student.getPassword());
                ps.setString(8, "student");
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
                ps.setInt(2, student.getHouse().getHouseId());
                ps.setInt(3, student.getGrade().getId());
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Student> findStudentByName(String firstName) {

        String sql = "SELECT h.id AS house_id, h.house_name AS house_name, " +
                "g.id AS grade_id, g.room_no AS grade_room, g.section AS section, " +
                "u.id AS user_id, u.first_name, u.middle_name, u.last_name, " +
                "u.email, u.gender, u.phone_number, u.password, u.role, u.active " +
                "FROM student s " +
                "JOIN users u ON s.user_id = u.id " +
                "JOIN house h ON h.id = s.house_id " +
                "JOIN grades g ON g.id = s.grade_id " +
                "WHERE u.first_name = ? AND u.role = 'student'";

        List<Student> students = new ArrayList<>();

        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, firstName);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                House house = new House(
                        rs.getInt("house_id"),
                        rs.getString("house_name"));

                Grade grade = new Grade(
                        rs.getInt("grade_id"),
                        rs.getInt("grade"),
                        rs.getInt("grade_room"),
                        rs.getString("section"));

                Student student = new Student(
                        house,
                        grade,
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

                students.add(student);
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return students;
    }

    @Override
    public List<Student> searchStudents(String keyword) {
        String sql = "SELECT h.id AS house_id, h.house_name AS house_name, " +
                "g.id AS grade_id,g.grade as grade, g.room_no AS grade_room, g.section AS section, " +
                "u.id AS user_id, u.first_name, u.middle_name, u.last_name, " +
                "u.email, u.gender, u.phone_number, u.password, u.role, u.active " +
                "FROM student s " +
                "JOIN users u ON s.user_id = u.id " +
                "JOIN house h ON h.id = s.house_id " +
                "JOIN grades g ON g.id = s.grade_id " +
                "WHERE u.role = 'student' AND (u.first_name LIKE ? OR u.last_name LIKE ? OR u.email LIKE ?)";

        List<Student> students = new ArrayList<>();

        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {

            String searchPattern = "%" + keyword + "%";
            ps.setString(1, searchPattern);
            ps.setString(2, searchPattern);
            ps.setString(3, searchPattern);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                House house = new House(
                        rs.getInt("house_id"),
                        rs.getString("house_name"));

                Grade grade = new Grade(
                        rs.getInt("grade_id"),
                        rs.getInt("grade"),
                        rs.getInt("grade_room"),
                        rs.getString("section"));

                Student student = new Student(
                        house,
                        grade,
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

                students.add(student);
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return students;
    }

    public List<Student> findAll() {
        String sql = "SELECT h.id AS house_id, h.house_name AS house_name, " +
                "g.id AS grade_id,g.grade as grade,g.room_no AS grade_room, g.section AS section, " +
                "u.id AS user_id, u.first_name, u.middle_name, u.last_name, " +
                "u.email, u.gender, u.phone_number, u.password, u.role, u.active " +
                "FROM student s " +
                "JOIN users u ON s.user_id = u.id " +
                "JOIN house h ON h.id = s.house_id " +
                "JOIN grades g ON g.id = s.grade_id " +
                "WHERE u.role = 'student'";

        List<Student> students = new ArrayList<>();

        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                House house = new House(
                        rs.getInt("house_id"),
                        rs.getString("house_name"));

                Grade grade = new Grade(
                        rs.getInt("grade_id"),
                        rs.getInt("grade"),
                        rs.getInt("grade_room"),
                        rs.getString("section"));

                Student student = new Student(
                        house,
                        grade,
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

                students.add(student);
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return students;
    }

    public Student findStudentById(int id) {
        String sql = "SELECT h.id AS house_id, h.house_name AS house_name, " +
                "g.id AS grade_id, g.room_no AS grade_room,g.grade as grade, g.section AS section, " +
                "u.id AS user_id, u.first_name, u.middle_name, u.last_name, " +
                "u.email, u.gender, u.phone_number, u.password, u.role, u.active " +
                "FROM student s " +
                "JOIN users u ON s.user_id = u.id " +
                "JOIN house h ON h.id = s.house_id " +
                "JOIN grades g ON g.id = s.grade_id " +
                "WHERE u.id = ? AND u.role = 'student'";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (!rs.next())
                return null;
            House house = new House(
                    rs.getInt("house_id"),
                    rs.getString("house_name"));

            Grade grade = new Grade(
                    rs.getInt("grade_id"),
                    rs.getInt("grade"),
                    rs.getInt("grade_room"),
                    rs.getString("section"));

            Student student = new Student(
                    house,
                    grade,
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
            return student;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void update(Student student) {
        String sqlUser = "UPDATE users SET first_name=?, middle_name=?, last_name=?, email=?, gender=?, phone_number=?, password=? WHERE id=?";
        String sqlStudent = "UPDATE student SET house_id=?, grade_id=? WHERE user_id=?";

        try (Connection connection = DBUtil.getConnection()) {
            try (PreparedStatement ps = connection.prepareStatement(sqlUser)) {
                ps.setString(1, student.getFirstName());
                ps.setString(2, student.getMiddleName());
                ps.setString(3, student.getLastName());
                ps.setString(4, student.getEmail());
                ps.setString(5, student.getGender());
                ps.setString(6, student.getPhoneNumber());
                ps.setString(7, student.getPassword());
                ps.setInt(8, student.getId());
                ps.executeUpdate();
            }
            try (PreparedStatement ps = connection.prepareStatement(sqlStudent)) {
                ps.setInt(1, student.getHouse().getHouseId());
                ps.setInt(2, student.getGrade().getId());
                ps.setInt(3, student.getId());
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void updateGrade(Student student, Grade grade) {
        String sql = "update student set grade_id = ? where user_id = ?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, grade.getId());
            ps.setInt(2, student.getId());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void setActive(Student student) {
        String sql = "update users set active = 'active' where id = ?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, student.getId());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void setInactive(Student student) {
        String sql = "update users set active = 'inactive' where id = ?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, student.getId());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean deleteById(int id) {
        String sql = "Delete from student where user_id = ?";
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
        String sql = "SELECT COUNT(*) FROM student s JOIN users u ON s.user_id = u.id WHERE u.role = 'student'";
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
