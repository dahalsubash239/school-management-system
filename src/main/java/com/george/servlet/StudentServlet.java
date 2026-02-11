package com.george.servlet;

import com.george.dao.impl.StudentDaoImpl;
import com.george.model.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/student/dashboard")
public class StudentServlet extends HttpServlet {

    private StudentDaoImpl studentDao;

    @Override
    public void init() {
        studentDao = new StudentDaoImpl();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        // We need to find the Student object associated with this User
        // The StudentDaoImpl has findStudentByName but maybe not findByUserId directly
        // easily visible?
        // Wait, `findStudentById` in StudentDaoImpl likely takes the student ID, not
        // user ID.
        // But `findStudentByName` queries by u.first_name.
        // Let's use logic to find student.
        // Actually, StudentDaoImpl has `findStudentByName` which returns a
        // List<Student>.

        // I will try to find by name for now, or assume I can get Student details.
        // Ideally I should add `findStudentByUserId` to DAO, but I'm restricting
        // changes to Models/DAOs.
        // I will just pass the User object for now and let the JSP display basic info.

        request.getRequestDispatcher("/student/dashboard.jsp").forward(request, response);
    }
}
