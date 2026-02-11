package com.george.servlet;

import com.george.dao.impl.ExamDaoImpl;
import com.george.dao.impl.MarkDaoImpl;
import com.george.dao.impl.StudentDaoImpl;
import com.george.model.Exam;
import com.george.model.Mark;
import com.george.model.Student;
import com.george.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet({ "/teacher/add-marks", "/student/view-marks" })
public class MarkServlet extends HttpServlet {
    private MarkDaoImpl markDao;
    private ExamDaoImpl examDao;
    private StudentDaoImpl studentDao;

    @Override
    public void init() {
        markDao = new MarkDaoImpl();
        examDao = new ExamDaoImpl();
        studentDao = new StudentDaoImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (path.equals("/teacher/view-exams")) {
            List<Exam> exams = examDao.findAll();
            request.setAttribute("exams", exams);
            request.getRequestDispatcher("/teacher/view-exams.jsp").forward(request, response);
        } else if (path.equals("/teacher/add-marks")) {
            int examId = Integer.parseInt(request.getParameter("examId"));
            // We need to list students for this exam's grade/class
            // Exam -> Grade.
            // But ExamDaoImpl.findAll populates Grade.
            // We can fetch the specific exam or just iterate.
            // Optimally, we fetch the exam.
            // ExamDaoImpl doesn't have findById properly exposed? It does
            // `getSubjectByDate` but not `findById`.
            // Wait, I didn't add `findById` to ExamDaoImpl! I only added `delete`.
            // Actually I added it in Step 83 (replacement)? No, Step 83 was replace which
            // failed or I didn't verify.
            // Let's assume I need to find the exam.
            // I'll iterate findAll for now or simpler: just pass examId and let JSP logic
            // handle if needed,
            // BUT we need the GradeID to fetch students of that class.

            List<Exam> exams = examDao.findAll();
            Exam targetExam = null;
            for (Exam e : exams) {
                if (e.getId() == examId) {
                    targetExam = e;
                    break;
                }
            }

            if (targetExam != null) {
                // Find students in this grade
                // StudentDaoImpl has `findAll` but filtering by grade?
                // It has `findAll` which returns all students.
                // We should filter manually or add `findByGrade`.
                // Let's filter manually for simplicity.
                List<Student> allStudents = studentDao.findAll();
                List<Student> classStudents = new java.util.ArrayList<>();
                for (Student s : allStudents) {
                    if (s.getGrade().getId() == targetExam.getGrade().getId()) {
                        classStudents.add(s);
                    }
                }

                // Checks if marks already exist
                List<Mark> existingMarks = markDao.getMarksByExam(examId);

                request.setAttribute("exam", targetExam);
                request.setAttribute("students", classStudents);
                request.setAttribute("existingMarks", existingMarks);
                request.getRequestDispatcher("/teacher/add-marks.jsp").forward(request, response);
            } else {
                response.sendRedirect("view-exams");
            }

        } else if (path.equals("/student/view-marks")) {
            // Get marks for this student
            if (user != null && "student".equalsIgnoreCase(user.getRole())) {
                // We need to find the Student object for this User.
                // StudentDaoImpl.findStudentById takes ID. Is it UserID or StudentID?
                // StudentDaoImpl.save uses generated keys for user_id.
                // findStudentById query: "WHERE u.id = ?". So it takes UserID.
                Student student = studentDao.findStudentById(user.getId());

                // MarkDaoImpl needs getMarksByStudent?
                // It has `getMark(student, exam)`.
                // It doesn't have `getMarksByStudent`.
                // I should add it or just fetch all exams and get marks for each.
                // Fetching all exams is easier.
                List<Exam> allExams = examDao.findAll();
                List<Mark> studentMarks = new java.util.ArrayList<>();

                for (Exam e : allExams) {
                    Mark m = markDao.getMark(student, e);
                    if (m != null) {
                        studentMarks.add(m);
                    }
                }
                request.setAttribute("marks", studentMarks);
                request.getRequestDispatcher("/student/view-marks.jsp").forward(request, response);
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();

        if (path.equals("/teacher/add-marks")) {
            int examId = Integer.parseInt(request.getParameter("examId"));
            // Iterate over parameters
            // We expect inputs like "mark_studentId"

            // We need to re-fetch the students to know which ones to look for
            // Or just iterate request params.
            // Simpler: iterate request params.

            // We also need the Exam object.
            List<Exam> exams = examDao.findAll();
            Exam targetExam = null;
            for (Exam e : exams) {
                if (e.getId() == examId) {
                    targetExam = e;
                    break;
                }
            }

            java.util.Enumeration<String> params = request.getParameterNames();
            while (params.hasMoreElements()) {
                String param = params.nextElement();
                if (param.startsWith("mark_")) {
                    int studentId = Integer.parseInt(param.substring(5)); // "mark_123" -> 123
                    double obtained = Double.parseDouble(request.getParameter(param));

                    // Check if mark exists
                    // We need Student object.
                    Student s = studentDao.findStudentById(studentId); // This takes UserID.
                    // Wait, the student list on JSP will likely use Student(User) ID.

                    Mark existing = markDao.getMark(s, targetExam);
                    if (existing != null) {
                        markDao.changeObtainedMark(obtained, s.getId(), examId);
                    } else {
                        // Mark constructor: Mark(Student student, Exam exam, double obtainedMarks,
                        // Subject subject)
                        // Wait, Step 123 content for MarkDaoImpl.save shows:
                        // ps.setInt(4, mark.getSubject().getSubjectId());
                        // Mark.java (Step 52):
                        // public Mark(Student student,Exam exam, double obtainedMarks)
                        // public Subject getSubject(){ return getExam().getSubject(); }
                        // So the constructor only needs Student, Exam, Obtained. Subject is derived
                        // from Exam.

                        Mark newMark = new Mark(s, targetExam, obtained);
                        markDao.save(newMark);
                    }
                }
            }
            response.sendRedirect(request.getContextPath() + "/teacher/add-marks?examId=" + examId + "&success=true");
        }
    }
}
