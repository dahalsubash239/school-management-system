<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <!DOCTYPE html>
        <html lang="en">

        <head>
            <meta charset="UTF-8">
            <title>Admin Dashboard | St. George International School</title>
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

                /* Layout */
                .dashboard {
                    display: flex;
                    min-height: calc(100vh - 80px);
                }

                /* Sidebar */
                .sidebar {
                    width: 250px;
                    background: #111827;
                    /* dark slate */
                    padding: 30px 20px;
                    box-shadow: 4px 0 15px rgba(0, 0, 0, 0.25);
                }


                .sidebar h3 {
                    color: #e5e7eb;
                    font-size: 22px;
                    font-weight: 500;
                    margin-bottom: 25px;
                    letter-spacing: 0.5px;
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



                /* Main Content */
                .content {
                    flex: 1;
                    padding: 40px;
                }

                .content h1 {
                    margin-bottom: 30px;
                    color: #213452;
                    margin-left: 1rem;
                }

                /* Cards */
                .stats {
                    display: grid;
                    grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
                    gap: 25px;
                    margin-bottom: 40px;
                }

                .stat-card {
                    background: linear-gradient(145deg, #ffffff, #f1f5f9);
                    padding: 30px;
                    border-radius: 15px;
                    box-shadow: 0 6px 15px rgba(0, 0, 0, 0.08);
                    transition: 0.3s;
                }

                .stat-card:hover {
                    transform: translateY(-5px);
                    box-shadow: 0 12px 25px rgba(0, 0, 0, 0.15);
                }

                .stat-card h3 {
                    margin: 0;
                    font-size: 18px;
                    color: #475569;
                }

                .stat-card p {
                    margin-top: 10px;
                    font-size: 32px;
                    font-weight: bold;
                    color: #1e293b;
                }

                /* Table */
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

                /* Footer */
                footer {
                    text-align: center;
                    padding: 20px;
                    font-size: 14px;
                    color: #64748b;
                }

                @media(max-width: 768px) {
                    .dashboard {
                        flex-direction: column;
                    }

                    .sidebar {
                        width: 100%;
                        display: flex;
                        overflow-x: auto;
                    }

                    .sidebar a {
                        white-space: nowrap;
                        margin-right: 10px;
                    }
                }
            </style>
        </head>

        <body>

            <!-- Navbar -->
            <div class="navbar">
                <div class="logo">
                    <img src="${pageContext.request.contextPath}/resources/schoollogo.png" alt="Logo">
                    <div>
                        <h2>St. George International School</h2>
                        <small class="admin-text">Admin Panel</small>
                    </div>
                </div>
                <p>Welcome</p>
                <a href="${pageContext.request.contextPath}/logout" class="btn">Logout</a>
            </div>

            <!-- Dashboard -->
            <div class="dashboard">

                <!-- Sidebar -->
                <div class="sidebar">
                    <h3>Admin Menu</h3>
                    <a href="${pageContext.request.contextPath}/admin/dashboard" class="active">Dashboard</a>
                    <a href="${pageContext.request.contextPath}/admin/manage-students">Students</a>
                    <a href="${pageContext.request.contextPath}/admin/manage-teachers">Teachers</a>
                    <a href="${pageContext.request.contextPath}/admin/manage-notices">Notices</a>
                    <a href="${pageContext.request.contextPath}/admin/manage-admission">Admissions Requests</a>
                    <a href="${pageContext.request.contextPath}/admin/manage-exams">Exams</a>
                    <a href="${pageContext.request.contextPath}/admin/manage-houses">House</a>
                    <a href="${pageContext.request.contextPath}/admin/manage-grades">Grades</a>
                    <a href="${pageContext.request.contextPath}/admin/manage-subjects">Subjects</a>
                    <a href="${pageContext.request.contextPath}/change-password">Change Password</a>
                </div>

                <!-- Content -->
                <div class="content">
                    <h1>Dashboard Overview</h1>

                    <!-- Stats -->
                    <div class="stats">
                        <div class="stat-card">
                            <h3>Total Students</h3>
                            <p>${studentCount}</p>
                        </div>

                        <div class="stat-card">
                            <h3>Total Teachers</h3>
                            <p>${teacherCount}</p>
                        </div>

                        <div class="stat-card">
                            <h3>Active Notices</h3>
                            <p>${noticeCount}</p>
                        </div>

                        <div class="stat-card">
                            <h3>Pending admission Requests</h3>
                            <p>${admissionCount}</p>
                        </div>
                        <div class="stat-card">
                            <h3>Total grades</h3>
                            <p>${gradeCount}</p>
                        </div>
                        <div class="stat-card">
                            <h3>Houses</h3>
                            <p>${houseCount}</p>
                        </div>
                        <div class="stat-card">
                            <h3>Subjects</h3>
                            <p>${subjectCount}</p>
                        </div>
                        <div class="stat-card">
                            <h3>Exams</h3>
                            <p>${examCount}</p>
                        </div>

                    </div>

                    <!-- Table -->
                    <div class="table-box">
                        <h2>Recent Notices</h2>
                        <table>
                            <tr>
                                <th>Title</th>
                                <th>Date</th>
                                <th>Status</th>
                            </tr>
                            <tr>
                                <td>Exam Schedule Published</td>
                                <td>2026-02-01</td>
                                <td>Active</td>
                            </tr>
                            <tr>
                                <td>Admission Open</td>
                                <td>2026-01-25</td>
                                <td>Active</td>
                            </tr>
                            <tr>
                                <td>Holiday Notice</td>
                                <td>2026-01-15</td>
                                <td>Expired</td>
                            </tr>
                        </table>
                    </div>
                </div>
            </div>

            <footer>
                © 2026 St. George International School – Admin Dashboard
            </footer>

        </body>

        </html>