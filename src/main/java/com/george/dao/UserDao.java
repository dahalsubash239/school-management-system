package com.george.dao;

import com.george.model.User;

import java.util.List;

public interface UserDao {
    public void save(User user);

    public User findByPhone(String phoneNumber);

    public User findById(int id);

    public List<User> findAll();

    public List<User> findUserByRole(String role);

    public void updatePassword(int userId, String newPassword);

    public void updatePhone(int userId, String phone);

    public void modifyActiveStatus(int userId, String status);

    public boolean deleteById(int id);
}
