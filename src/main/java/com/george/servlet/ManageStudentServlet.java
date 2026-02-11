package com.george.servlet;

import com.george.dao.impl.GradeDaoImpl;
import com.george.dao.impl.HouseDaoImpl;
import com.george.dao.impl.StudentDaoImpl;
import com.george.model.Grade;
import com.george.model.House;
import com.george.model.Student;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet({ "/admin/manage-students", "/admin/manage-students/view", "/admin/manage-students/edit",
        "/admin/manage-students/add", "/admin/manage-students/activate", "/admin/manage-students/deactivate",
        "/admin/manage-students/delete" })
public class ManageStudentServlet extends HttpServlet {
    StudentDaoImpl studentDao;
    GradeDaoImpl gradeDao;
    HouseDaoImpl houseDao;

    public void init() throws ServletException {
        studentDao = new StudentDaoImpl();
        gradeDao = new GradeDaoImpl();
        houseDao = new HouseDaoImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();

        if (path.equals("/admin/manage-students/add")) {
            request.setAttribute("grades", gradeDao.findAll());
            request.setAttribute("houses", houseDao.findAll());
            request.getRequestDispatcher("/admin/add-student.jsp").forward(request, response);

        } else if (path.equals("/admin/manage-students/view")) {
            String idParam = request.getParameter("id");
            if (idParam == null || !idParam.matches("\\d+")) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid ID");
                return;
            }
            int id = Integer.parseInt(idParam);
            request.setAttribute("student", studentDao.findStudentById(id));
            request.getRequestDispatcher("/admin/view-students.jsp").forward(request, response);

        } else if (path.equals("/admin/manage-students/edit")) {
            String idParam = request.getParameter("id");
            if (idParam == null || !idParam.matches("\\d+")) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid ID");
                return;
            }
            int id = Integer.parseInt(idParam);
            request.setAttribute("student", studentDao.findStudentById(id));
            request.setAttribute("grades", gradeDao.findAll());
            request.setAttribute("houses", houseDao.findAll());
            request.getRequestDispatcher("/admin/edit-students.jsp").forward(request, response);

        } else if (path.equals("/admin/manage-students/activate")) {
            String idParam = request.getParameter("id");
            if (idParam == null || !idParam.matches("\\d+")) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid ID");
                return;
            }
            int id = Integer.parseInt(idParam);
            studentDao.setActive(studentDao.findStudentById(id));
            response.sendRedirect(request.getContextPath() + "/admin/manage-students");

        } else if (path.equals("/admin/manage-students/deactivate")) {
            String idParam = request.getParameter("id");
            if (idParam == null || !idParam.matches("\\d+")) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid ID");
                return;
            }
            int id = Integer.parseInt(idParam);
            studentDao.setInactive(studentDao.findStudentById(id));
            response.sendRedirect(request.getContextPath() + "/admin/manage-students");

        } else if (path.equals("/admin/manage-students/delete")) {
            String idParam = request.getParameter("id");
            if (idParam == null || !idParam.matches("\\d+")) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid ID");
                return;
            }
            int id = Integer.parseInt(idParam);
            studentDao.deleteById(id);
            response.sendRedirect(request.getContextPath() + "/admin/manage-students");

        } else {
            String keyword = request.getParameter("keyword");
            request.setAttribute("grades", gradeDao.findAll()); // For filter dropdown
            if (keyword != null && !keyword.trim().isEmpty()) {
                request.setAttribute("students", studentDao.searchStudents(keyword));
            } else {
                request.setAttribute("students", studentDao.findAll());
            }
            request.getRequestDispatcher("/admin/manage-students.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();

        if (path.equals("/admin/manage-students/add")) {
            String firstName = request.getParameter("firstName");
            String middleName = request.getParameter("middleName");
            String lastName = request.getParameter("lastName");
            String email = request.getParameter("email");
            String phoneNumber = request.getParameter("phoneNumber");
            String gender = request.getParameter("gender");
            String password = request.getParameter("password");
            int gradeId = Integer.parseInt(request.getParameter("gradeId"));
            int houseId = Integer.parseInt(request.getParameter("houseId"));

            House house = new House(houseId, null); // Name not needed for save
            Grade grade = new Grade(gradeId, 0, 0, null); // Other fields not needed

            // ID is 0 for new student, user_id, etc. handled by DAO
            Student student = new Student(house, grade, 0, firstName, middleName, lastName, email, gender, phoneNumber,
                    password, "student", "Active");

            studentDao.save(student);
            response.sendRedirect(request.getContextPath() + "/admin/manage-students");

        } else if (path.equals("/admin/manage-students/edit")) {
            int id = Integer.parseInt(request.getParameter("id"));
            String firstName = request.getParameter("firstName");
            String middleName = request.getParameter("middleName");
            String lastName = request.getParameter("lastName");
            String email = request.getParameter("email");
            String phoneNumber = request.getParameter("phoneNumber");
            String gender = request.getParameter("gender");
            // Password might be null if not changed, for now assume it's passed or handle
            // logic
            // Ideally we check if password is empty and don't update it, but DAO updates
            // everything.
            // For now let's assume password is required or handled.
            // Better: fetch existing student to keep password if null?
            // User request is simple improvement, let's just get parameter.
            // If password field is empty in form, it sends empty string.
            // We should probably check.

            // Re-fetch logic for password preservation or handle in DAO?
            // DAO updates all fields.
            // Let's implement simple update:

            String password = request.getParameter("password");
            int gradeId = Integer.parseInt(request.getParameter("gradeId"));
            int houseId = Integer.parseInt(request.getParameter("houseId"));

            Student existing = studentDao.findStudentById(id);
            if (password == null || password.isEmpty()) {
                password = existing.getPassword();
            }

            House house = new House(houseId, null);
            Grade grade = new Grade(gradeId, 0, 0, null);

            Student student = new Student(house, grade, id, firstName, middleName, lastName, email, gender, phoneNumber,
                    password, "student", existing.getActive());
            studentDao.update(student);

            response.sendRedirect(request.getContextPath() + "/admin/manage-students");
        }
    }
}