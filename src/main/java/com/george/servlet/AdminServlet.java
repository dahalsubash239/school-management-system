package com.george.servlet;

import com.george.dao.impl.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet({ "/admin/dashboard" })
public class AdminServlet extends HttpServlet {

    private StudentDaoImpl studentDao;
    private TeacherDaoImpl teacherDao;
    private NoticeDaoImpl noticeDao;
    private AdmissionDaoImpl admissionDao;
    private GradeDaoImpl gradeDao;
    private HouseDaoImpl houseDao;
    private UserDaoImpl userDao;

    @Override
    public void init() {
        userDao = new UserDaoImpl();
        studentDao = new StudentDaoImpl();
        teacherDao = new TeacherDaoImpl();
        noticeDao = new NoticeDaoImpl();
        admissionDao = new AdmissionDaoImpl();
        gradeDao = new GradeDaoImpl();
        houseDao = new HouseDaoImpl();
        // SubjectDaoImpl instantiation
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();
        // Default to dashboard
        int studentCount = studentDao.count();
        int teacherCount = teacherDao.count();
        int noticeCount = noticeDao.count();
        int admissionCount = admissionDao.countPending();
        int gradeCount = gradeDao.count();
        int houseCount = houseDao.count();
        int subjectCount = new com.george.dao.impl.SubjectDaoImpl().count();
        int examCount = new com.george.dao.impl.ExamDaoImpl().count();

        request.setAttribute("studentCount", studentCount);
        request.setAttribute("teacherCount", teacherCount);
        request.setAttribute("noticeCount", noticeCount);
        request.setAttribute("admissionCount", admissionCount);
        request.setAttribute("gradeCount", gradeCount);
        request.setAttribute("houseCount", houseCount);
        request.setAttribute("subjectCount", subjectCount);
        request.setAttribute("examCount", examCount);
        request.getRequestDispatcher("/admin/dashboard.jsp").forward(request, response);
    }
}
