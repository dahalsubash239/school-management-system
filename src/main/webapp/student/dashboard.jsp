<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <!DOCTYPE html>
        <html lang="en">

        <head>
            <meta charset="UTF-8">
            <title>Student Dashboard | St. George International School</title>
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

                .cards-container {
                    display: grid;
                    grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
                    gap: 20px;
                }

                .card {
                    background: white;
                    padding: 25px;
                    border-radius: 12px;
                    box-shadow: 0 4px 10px rgba(0, 0, 0, 0.05);
                    transition: transform 0.2s;
                }

                .card:hover {
                    transform: translateY(-5px);
                }

                .card h3 {
                    margin-top: 0;
                    color: #334155;
                }

                .card p {
                    color: #64748b;
                    margin-bottom: 20px;
                }

                .card .btn-link {
                    display: inline-block;
                    padding: 8px 15px;
                    background: #e2e8f0;
                    color: #1e293b;
                    text-decoration: none;
                    border-radius: 6px;
                    font-weight: 500;
                }

                .card .btn-link:hover {
                    background: #cbd5e1;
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
                        <small class="admin-text">Student Panel</small>
                    </div>
                </div>
                <p>Welcome, ${sessionScope.user.firstName}</p>
                <a href="${pageContext.request.contextPath}/logout" class="btn">Logout</a>
            </div>

            <div class="dashboard">
                <div class="sidebar">
                    <h3>Student Menu</h3>
                    <a href="${pageContext.request.contextPath}/student/dashboard" class="active">Dashboard</a>
                    <a href="${pageContext.request.contextPath}/student/assignments">Assignments</a>
                    <a href="${pageContext.request.contextPath}/student/notices">Notices</a>
                    <a href="${pageContext.request.contextPath}/student/view-attendance">Attendance</a>
                    <a href="${pageContext.request.contextPath}/student/view-exams">Exams</a>
                    <a href="${pageContext.request.contextPath}/change-password">Change Password</a>
                </div>

                <div class="content">
                    <h1>Welcome Back, ${sessionScope.user.firstName}!</h1>

                    <div class="cards-container">
                        <div class="card">
                            <h3>Assignments</h3>
                            <p>View your pending and completed assignments.</p>
                            <a href="${pageContext.request.contextPath}/student/assignments" class="btn-link">View
                                Assignments</a>
                        </div>

                        <div class="card">
                            <h3>Notices</h3>
                            <p>Check the latest school announcements.</p>
                            <a href="${pageContext.request.contextPath}/student/notices" class="btn-link">View
                                Notices</a>
                        </div>

                        <div class="card">
                            <h3>Attendance</h3>
                            <p>Track your daily attendance record.</p>
                            <a href="${pageContext.request.contextPath}/student/view-attendance" class="btn-link">Check
                                Attendance</a>
                        </div>

                        <div class="card">
                            <h3>Exams</h3>
                            <p>View your exam schedule.</p>
                            <a href="${pageContext.request.contextPath}/student/view-exams" class="btn-link">View
                                Exams</a>
                        </div>

                        <div class="card">
                            <h3>Profile</h3>
                            <p>Manage your account settings.</p>
                            <a href="${pageContext.request.contextPath}/change-password" class="btn-link">Change
                                Password</a>
                        </div>
                    </div>
                </div>
            </div>

            <footer>
                © 2026 St. George International School – Student Dashboard
            </footer>

        </body>

        </html>