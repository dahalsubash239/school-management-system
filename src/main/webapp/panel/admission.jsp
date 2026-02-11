<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <!DOCTYPE html>
        <html>

        <head>
            <title>School Admission</title>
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

                .main {
                    margin: 0 auto;
                    max-width: 1200px;
                    padding: 0;
                }

                .section {
                    background: #fff;
                    margin-top: 20px;
                    padding: 25px;
                    border-radius: 10px;
                    box-shadow: 0 4px 10px rgba(0, 0, 0, 0.08);
                }

                .section h3 {
                    margin-top: 0;
                    color: #1e293b;
                }

                .info-grid {
                    display: grid;
                    grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
                    gap: 20px;
                    margin-top: 15px;
                }

                .info-box {
                    background: #f8fafc;
                    padding: 15px;
                    border-radius: 8px;
                    border-left: 4px solid #2563eb;
                }

                table {
                    width: 100%;
                    border-collapse: collapse;
                    margin-top: 15px;
                }

                th,
                td {
                    padding: 14px;
                    border-bottom: 1px solid #e5e7eb;
                    text-align: left;
                }

                th {
                    background: #f1f5f9;
                }

                tr:hover {
                    background: #f9fafb;
                }

                .note {
                    margin-top: 15px;
                    background: #eff6ff;
                    padding: 15px;
                    border-radius: 8px;
                    color: #1e40af;
                }

                .section a {
                    display: inline-block;
                    margin-top: 20px;
                    margin-left: 32rem;
                    padding: 15px 29px;
                    background: #e80909;
                    color: #fff;
                    border-radius: 6px;
                    text-decoration: none;
                    }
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

            <div class="main">
                <!-- Admission Overview -->
                <div class="section">
                    <h3>Admission Overview</h3>
                    <p>
                        Our school welcomes students from Nursery to +2 .
                        We focus on academic excellence, discipline, and overall personality development.
                    </p>

                    <div class="info-grid">
                        <div class="info-box">
                            <strong>Classes Offered</strong>
                            <p>Nursery to +2</p>
                        </div>
                        <div class="info-box">
                            <strong>Admission Period</strong>
                            <p>April – June</p>
                        </div>
                        <div class="info-box">
                            <strong>Medium</strong>
                            <p>English</p>
                        </div>
                        <div class="info-box">
                            <strong>Location</strong>
                            <p>Kathmandu, Nepal</p>
                        </div>
                    </div>
                </div>

                <!-- Admission Requirements -->
                <div class="section">
                    <h3>Admission Requirements</h3>
                    <table>
                        <tr>
                            <th>Class</th>
                            <th>Age Criteria</th>
                            <th>Documents Required</th>
                        </tr>
                        <tr>
                            <td>Nursery – KG</td>
                            <td>3 – 5 Years</td>
                            <td>Birth Certificate, Photos</td>
                        </tr>
                        <tr>
                            <td>Grade 1 – 5</td>
                            <td>6 – 10 Years</td>
                            <td>Birth Certificate, Previous Report Card</td>
                        </tr>
                        <tr>
                            <td>Grade 6 – 10</td>
                            <td>11 – 15 Years</td>
                            <td>Birth Certificate, Previous Report Card</td>
                        </tr>
                        <tr>
                            <td>Grade 11 – 12</td>
                            <td>16 – 22 Years</td>
                            <td>Birth Certificate, SEE Report Cards</td>
                        </tr>
                    </table>
                </div>

                <!-- Admission Process -->
                <div class="section">
                    <h3>Admission Process</h3>
                    <ol>
                        <li>Fill out the admission inquiry form</li>
                        <li>Submit required documents</li>
                        <li>Entrance assessment (if applicable)</li>
                        <li>Interview with parents</li>
                        <li>Confirmation and fee submission</li>
                    </ol>

                    <a href="applyadmission.jsp">Apply for Admission</a>
                    <div class="note">
                        📌 <strong>Note:</strong> Admission is granted based on seat availability and assessment
                        results.
                    </div>


                </div>
            </div>
            <!-- Footer -->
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
                        <a href="${pageContext.request.contextPath}/notice">Notices</a>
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