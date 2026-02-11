package com.george.dao.impl;

import com.george.dao.UserDao;
import com.george.model.User;
import com.george.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class UserDaoImpl implements UserDao {
    @Override
    public void save(User user) {
        String firstName = user.getFirstName();
        String middleName = user.getMiddleName();
        String lastName = user.getLastName();
        String phoneNumber = user.getPhoneNumber();
        String password = user.getPassword();
        String role = user.getRole();
        String sql = "insert into users(first_name,middle_name,last_name,email,gender,phone_number,password,role,active) values(?,?,?,?,?,?,?,?,?)";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement st = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            st.setString(1, user.getFirstName());
            st.setString(2, user.getMiddleName());
            st.setString(3, user.getLastName());
            st.setString(4, user.getEmail());
            st.setString(5, user.getGender());
            st.setString(6, user.getPhoneNumber());
            st.setString(7, user.getPassword());
            st.setString(8, user.getRole());
            st.setString(9, "Active");
            st.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    public User findByPhone(String phoneNumber) {
        String sql = "select * from users where phone_number = ?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement st = connection.prepareStatement(sql)) {
            st.setString(1, phoneNumber.trim());
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                int userId = rs.getInt("id");
                String firstName = rs.getString("first_name");
                String middleName = rs.getString("middle_name");
                String lastName = rs.getString("last_name");
                String email = rs.getString("email");
                String gender = rs.getString("gender");
                String password = rs.getString("password");
                String role = rs.getString("role");
                String active = rs.getString("active");
                User user = new User(userId, firstName, middleName, lastName, email, gender, phoneNumber, password,
                        role, active);
                return user;
            } else {
                return null;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public User findById(int userId) {
        String sql = "select * from users where id = ?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement st = connection.prepareStatement(sql)) {
            st.setInt(1, userId);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                String phoneNumber = rs.getString("phone_number");
                String firstName = rs.getString("first_name");
                String middleName = rs.getString("middle_name");
                String lastName = rs.getString("last_name");
                String email = rs.getString("email");
                String gender = rs.getString("gender");
                String password = rs.getString("password");
                String role = rs.getString("role");
                String active = rs.getString("active");
                User user = new User(userId, firstName, middleName, lastName, email, gender, phoneNumber, password,
                        role, active);
                return user;
            } else {
                return null;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<User> findUserByRole(String role) {
        String sql = "select * from users where role = ?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement st = connection.prepareStatement(sql)) {
            st.setString(1, role.trim());
            ResultSet rs = st.executeQuery();
            List<User> users = new ArrayList<>();
            while (rs.next()) {
                int userId = rs.getInt("id");
                String phoneNumber = rs.getString("phone_number");
                String firstName = rs.getString("first_name");
                String middleName = rs.getString("middle_name");
                String lastName = rs.getString("last_name");
                String email = rs.getString("email");
                String gender = rs.getString("gender");
                String password = rs.getString("password");
                String active = rs.getString("active");
                User user = new User(userId, firstName, middleName, lastName, email, gender, phoneNumber, password,
                        role, active);
                users.add(user);
            }
            return users;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void updatePassword(int userId, String newPassword) {
        String sql = "update users set password = ? where id = ?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(2, userId);
            ps.setString(1, newPassword);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void updatePhone(int userId, String phone) {
        String sql = "update users set phone = ? where id = ?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(2, userId);
            ps.setString(1, phone);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void modifyActiveStatus(int userId, String status) {
        String sql = "update users set active = ? where id = ?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, userId);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<User> findAll() {
        String sql = "select * from users";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            List<User> users = new ArrayList<>();
            while (rs.next()) {
                int userId = rs.getInt("id");
                String phoneNumber = rs.getString("phone_number");
                String firstName = rs.getString("first_name");
                String middleName = rs.getString("middle_name");
                String lastName = rs.getString("last_name");
                String email = rs.getString("email");
                String gender = rs.getString("gender");
                String password = rs.getString("password");
                String role = rs.getString("role");
                String active = rs.getString("active");
                User user = new User(userId, firstName, middleName, lastName, email, gender, phoneNumber, password,
                        role, active);
                users.add(user);
            }
            return users;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public User findByEmail(String email) {
        String sql = "select * from users where email = ?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, email.trim());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                int id = rs.getInt("id");
                String firstName = rs.getString("first_name");
                String middleName = rs.getString("middle_name");
                String lastName = rs.getString("last_name");
                String phoneNumber = rs.getString("phone_number");
                String password = rs.getString("password");
                String role = rs.getString("role");
                String gender = rs.getString("gender");
                String active = rs.getString("active");
                User user = new User(id, firstName, middleName, lastName, email, gender, phoneNumber, password, role,
                        active);
                return user;
            } else {
                return null;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean deleteById(int id) {
        String sql = "delete from users where id = ?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            if (ps.execute()) {
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
