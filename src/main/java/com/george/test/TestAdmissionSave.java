package com.george.test;

import com.george.dao.impl.AdmissionDaoImpl;
import com.george.model.AdmissionRequest;

public class TestAdmissionSave {
    public static void main(String[] args) {
        System.out.println("Starting test...");
        try {
            AdmissionDaoImpl dao = new AdmissionDaoImpl();
            // Create a sample request. Using dummy data.
            AdmissionRequest request = new AdmissionRequest(
                    0,
                    "TestFirst",
                    "TestMiddle",
                    "TestLast",
                    "2000-01-01",
                    "male",
                    1,
                    "PrevSchool",
                    "PassedClass",
                    "ParentName",
                    "1234567890",
                    "test@example.com",
                    "Test Address",
                    "pending");

            boolean result = dao.save(request);
            if (result) {
                System.out.println("Save successful!");
            } else {
                System.out.println("Save failed! Check standard error for stack trace.");
            }
        } catch (Exception e) {
            System.out.println("Exception in test main:");
            e.printStackTrace();
        }
    }
}
