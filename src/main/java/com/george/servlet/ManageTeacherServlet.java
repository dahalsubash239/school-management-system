package com.george.servlet;

import com.george.dao.impl.SubjectDaoImpl;
import com.george.dao.impl.TeacherDaoImpl;
import com.george.model.Subject;
import com.george.model.Teacher;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet({ "/admin/manage-teachers", "/admin/manage-teachers/view", "/admin/manage-teachers/edit",
        "/admin/manage-teachers/add", "/admin/manage-teachers/activate", "/admin/manage-teachers/deactivate",
        "/admin/manage-teachers/delete" })
public class ManageTeacherServlet extends HttpServlet {
    TeacherDaoImpl teacherDao;
    SubjectDaoImpl subjectDao;

    public void init() throws ServletException {
        teacherDao = new TeacherDaoImpl();
        subjectDao = new SubjectDaoImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();

        if (path.equals("/admin/manage-teachers/add")) {
            request.setAttribute("subjects", subjectDao.findAll());
            request.getRequestDispatcher("/admin/add-teacher.jsp").forward(request, response);

        } else if (path.equals("/admin/manage-teachers/view")) {
            String idParam = request.getParameter("id");
            if (idParam == null || !idParam.matches("\\d+")) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid ID");
                return;
            }
            int id = Integer.parseInt(idParam);
            request.setAttribute("teacher", teacherDao.findById(id));
            request.getRequestDispatcher("/admin/view-teacher.jsp").forward(request, response);

        } else if (path.equals("/admin/manage-teachers/edit")) {
            String idParam = request.getParameter("id");
            if (idParam == null || !idParam.matches("\\d+")) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid ID");
                return;
            }
            int id = Integer.parseInt(idParam);
            request.setAttribute("teacher", teacherDao.findById(id));
            request.setAttribute("subjects", subjectDao.findAll());
            request.getRequestDispatcher("/admin/edit-teacher.jsp").forward(request, response);

        } else if (path.equals("/admin/manage-teachers/activate")) {
            String idParam = request.getParameter("id");
            if (idParam == null || !idParam.matches("\\d+")) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid ID");
                return;
            }
            int id = Integer.parseInt(idParam);
            teacherDao.setActive(teacherDao.findById(id));
            response.sendRedirect(request.getContextPath() + "/admin/manage-teachers");

        } else if (path.equals("/admin/manage-teachers/deactivate")) {
            String idParam = request.getParameter("id");
            if (idParam == null || !idParam.matches("\\d+")) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid ID");
                return;
            }
            int id = Integer.parseInt(idParam);
            teacherDao.setInactive(teacherDao.findById(id));
            response.sendRedirect(request.getContextPath() + "/admin/manage-teachers");

        } else if (path.equals("/admin/manage-teachers/delete")) {
            String idParam = request.getParameter("id");
            if (idParam == null || !idParam.matches("\\d+")) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid ID");
                return;
            }
            int id = Integer.parseInt(idParam);
            teacherDao.deleteById(id);
            response.sendRedirect(request.getContextPath() + "/admin/manage-teachers");

        } else {
            // List all teachers
            request.setAttribute("teachers", teacherDao.findAll());
            request.getRequestDispatcher("/admin/manage-teachers.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();

        if (path.equals("/admin/manage-teachers/add")) {
            String firstName = request.getParameter("firstName");
            String middleName = request.getParameter("middleName");
            String lastName = request.getParameter("lastName");
            String email = request.getParameter("email");
            String phoneNumber = request.getParameter("phoneNumber");
            String gender = request.getParameter("gender");
            String password = request.getParameter("password");
            String qualification = request.getParameter("qualification");
            int subjectId = Integer.parseInt(request.getParameter("subjectId"));

            Subject subject = new Subject(subjectId, null, 0, 0, null); // Only ID needed for save

            Teacher teacher = new Teacher(subject, qualification, 0, firstName, middleName, lastName, email, gender,
                    phoneNumber,
                    password, "teacher", "Active");

            teacherDao.save(teacher);
            response.sendRedirect(request.getContextPath() + "/admin/manage-teachers");

        } else if (path.equals("/admin/manage-teachers/edit")) {
            int id = Integer.parseInt(request.getParameter("id"));
            String firstName = request.getParameter("firstName");
            String middleName = request.getParameter("middleName");
            String lastName = request.getParameter("lastName");
            String email = request.getParameter("email");
            String phoneNumber = request.getParameter("phoneNumber");
            String gender = request.getParameter("gender");
            String qualification = request.getParameter("qualification");
            int subjectId = Integer.parseInt(request.getParameter("subjectId"));

            String password = request.getParameter("password");
            Teacher existing = teacherDao.findById(id);

            if (password == null || password.isEmpty()) {
                password = existing.getPassword();
            }

            Subject subject = new Subject(subjectId, null, 0, 0, null);

            Teacher teacher = new Teacher(subject, qualification, id, firstName, middleName, lastName, email, gender,
                    phoneNumber,
                    password, "teacher", existing.getActive()); // Preserve active status

            teacherDao.update(teacher);
            response.sendRedirect(request.getContextPath() + "/admin/manage-teachers");
        }
    }
}
