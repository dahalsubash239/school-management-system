package com.george.servlet;

import com.george.dao.AssignmentDao;
import com.george.dao.StudentDao;
import com.george.dao.impl.AssignmentDaoImpl;
import com.george.dao.impl.StudentDaoImpl;
import com.george.model.Assignment;
import com.george.model.Student;
import com.george.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/student/assignments")
public class StudentAssignmentServlet extends HttpServlet {

    private AssignmentDao assignmentDao = new AssignmentDaoImpl();
    private StudentDao studentDao = new StudentDaoImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user != null && "Student".equalsIgnoreCase(user.getRole())) {
            Student student = studentDao.findStudentById(user.getId());
            if (student != null && student.getGrade() != null) {
                List<Assignment> assignments = assignmentDao.findByGrade(student.getGrade().getId());
                request.setAttribute("assignments", assignments);
            }
        }

        request.getRequestDispatcher("view-assignments.jsp").forward(request, response);
    }
}
