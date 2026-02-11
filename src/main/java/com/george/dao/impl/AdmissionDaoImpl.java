package com.george.dao.impl;

import com.george.dao.AdmissionDao;
import com.george.model.AdmissionRequest;
import com.george.model.Grade;
import com.george.model.House;
import com.george.model.Student;
import com.george.util.DBUtil;
import java.util.ArrayList;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AdmissionDaoImpl implements AdmissionDao {
    public boolean save(AdmissionRequest admissionRequest) {
        String sql = "insert into admission_request(first_name,middle_name,last_name,dob,gender, " +
                "class_applied,previous_school,passed_class, parent_name,mobile_number,email,address) values(?,?,?,?,?,?,?,?,?,?,?,?)";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, admissionRequest.getFirstName());
            ps.setString(2, admissionRequest.getMiddleName());
            ps.setString(3, admissionRequest.getLastName());
            ps.setString(4, admissionRequest.getDob());
            ps.setString(5, admissionRequest.getGender());
            ps.setInt(6, admissionRequest.getClassApplied());
            ps.setString(7, admissionRequest.getPreviousSchool());
            ps.setString(8, admissionRequest.getPassedClass());
            ps.setString(9, admissionRequest.getParentName());
            ps.setString(10, admissionRequest.getMobile());
            ps.setString(11, admissionRequest.getEmail());
            ps.setString(12, admissionRequest.getAddress());
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            try (java.io.PrintWriter pw = new java.io.PrintWriter(
                    new java.io.FileWriter("C:\\Users\\Lenovo\\IdeaProjects\\subash\\db_error.txt", true))) {
                e.printStackTrace(pw);
            } catch (java.io.IOException ioe) {
                ioe.printStackTrace();
            }
            return false;
        }
    }

    public void approveRequest(AdmissionRequest admissionRequest, String password, String houseName, String section) {
        String sql = "select * from admission_request where id = ?";
        String updateSql = "update admission_request set status = 'approved' where id = ?";
        try (Connection connection = DBUtil.getConnection()) {
            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ps.setInt(1, admissionRequest.getId());
                ResultSet rs = ps.executeQuery();
                if (!rs.next()) {
                    throw new RuntimeException("admission request not found");
                }
                Grade grade = new GradeDaoImpl().getGradeByClassAndSection(rs.getInt("class_applied"), section);
                String firstName = rs.getString("first_name");
                String middleName = rs.getString("middle_name");
                String lastName = rs.getString("last_name");
                String phoneNumber = rs.getString("mobile_number");
                House house = new HouseDaoImpl().findByName(houseName);
                String email = rs.getString("email");
                String gender = rs.getString("gender");
                Student student = new Student(house, grade, 0, firstName, middleName, lastName, email, gender,
                        phoneNumber,
                        password, "student", "Active");
                StudentDaoImpl studentDao = new StudentDaoImpl();
                studentDao.save(student);
            }
            try (PreparedStatement ps = connection.prepareStatement(updateSql)) {
                ps.setInt(1, admissionRequest.getId());
                ps.executeUpdate();
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void rejectRequest(int id) {
        String sql = "update admission_request set status = 'rejected' where id = ?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public ArrayList<AdmissionRequest> pendingRequest() {
        ArrayList<AdmissionRequest> requests = new ArrayList<>();
        String sql = "select * from admission_request where status = 'pending'";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql);) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String firstName = rs.getString("first_name");
                String middleName = rs.getString("middle_name");
                String lastName = rs.getString("last_name");
                String dob = rs.getString("dob");
                String gender = rs.getString("gender");
                int classApplied = rs.getInt("class_applied");
                String previousClass = rs.getString("previous_school");
                String passedClass = rs.getString("passed_class");
                String parentName = rs.getString("parent_name");
                String mobileNumber = rs.getString("mobile_number");
                String email = rs.getString("email");
                String address = rs.getString("address");
                String status = rs.getString("status");
                AdmissionRequest admissionRequest = new AdmissionRequest(id, firstName, middleName, lastName, dob,
                        gender, classApplied, previousClass, passedClass, parentName, mobileNumber, email, address,
                        status);
                requests.add(admissionRequest);
            }
            return requests;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public AdmissionRequest getRequestById(int id) {
        String sql = "select * from admission_request where id = ?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql);) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) {
                throw new RuntimeException("Admission request not found");
            }
            String firstName = rs.getString("first_name");
            String middleName = rs.getString("middle_name");
            String lastName = rs.getString("last_name");
            String dob = rs.getString("dob");
            String gender = rs.getString("gender");
            int classApplied = rs.getInt("class_applied");
            String previousClass = rs.getString("previous_school");
            String passedClass = rs.getString("passed_class");
            String parentName = rs.getString("parent_name");
            String mobileNumber = rs.getString("mobile_number");
            String email = rs.getString("email");
            String address = rs.getString("address");
            String status = rs.getString("status");
            AdmissionRequest admissionRequest = new AdmissionRequest(id, firstName, middleName, lastName, dob, gender,
                    classApplied, previousClass, passedClass, parentName, mobileNumber, email, address, status);
            return admissionRequest;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int countPending() {
        String sql = "SELECT COUNT(*) FROM admission_request WHERE status = 'pending'";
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
