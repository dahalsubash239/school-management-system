package com.george.servlet;

import com.george.dao.impl.AdmissionDaoImpl;
import com.george.dao.impl.HouseDaoImpl;
import com.george.model.AdmissionRequest;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet({ "/admin/manage-admission", "/admin/manage-admission/approve", "/admin/manage-admission/reject" })
public class ManageAdmissionServlet extends HttpServlet {
    AdmissionDaoImpl admissionDao;
    HouseDaoImpl houseDao;

    public void init() throws ServletException {
        admissionDao = new AdmissionDaoImpl();
        houseDao = new HouseDaoImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();

        if (path.equals("/admin/manage-admission/approve")) {
            String idParam = request.getParameter("id");
            if (idParam == null || !idParam.matches("\\d+")) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid ID");
                return;
            }
            int id = Integer.parseInt(idParam);
            request.setAttribute("request", admissionDao.getRequestById(id));
            request.setAttribute("houses", houseDao.findAll());
            // We need sections too, probably hardcode or fetch if SectionDao exists?
            // GradeDao has section.
            // Let's assume user enters section manually or selects from list if we had
            // logic.
            // For now, simple text input for section in JSP.

            request.getRequestDispatcher("/admin/approve-admission.jsp").forward(request, response);

        } else if (path.equals("/admin/manage-admission/reject")) {
            String idParam = request.getParameter("id");
            if (idParam == null || !idParam.matches("\\d+")) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid ID");
                return;
            }
            int id = Integer.parseInt(idParam);
            admissionDao.rejectRequest(id);
            response.sendRedirect(request.getContextPath() + "/admin/manage-admission");

        } else {
            // List pending requests
            request.setAttribute("requests", admissionDao.pendingRequest());
            request.getRequestDispatcher("/admin/manage-admission.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();

        if (path.equals("/admin/manage-admission/approve")) {
            int id = Integer.parseInt(request.getParameter("id"));
            String password = request.getParameter("password");
            String houseName = request.getParameter("houseName"); // Assuming name is passed or ID? DAO uses findByName
            // Wait, DAO 'approveRequest' takes houseName. But findByName might expect exact
            // name.
            // HouseDaoImpl.findByName(houseName).
            // Better to pass House ID if possible but DAO method signature is what it is.
            // Let's check HouseDaoImpl.findByName implementation?
            // Assuming houseName is what we send.

            String section = request.getParameter("section");

            AdmissionRequest adRequest = admissionDao.getRequestById(id);
            admissionDao.approveRequest(adRequest, password, houseName, section);

            response.sendRedirect(request.getContextPath() + "/admin/manage-admission");
        }
    }
}
