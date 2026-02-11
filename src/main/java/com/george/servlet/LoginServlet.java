package com.george.servlet;

import com.george.dao.impl.UserDaoImpl;
import com.george.model.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private UserDaoImpl userDao;

    @Override
    public void init() {
        userDao = new UserDaoImpl();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String phoneNumber = request.getParameter("phoneNumber");
        String password = request.getParameter("password");

        User user = userDao.findByPhone(phoneNumber);

        if (user != null && user.getPassword().equals(password)) {
            HttpSession session = request.getSession();
            session.setAttribute("user", user);
            session.setAttribute("role", user.getRole());

            String role = user.getRole();
            if ("admin".equalsIgnoreCase(role)) {
                response.sendRedirect("admin/dashboard");
            } else if ("teacher".equalsIgnoreCase(role)) {
                response.sendRedirect("teacher/dashboard");
            } else if ("student".equalsIgnoreCase(role)) {
                response.sendRedirect("student/dashboard");
            } else {
                response.sendRedirect("login.jsp?error=Unknown Role");
            }
        } else {
            response.sendRedirect("login.jsp?error=Invalid Credentials");
        }
    }
}
