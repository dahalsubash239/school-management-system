package com.george.servlet;

import com.george.dao.NoticeDao;
import com.george.dao.impl.NoticeDaoImpl;
import com.george.model.Notice;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/student/notices")
public class StudentNoticeServlet extends HttpServlet {

    private NoticeDao noticeDao = new NoticeDaoImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Notice> notices = noticeDao.findAll();
        request.setAttribute("notices", notices);
        request.getRequestDispatcher("view-notices.jsp").forward(request, response);
    }
}
