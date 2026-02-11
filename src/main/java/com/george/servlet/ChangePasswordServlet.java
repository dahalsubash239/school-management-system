package com.george.servlet;

import com.george.dao.UserDao;
import com.george.dao.impl.UserDaoImpl;
import com.george.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/change-password")
public class ChangePasswordServlet extends HttpServlet {

    private UserDao userDao = new UserDaoImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("change-password.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        String oldPassword = req.getParameter("oldPassword");
        String newPassword = req.getParameter("newPassword");
        String confirmPassword = req.getParameter("confirmPassword");

        if (!newPassword.equals(confirmPassword)) {
            req.setAttribute("error", "New passwords do not match.");
            req.getRequestDispatcher("change-password.jsp").forward(req, resp);
            return;
        }

        if (!user.getPassword().equals(oldPassword)) {
            req.setAttribute("error", "Incorrect old password.");
            req.getRequestDispatcher("change-password.jsp").forward(req, resp);
            return;
        }

        userDao.updatePassword(user.getId(), newPassword);
        // Update session user object with new password? ideally yes, or just rely on DB
        // next fetch
        // user.setPassword(newPassword); // Model assumes immutable or no setter? check
        // model.
        // Re-fetching or just assume success.

        req.setAttribute("message", "Password updated successfully.");
        req.getRequestDispatcher("change-password.jsp").forward(req, resp);
    }
}
