<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <!DOCTYPE html>
        <html lang="en">

        <head>
            <meta charset="UTF-8">
            <title>Exam Schedule | Teacher Panel</title>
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
                    height: 45px;
                }

                .logo h2 {
                    margin: 0;
                    font-size: 20px;
                }

                .admin-text {
                    font-size: 13px;
                    color: #64748b;
                    font-weight: 600;
                }

                .navbar .btn {
                    padding: 9px 16px;
                    background: #0b0b0b;
                    color: #fff;
                    border-radius: 6px;
                    text-decoration: none;
                }

                .navbar .btn:hover {
                    background: #f41d1d;
                }

                .dashboard {
                    display: flex;
                    min-height: calc(100vh - 80px);
                }

                .sidebar {
                    width: 250px;
                    background: #111827;
                    padding: 30px 20px;
                    box-shadow: 4px 0 15px rgba(0, 0, 0, 0.25);
                }

                .sidebar h3 {
                    color: #e5e7eb;
                    font-size: 22px;
                    font-weight: 500;
                    margin-bottom: 25px;
                    border-bottom: 1px solid #374151;
                    padding-bottom: 12px;
                }

                .sidebar a {
                    font-size: 17px;
                    display: flex;
                    align-items: center;
                    gap: 10px;
                    padding: 13px 16px;
                    margin-bottom: 12px;
                    text-decoration: none;
                    color: #cbd5f5;
                    border-radius: 10px;
                    font-weight: 500;
                    transition: all 0.25s ease;
                }

                .sidebar a:hover {
                    background: #1f2937;
                    color: #ffffff;
                    transform: translateX(4px);
                }

                .sidebar a.active {
                    background: linear-gradient(135deg, #f41d1d, #b91c1c);
                    color: #ffffff;
                    box-shadow: 0 6px 15px rgba(244, 29, 29, 0.4);
                }

                .content {
                    flex: 1;
                    padding: 40px;
                }

                .content h1 {
                    margin-bottom: 30px;
                    color: #213452;
                    margin-left: 1rem;
                }

                .table-box {
                    background: #ffffff;
                    padding: 30px;
                    border-radius: 15px;
                    box-shadow: 0 6px 15px rgba(0, 0, 0, 0.08);
                }

                table {
                    width: 100%;
                    border-collapse: collapse;
                }

                table th,
                table td {
                    padding: 14px;
                    text-align: left;
                    border-bottom: 1px solid #e2e8f0;
                }

                table th {
                    background: #f8fafc;
                    color: #2b4d84;
                }

                table tr:hover {
                    background: #f1f5f9;
                }

                footer {
                    text-align: center;
                    padding: 20px;
                    font-size: 14px;
                    color: #64748b;
                }
            </style>
        </head>

        <body>

            <div class="navbar">
                <div class="logo">
                    <img src="${pageContext.request.contextPath}/resources/schoollogo.png" alt="Logo">
                    <div>
                        <h2>St. George International School</h2>
                        <small class="admin-text">Teacher Panel</small>
                    </div>
                </div>
                <p>Welcome, ${sessionScope.user.firstName}</p>
                <a href="${pageContext.request.contextPath}/logout" class="btn">Logout</a>
            </div>

            <div class="dashboard">
                <div class="sidebar">
                    <h3>Teacher Menu</h3>
                    <a href="${pageContext.request.contextPath}/teacher/dashboard">Dashboard</a>
                    <a href="${pageContext.request.contextPath}/teacher/take-attendance">Attendance</a>
                    <a href="${pageContext.request.contextPath}/teacher/view-exams" class="active">Exams & Marks</a>
                    <a href="${pageContext.request.contextPath}/teacher/assignment">Assignments</a>
                    <a href="${pageContext.request.contextPath}/change-password">Change Password</a>
                </div>

                <div class="content">
                    <h1>Exam Schedule (${sessionScope.user.firstName}'s Subject)</h1>
                    <div class="table-box">
                        <table>
                            <thead>
                                <tr>
                                    <th>Date</th>
                                    <th>Class</th>
                                    <th>Room No</th>
                                    <th>Subject</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="exam" items="${exams}">
                                    <tr>
                                        <td>${exam.date}</td>
                                        <td>${exam.grade.gradeNumber} - ${exam.grade.section}</td>
                                        <td>${exam.grade.room}</td>
                                        <td>${exam.subject.name}</td>
                                    </tr>
                                </c:forEach>
                                <c:if test="${empty exams}">
                                    <tr>
                                        <td colspan="4" style="text-align:center;">No exams scheduled for your subject.
                                        </td>
                                    </tr>
                                </c:if>
                            </tbody>
                        </table>
                    </div>
                </div>
            </div>

            <footer>
                © 2026 St. George International School – Teacher Dashboard
            </footer>

        </body>

        </html>