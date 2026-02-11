package com.george.servlet;

import com.george.dao.ExamDao;
import com.george.dao.TeacherDao;
import com.george.dao.impl.ExamDaoImpl;
import com.george.dao.impl.TeacherDaoImpl;
import com.george.model.Exam;
import com.george.model.Teacher;
import com.george.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/teacher/view-exams")
public class TeacherExamServlet extends HttpServlet {

    private ExamDao examDao = new ExamDaoImpl();
    private TeacherDao teacherDao = new TeacherDaoImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user != null && "Teacher".equalsIgnoreCase(user.getRole())) {
            Teacher teacher = teacherDao.findById(user.getId());
            if (teacher != null && teacher.getSubject() != null) {
                // Filter by teacher's subject
                List<Exam> exams = examDao.findBySubject(teacher.getSubject().getSubjectId());
                request.setAttribute("exams", exams);
            } else {
                request.setAttribute("exams", java.util.Collections.emptyList());
            }
        } else {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        request.getRequestDispatcher("/teacher/view-exams.jsp").forward(request, response);
    }
}
