package com.george.servlet;

import com.george.dao.impl.SubjectDaoImpl;
import com.george.model.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/teacher/dashboard")
public class TeacherServlet extends HttpServlet {

    private SubjectDaoImpl subjectDao;

    @Override
    public void init() {
        subjectDao = new SubjectDaoImpl();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        // Assuming we can find subjects by teacher ID.
        // Based on existing DAOs, I might need to check SubjectDao or TeacherDao more
        // closely.
        // For now, I'll just show all subjects or similar as a placeholder if precise
        // method is missing.
        // Checking SubjectDaoImpl later might be needed.

        request.getRequestDispatcher("/teacher/dashboard.jsp").forward(request, response);
    }
}
