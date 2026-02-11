package com.george.servlet;

import com.george.dao.impl.SubjectDaoImpl;
import com.george.model.Subject;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet({ "/admin/manage-subjects", "/admin/manage-subjects/add", "/admin/manage-subjects/edit",
        "/admin/manage-subjects/delete" })
public class SubjectServlet extends HttpServlet {
    private SubjectDaoImpl subjectDao;

    @Override
    public void init() {
        subjectDao = new SubjectDaoImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();

        if (path.equals("/admin/manage-subjects")) {
            List<Subject> subjects = subjectDao.findAll();
            request.setAttribute("subjects", subjects);
            request.getRequestDispatcher("/admin/manage-subjects.jsp").forward(request, response);
        } else if (path.equals("/admin/manage-subjects/edit")) {
            int id = Integer.parseInt(request.getParameter("id"));
            Subject subject = subjectDao.findById(id);
            request.setAttribute("subject", subject);
            request.getRequestDispatcher("/admin/edit-subject.jsp").forward(request, response);
        } else if (path.equals("/admin/manage-subjects/delete")) {
            int id = Integer.parseInt(request.getParameter("id"));
            subjectDao.delete(id);
            response.sendRedirect(request.getContextPath() + "/admin/manage-subjects");
        } else if (path.equals("/admin/manage-subjects/add")) {
            request.getRequestDispatcher("/admin/add-subject.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();

        if (path.equals("/admin/manage-subjects/add") || path.equals("/admin/manage-subjects/edit")) {
            String idStr = request.getParameter("id");
            String name = request.getParameter("name");
            int fullMarks = Integer.parseInt(request.getParameter("fullMarks"));
            int passMarks = Integer.parseInt(request.getParameter("passMarks"));
            String code = request.getParameter("code");

            if (idStr != null && !idStr.isEmpty()) {
                // Update
                int id = Integer.parseInt(idStr);
                Subject subject = new Subject(id, name, fullMarks, passMarks, code);
                subjectDao.update(subject);
            } else {
                // Add
                Subject subject = new Subject(0, name, fullMarks, passMarks, code);
                subjectDao.save(subject);
            }
            response.sendRedirect(request.getContextPath() + "/admin/manage-subjects");
        }
    }
}
