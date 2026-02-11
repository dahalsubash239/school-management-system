package com.george.servlet;

import com.george.dao.impl.HouseDaoImpl;
import com.george.model.House;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet({ "/admin/manage-houses", "/admin/manage-houses/add", "/admin/manage-houses/edit",
        "/admin/manage-houses/delete" })
public class ManageHouseServlet extends HttpServlet {
    private HouseDaoImpl houseDao;

    @Override
    public void init() {
        houseDao = new HouseDaoImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();

        if (path.equals("/admin/manage-houses")) {
            List<House> houses = houseDao.findAll();
            request.setAttribute("houses", houses);
            request.getRequestDispatcher("/admin/manage-houses.jsp").forward(request, response);
        } else if (path.equals("/admin/manage-houses/add")) {
            request.getRequestDispatcher("/admin/add-house.jsp").forward(request, response);
        } else if (path.equals("/admin/manage-houses/edit")) {
            int id = Integer.parseInt(request.getParameter("id"));
            House house = houseDao.findById(id);
            request.setAttribute("house", house);
            request.getRequestDispatcher("/admin/edit-house.jsp").forward(request, response);
        } else if (path.equals("/admin/manage-houses/delete")) {
            int id = Integer.parseInt(request.getParameter("id"));
            houseDao.deleteById(id);
            response.sendRedirect(request.getContextPath() + "/admin/manage-houses");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();

        if (path.equals("/admin/manage-houses/add")) {
            String name = request.getParameter("name");
            House house = new House(0, name); // ID auto-gen
            houseDao.save(house);
            response.sendRedirect(request.getContextPath() + "/admin/manage-houses");
        } else if (path.equals("/admin/manage-houses/edit")) {
            int id = Integer.parseInt(request.getParameter("id"));
            String name = request.getParameter("name");
            House house = new House(id, name);
            houseDao.update(house);
            response.sendRedirect(request.getContextPath() + "/admin/manage-houses");
        }
    }
}
