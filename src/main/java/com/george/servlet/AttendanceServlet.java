package com.george.servlet;

import com.george.dao.impl.AttendanceDaoImpl;
import com.george.dao.impl.GradeDaoImpl;
import com.george.dao.impl.StudentDaoImpl;
import com.george.model.Attendance;

import com.george.model.Student;
import com.george.model.Student;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;

@WebServlet("/teacher/take-attendance")
public class AttendanceServlet extends HttpServlet {
    private AttendanceDaoImpl attendanceDao;
    private StudentDaoImpl studentDao;
    private GradeDaoImpl gradeDao;

    @Override
    public void init() {
        attendanceDao = new AttendanceDaoImpl();
        studentDao = new StudentDaoImpl();
        gradeDao = new GradeDaoImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();
        HttpSession session = request.getSession();

        if (path.equals("/teacher/take-attendance")) {
            // Initial load just shows grade/date selector?
            // Or if gradeId and date are provided in query params, show the list.
            String gradeIdStr = request.getParameter("gradeId");
            String date = request.getParameter("date");

            request.setAttribute("grades", gradeDao.findAll());

            if (gradeIdStr != null && date != null) {
                int gradeId = Integer.parseInt(gradeIdStr);

                // Fetch existing attendance
                List<Attendance> existingAttendance = attendanceDao.findByDateAndGrade(date, gradeId);

                // Fetch all students in grade
                List<Student> allStudents = studentDao.findAll();
                List<Student> classStudents = new ArrayList<>();
                for (Student s : allStudents) {
                    if (s.getGrade().getId() == gradeId) {
                        classStudents.add(s);
                    }
                }

                request.setAttribute("existingAttendance", existingAttendance);
                request.setAttribute("students", classStudents);
                request.setAttribute("selectedGradeId", gradeId);
                request.setAttribute("selectedDate", date);
            }

            request.getRequestDispatcher("/teacher/take-attendance.jsp").forward(request, response);
        }

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();

        if (path.equals("/teacher/take-attendance")) {
            int gradeId = Integer.parseInt(request.getParameter("gradeId"));
            String date = request.getParameter("date");

            // Iterate all students in that grade to save/update attendance
            List<Student> allStudents = studentDao.findAll();
            for (Student s : allStudents) {
                if (s.getGrade().getId() == gradeId) {
                    boolean isPresent = request.getParameter("present_" + s.getId()) != null;

                    // Check if record exists logic is complicated to do efficiently per student
                    // here
                    // without a `findByStudentAndDate` method.
                    // But we have `findByDateAndGrade` list.
                    List<Attendance> existingList = attendanceDao.findByDateAndGrade(date, gradeId);
                    Attendance existingRecord = null;
                    for (Attendance a : existingList) {
                        if (a.getStudent().getId() == s.getId()) {
                            existingRecord = a;
                            break;
                        }
                    }

                    if (existingRecord != null) {
                        attendanceDao.setPresent(existingRecord.getId(), isPresent); // Needs getId() on Attendance?
                        // Attendance model has `getId`.
                    } else {
                        // Create new
                        Attendance newAtt = new Attendance(0, s, date, isPresent);
                        attendanceDao.save(newAtt);
                    }
                }
            }
            response.sendRedirect(request.getContextPath() + "/teacher/take-attendance?gradeId=" + gradeId + "&date="
                    + date + "&success=true");
        }
    }
}
