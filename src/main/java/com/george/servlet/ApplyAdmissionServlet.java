package com.george.servlet;

import com.george.dao.impl.AdmissionDaoImpl;
import com.george.model.AdmissionRequest;
import javax.servlet.ServletException;
import java.io.IOException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import static com.george.util.ValidationUtil.*;

@WebServlet("/applyAdmission")
public class ApplyAdmissionServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String firstName = request.getParameter("firstName");
        String middleName = normalize(request.getParameter("middleName"));
        String lastName = request.getParameter("lastName");
        String dob = request.getParameter("dob");
        String gender = request.getParameter("gender");
        if (gender == null || gender.trim().isEmpty()) {
            response.sendRedirect("panel/applyadmission.jsp?message=Invalid gender");
            return;
        }
        int appliedClass = Integer.parseInt(request.getParameter("appliedClass"));
        String previousSchool = normalize(request.getParameter("previousSchool"));
        String passedClass = normalize(request.getParameter("passedClass"));
        String parentName = normalize(request.getParameter("parent"));
        String mobile = request.getParameter("mobile");
        if (!isValidMobile(mobile)) {
            response.sendRedirect("panel/applyadmission.jsp?Message=Invalid Mobile");
            return;
        }
        String email = request.getParameter("email");
        if (!isValidEmail(email)) {
            response.sendRedirect("panel/applyadmission.jsp?Message=Invalid Email");
            return;
        }
        String address = request.getParameter("address");
        AdmissionDaoImpl admissionDao = new AdmissionDaoImpl();
        AdmissionRequest admissionRequest = new AdmissionRequest(0, firstName, middleName, lastName, dob, gender,
                appliedClass, previousSchool, passedClass, parentName, mobile, email, address, "pending");
        boolean successful = admissionDao.save(admissionRequest);
        if (successful) {
            response.sendRedirect("index.jsp?message=Submission Successful");
        } else {
            response.sendRedirect("panel/applyadmission.jsp?Message=Submission Unsuccessful");
        }
    }

}
