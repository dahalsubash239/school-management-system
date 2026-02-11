package com.george.util;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;

public class DatabaseInitializer {

    public static void initialize() {
        String createAssignmentsTable = "CREATE TABLE IF NOT EXISTS assignments (" +
                "id INT AUTO_INCREMENT PRIMARY KEY, " +
                "title VARCHAR(255) NOT NULL, " +
                "description TEXT, " +
                "deadline DATE, " +
                "grade_id INT, " +
                "subject_id INT, " +
                "FOREIGN KEY (grade_id) REFERENCES grades(id) ON DELETE CASCADE, " +
                "FOREIGN KEY (subject_id) REFERENCES subjects(id) ON DELETE CASCADE" +
                ")";

        try (Connection connection = DBUtil.getConnection();
                Statement statement = connection.createStatement()) {

            statement.execute(createAssignmentsTable);
            System.out.println("Database Initializer: 'assignments' table check/creation completed.");

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to initialize database", e);
        }
    }
}
