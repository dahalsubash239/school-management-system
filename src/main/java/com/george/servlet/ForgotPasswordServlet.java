package com.george.servlet;

import com.george.dao.UserDao;
import com.george.dao.impl.UserDaoImpl;
import com.george.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/forgot-password")
public class ForgotPasswordServlet extends HttpServlet {

    private UserDao userDao = new UserDaoImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("forgot-password.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("verify".equals(action)) {
            verifyUser(request, response);
        } else if ("reset".equals(action)) {
            resetPassword(request, response);
        } else {
            response.sendRedirect("login.jsp");
        }
    }

    private void verifyUser(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String phoneNumber = request.getParameter("phoneNumber");
        String email = request.getParameter("email");

        User user = userDao.findByPhone(phoneNumber);

        if (user != null && user.getEmail().equalsIgnoreCase(email)) {
            request.setAttribute("userId", user.getId());
            request.getRequestDispatcher("reset-password.jsp").forward(request, response);
        } else {
            request.setAttribute("error", "Invalid Phone Number or Email.");
            request.getRequestDispatcher("forgot-password.jsp").forward(request, response);
        }
    }

    private void resetPassword(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int userId = Integer.parseInt(request.getParameter("userId"));
        String newPassword = request.getParameter("newPassword");
        String confirmPassword = request.getParameter("confirmPassword");

        if (newPassword.equals(confirmPassword)) {
            userDao.updatePassword(userId, newPassword);
            response.sendRedirect("login.jsp?message=Password reset successful. Please login.");
        } else {
            request.setAttribute("userId", userId);
            request.setAttribute("error", "Passwords do not match.");
            request.getRequestDispatcher("reset-password.jsp").forward(request, response);
        }
    }
}
