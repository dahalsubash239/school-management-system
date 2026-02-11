package com.george.servlet;

import com.george.dao.AssignmentDao;
import com.george.dao.GradeDao;
import com.george.dao.SubjectDao;
import com.george.dao.impl.AssignmentDaoImpl;
import com.george.dao.impl.GradeDaoImpl;
import com.george.dao.impl.SubjectDaoImpl;
import com.george.model.Assignment;
import com.george.model.Grade;
import com.george.model.Subject;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/teacher/assignment")
public class AssignmentServlet extends HttpServlet {

    private AssignmentDao assignmentDao = new AssignmentDaoImpl();
    private GradeDao gradeDao = new GradeDaoImpl();
    private SubjectDao subjectDao = new SubjectDaoImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) {
            action = "list";
        }

        switch (action) {
            case "new":
                showNewForm(request, response);
                break;
            case "delete":
                deleteAssignment(request, response);
                break;
            case "list":
            default:
                listAssignments(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("insert".equals(action)) {
            insertAssignment(request, response);
        } else {
            listAssignments(request, response);
        }
    }

    private void listAssignments(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        com.george.model.User user = (com.george.model.User) request.getSession().getAttribute("user");
        List<Assignment> listAssignments;

        if (user != null && "Teacher".equalsIgnoreCase(user.getRole())) {
            com.george.dao.impl.TeacherDaoImpl teacherDao = new com.george.dao.impl.TeacherDaoImpl();
            com.george.model.Teacher teacher = teacherDao.findById(user.getId());
            if (teacher != null && teacher.getSubject() != null) {
                listAssignments = assignmentDao.findBySubject(teacher.getSubject().getSubjectId());
            } else {
                listAssignments = assignmentDao.findAll(); // Fallback or empty list
            }
        } else {
            listAssignments = assignmentDao.findAll();
        }

        request.setAttribute("listAssignments", listAssignments);
        RequestDispatcher dispatcher = request.getRequestDispatcher("view-assignments.jsp");
        dispatcher.forward(request, response);
    }

    private void showNewForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        com.george.model.User user = (com.george.model.User) request.getSession().getAttribute("user");
        List<Grade> grades = gradeDao.findAll();
        List<Subject> subjects;

        if (user != null && "Teacher".equalsIgnoreCase(user.getRole())) {
            com.george.dao.impl.TeacherDaoImpl teacherDao = new com.george.dao.impl.TeacherDaoImpl();
            com.george.model.Teacher teacher = teacherDao.findById(user.getId());
            if (teacher != null && teacher.getSubject() != null) {
                subjects = java.util.Collections.singletonList(teacher.getSubject());
            } else {
                subjects = subjectDao.findAll();
            }
        } else {
            subjects = subjectDao.findAll();
        }

        request.setAttribute("grades", grades);
        request.setAttribute("subjects", subjects);
        RequestDispatcher dispatcher = request.getRequestDispatcher("add-assignment.jsp");
        dispatcher.forward(request, response);
    }

    private void insertAssignment(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String title = request.getParameter("title");
        String description = request.getParameter("description");
        String deadline = request.getParameter("deadline");
        int gradeId = Integer.parseInt(request.getParameter("gradeId"));
        int subjectId = Integer.parseInt(request.getParameter("subjectId"));

        com.george.model.User user = (com.george.model.User) request.getSession().getAttribute("user");
        if (user != null && "Teacher".equalsIgnoreCase(user.getRole())) {
            com.george.dao.impl.TeacherDaoImpl teacherDao = new com.george.dao.impl.TeacherDaoImpl();
            com.george.model.Teacher teacher = teacherDao.findById(user.getId());
            if (teacher != null && teacher.getSubject() != null) {
                // Force the subject to be the teacher's subject
                subjectId = teacher.getSubject().getSubjectId();
            }
        }

        Grade grade = new GradeDaoImpl().findById(gradeId);
        Subject subject = new SubjectDaoImpl().findById(subjectId);

        Assignment newAssignment = new Assignment(0, title, description, deadline, grade, subject);
        assignmentDao.save(newAssignment);
        response.sendRedirect("assignment?action=list");
    }

    private void deleteAssignment(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        assignmentDao.delete(id);
        response.sendRedirect("assignment?action=list");
    }
}
