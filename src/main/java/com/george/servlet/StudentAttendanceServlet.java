package com.george.servlet;

import com.george.dao.AttendanceDao;
import com.george.dao.impl.AttendanceDaoImpl;
import com.george.model.Attendance;
import com.george.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/student/view-attendance")
public class StudentAttendanceServlet extends HttpServlet {

    private AttendanceDao attendanceDao = new AttendanceDaoImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user != null && "Student".equalsIgnoreCase(user.getRole())) {
            List<Attendance> attendanceList = attendanceDao.findByStudent(user.getId());
            request.setAttribute("attendanceList", attendanceList);
        }

        request.getRequestDispatcher("view-attendance.jsp").forward(request, response);
    }
}
