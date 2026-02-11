package com.george.servlet;

import com.george.dao.impl.ExamDaoImpl;
import com.george.dao.impl.GradeDaoImpl;
import com.george.dao.impl.SubjectDaoImpl;
import com.george.model.Exam;
import com.george.model.Grade;
import com.george.model.Subject;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet({ "/admin/manage-exams", "/admin/manage-exams/add", "/admin/manage-exams/delete" })
public class ExamServlet extends HttpServlet {
    private ExamDaoImpl examDao;
    private GradeDaoImpl gradeDao;
    private SubjectDaoImpl subjectDao;

    @Override
    public void init() {
        examDao = new ExamDaoImpl();
        gradeDao = new GradeDaoImpl();
        subjectDao = new SubjectDaoImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();

        if (path.equals("/admin/manage-exams")) {
            List<Exam> exams = examDao.findAll();
            request.setAttribute("exams", exams);
            request.getRequestDispatcher("/admin/manage-exams.jsp").forward(request, response);
        } else if (path.equals("/admin/manage-exams/delete")) {
            int id = Integer.parseInt(request.getParameter("id"));
            examDao.delete(id);
            response.sendRedirect(request.getContextPath() + "/admin/manage-exams");
        } else if (path.equals("/admin/manage-exams/add")) {
            request.setAttribute("grades", gradeDao.findAll());
            request.setAttribute("subjects", subjectDao.findAll());
            request.getRequestDispatcher("/admin/add-exam.jsp").forward(request, response);
        } else if (path.equals("/admin/manage-exams/edit")) {
            int id = Integer.parseInt(request.getParameter("id"));
            request.setAttribute("exam", examDao.findById(id));
            request.setAttribute("grades", gradeDao.findAll());
            request.setAttribute("subjects", subjectDao.findAll());
            request.getRequestDispatcher("/admin/edit-exam.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();

        if (path.equals("/admin/manage-exams/add")) {
            int gradeId = Integer.parseInt(request.getParameter("gradeId"));
            int subjectId = Integer.parseInt(request.getParameter("subjectId"));
            String date = request.getParameter("date");

            Grade grade = gradeDao.findById(gradeId);
            Subject subject = subjectDao.findById(subjectId);
            Exam exam = new Exam(0, subject, date, grade); // ID is auto-gen

            examDao.save(exam, subject, grade);
            response.sendRedirect(request.getContextPath() + "/admin/manage-exams");
        } else if (path.equals("/admin/manage-exams/edit")) {
            int id = Integer.parseInt(request.getParameter("id"));
            int gradeId = Integer.parseInt(request.getParameter("gradeId"));
            int subjectId = Integer.parseInt(request.getParameter("subjectId"));
            String date = request.getParameter("date");

            Grade grade = gradeDao.findById(gradeId);
            Subject subject = subjectDao.findById(subjectId);
            Exam exam = new Exam(id, subject, date, grade);

            examDao.update(exam);
            response.sendRedirect(request.getContextPath() + "/admin/manage-exams");
        }
    }
}
