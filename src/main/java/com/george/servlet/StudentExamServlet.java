package com.george.servlet;

import com.george.dao.ExamDao;
import com.george.dao.StudentDao;
import com.george.dao.impl.ExamDaoImpl;
import com.george.dao.impl.StudentDaoImpl;
import com.george.model.Exam;
import com.george.model.Student;
import com.george.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

@WebServlet("/student/view-exams")
public class StudentExamServlet extends HttpServlet {

    private ExamDao examDao = new ExamDaoImpl();
    private StudentDao studentDao = new StudentDaoImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user != null && "Student".equalsIgnoreCase(user.getRole())) {
            Student student = studentDao.findStudentById(user.getId());
            if (student != null && student.getGrade() != null) {
                List<Exam> exams = examDao.findByGrade(student.getGrade().getId());
                request.setAttribute("exams", exams);
            } else {
                request.setAttribute("exams", Collections.emptyList());
            }
            request.getRequestDispatcher("/student/view-exams.jsp").forward(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
        }
    }
}
