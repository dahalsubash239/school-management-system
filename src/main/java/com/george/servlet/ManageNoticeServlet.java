package com.george.servlet;

import com.george.dao.impl.NoticeDaoImpl;
import com.george.model.Notice;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet({ "/admin/manage-notices", "/admin/manage-notices/add", "/admin/manage-notices/edit",
        "/admin/manage-notices/delete" })
public class ManageNoticeServlet extends HttpServlet {
    NoticeDaoImpl noticeDao;

    public void init() throws ServletException {
        noticeDao = new NoticeDaoImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();

        if (path.equals("/admin/manage-notices/add")) {
            request.getRequestDispatcher("/admin/add-notice.jsp").forward(request, response);

        } else if (path.equals("/admin/manage-notices/edit")) {
            String idParam = request.getParameter("id");
            if (idParam == null || !idParam.matches("\\d+")) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid ID");
                return;
            }
            int id = Integer.parseInt(idParam);
            request.setAttribute("notice", noticeDao.findById(id));
            request.getRequestDispatcher("/admin/edit-notice.jsp").forward(request, response);

        } else if (path.equals("/admin/manage-notices/delete")) {
            String idParam = request.getParameter("id");
            if (idParam == null || !idParam.matches("\\d+")) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid ID");
                return;
            }
            int id = Integer.parseInt(idParam);
            noticeDao.deleteById(id);
            response.sendRedirect(request.getContextPath() + "/admin/manage-notices");

        } else {
            // List all notices
            request.setAttribute("notices", noticeDao.findAll());
            request.getRequestDispatcher("/admin/manage-notices.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();

        if (path.equals("/admin/manage-notices/add")) {
            String title = request.getParameter("title");
            String explanation = request.getParameter("explanation");

            Notice notice = new Notice(title, explanation);
            noticeDao.save(notice);
            response.sendRedirect(request.getContextPath() + "/admin/manage-notices");

        } else if (path.equals("/admin/manage-notices/edit")) {
            int id = Integer.parseInt(request.getParameter("id"));
            String title = request.getParameter("title");
            String explanation = request.getParameter("explanation");

            Notice notice = new Notice(id, title, explanation);
            noticeDao.update(notice);
            response.sendRedirect(request.getContextPath() + "/admin/manage-notices");
        }
    }
}
