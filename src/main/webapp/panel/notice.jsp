<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <!DOCTYPE html>
        <html lang="en">

        <head>
            <meta charset="UTF-8">
            <title>Notices | St. George International School</title>
            <meta name="viewport" content="width=device-width, initial-scale=1.0">

            <style>
                * {
                    box-sizing: border-box;
                    font-family: Arial, sans-serif;
                }

                body {
                    margin: 0;
                    background: #f4f6f9;
                    color: #1e293b;
                }

                /* Navbar */
                .navbar {
                    background: #ffffff;
                    display: flex;
                    justify-content: space-between;
                    align-items: center;
                    padding: 15px 50px;
                    box-shadow: 0 2px 6px rgba(0, 0, 0, 0.1);
                    position: sticky;
                    top: 0;
                    z-index: 100;
                }

                .logo {
                    display: flex;
                    align-items: center;
                    gap: 10px;
                }

                .logo img {
                    height: 50px;
                }

                .logo h2 {
                    margin: 0;
                    font-size: 20px;
                }

                .nav-links a {
                    margin-left: 60px;
                    font-size: 18px;
                    text-decoration: none;
                    color: #1e293b;
                    font-weight: 500;
                }


                .nav-links a:not(.btn):hover {
                    color: #e41515;
                }

                /* Button */
                .nav-links .btn {
                    display: inline-block;
                    padding: 9px 16px;
                    background: #0b0b0b;
                    color: #ffffff;
                    border-radius: 6px;
                    text-decoration: none;
                    transition: all 0.3s ease;
                }

                .nav-links .btn:hover {
                    background: #f41d1d;
                    transform: translateY(-3px);
                    box-shadow: 0 6px 12px rgba(0, 0, 0, 0.2);
                    color: #fff;
                    /* ensure text stays white */
                }


                /* Header */
                .page-header {
                    background: #5e5b5b;
                    color: #fff;
                    padding: 40px 60px;
                }

                .page-header h1 {
                    margin: 0;
                }

                /* Section */
                .section {
                    padding: 60px;
                    background: #fff;
                    min-height: 400px;
                    /* Placeholder height */
                }

                .section h2 {
                    text-align: center;
                    margin-bottom: 40px;
                }

                /* Footer */
                footer {
                    background: #1e293b;
                    color: #cbd5f5;
                    padding: 40px 60px;
                }

                footer .footer-grid {
                    display: grid;
                    grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
                    gap: 30px;
                }

                footer h3 {
                    color: #fff;
                }

                footer a {
                    color: #cbd5f5;
                    text-decoration: none;
                    display: block;
                    margin: 5px 0;
                }

                footer a:hover {
                    color: #fff;
                }

                .copyright {
                    text-align: center;
                    margin-top: 30px;
                    font-size: 14px;
                }
                  table {
                    width: 100%;
                    border-collapse: collapse;
                    margin-top: 20px;
                }

                th,
                td {
                    border: 1px solid #ddd;
                    padding: 8px;
                    text-align: left;
                }

                th {
                    background-color: #f2f2f2;
                }
            </style>
        </head>

        <body>

            <!-- Navbar -->
            <div class="navbar">
                <div class="logo">
                    <img src="${pageContext.request.contextPath}/resources/schoollogo.png" alt="School Logo">
                    <h2>St. George International School</h2>
                </div>
                <div class="nav-links">
                    <a href="${pageContext.request.contextPath}/index.jsp">Home</a>
                    <a href="${pageContext.request.contextPath}/panel/admission.jsp">Admission</a>
                    <a href="${pageContext.request.contextPath}/panel/facilities.jsp">Facilities</a>
                    <a href="${pageContext.request.contextPath}/notice">Notices</a>
                    <a href="#contact">Contact</a>
                    <a href="${pageContext.request.contextPath}/login.jsp" class="btn">Login</a>
                </div>
            </div>

            <!-- Header -->
            <div class="page-header">
                <h1>Important Notices</h1>
                <p>Stay updated with the latest school announcements</p>
            </div>

            <!-- Notice Section -->
            <section class="section">
                <h2>Recent Announcements</h2>
            <table>
            <thead>
                <tr>
                <th>Title</th>
                <th>Explanation</th>
                </tr>
            </thead>
            <tbody>
                 <c:forEach var="notice" items="${notices}">
                     <tr>
                        <td>${notice.title}</td>
                        <td>${notice.explanation}</td>
                     </tr>
                 </c:forEach>
            </tbody>
            </table>
                <!-- Dynamic notice content would go here -->
            </section>

            <!-- Footer -->
            <footer>
                <div class="footer-grid">
                    <div>
                        <h3>About School</h3>
                        <p>
                            St. George International School is a reputed higher secondary
                            institution providing quality education in Nepal.
                        </p>
                    </div>
                    <div>
                        <h3>Quick Links</h3>
                        <a href="${pageContext.request.contextPath}/panel/admission.jsp">Admission</a>
                        <a href="${pageContext.request.contextPath}/notice">Notice</a>
                        <a href="${pageContext.request.contextPath}/panel/facilities.jsp">Facilities</a>
                    </div>
                    <div>
                        <h3 id="contact">Contact</h3>
                        <p>Kathmandu, Nepal</p>
                        <p>Phone:01-4518200</p>
                        <p>Email: stgeorgeints@gmail.com</p>
                    </div>
                </div>

                <div class="copyright">
                    © 2026 St. George International School. All Rights Reserved.
                </div>
            </footer>

        </body>

        </html>