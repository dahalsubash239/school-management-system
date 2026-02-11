package com.george.servlet;

import com.george.dao.impl.NoticeDaoImpl;
import com.george.model.Notice;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
@WebServlet("/notice")
public class NoticeServlet extends HttpServlet{
    private NoticeDaoImpl noticeDao;

    @Override
    public void init() throws ServletException {
        noticeDao = new NoticeDaoImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        ArrayList<Notice> notices = noticeDao.findAll();
        request.setAttribute("notices", notices);
        request.getRequestDispatcher("/panel/notice.jsp")
                .forward(request, response);
    }
}
