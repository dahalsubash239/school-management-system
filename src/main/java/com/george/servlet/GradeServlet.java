package com.george.servlet;

import com.george.dao.impl.GradeDaoImpl;
import com.george.model.Grade;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet({ "/admin/manage-grades", "/admin/manage-grades/add", "/admin/manage-grades/edit",
        "/admin/manage-grades/delete" })
public class GradeServlet extends HttpServlet {
    private GradeDaoImpl gradeDao;

    @Override
    public void init() {
        gradeDao = new GradeDaoImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();

        if (path.equals("/admin/manage-grades")) {
            List<Grade> grades = gradeDao.findAll();
            request.setAttribute("grades", grades);
            request.getRequestDispatcher("/admin/manage-grades.jsp").forward(request, response);
        } else if (path.equals("/admin/manage-grades/edit")) {
            int id = Integer.parseInt(request.getParameter("id"));
            Grade grade = gradeDao.findById(id);
            request.setAttribute("grade", grade);
            request.getRequestDispatcher("/admin/edit-grade.jsp").forward(request, response);
        } else if (path.equals("/admin/manage-grades/delete")) {
            int id = Integer.parseInt(request.getParameter("id"));
            gradeDao.delete(id);
            response.sendRedirect(request.getContextPath() + "/admin/manage-grades");
        } else if (path.equals("/admin/manage-grades/add")) {
            request.getRequestDispatcher("/admin/add-grade.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();

        if (path.equals("/admin/manage-grades/add") || path.equals("/admin/manage-grades/edit")) {
            String idStr = request.getParameter("id");
            int gradeNumber = Integer.parseInt(request.getParameter("gradeNumber"));
            int room = Integer.parseInt(request.getParameter("room"));
            String section = request.getParameter("section");

            if (idStr != null && !idStr.isEmpty()) {
                // Update
                int id = Integer.parseInt(idStr);
                Grade grade = new Grade(id, gradeNumber, room, section);
                gradeDao.update(grade);
            } else {
                // Add
                Grade grade = new Grade(0, gradeNumber, room, section);
                gradeDao.save(grade);
            }
            response.sendRedirect(request.getContextPath() + "/admin/manage-grades");
        }
    }
}
