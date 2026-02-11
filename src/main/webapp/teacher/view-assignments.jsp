<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <!DOCTYPE html>
        <html lang="en">

        <head>
            <meta charset="UTF-8">
            <title>Manage Assignments | Teacher Panel</title>
            <meta name="viewport" content="width=device-width, initial-scale=1.0">
            <!-- Reuse style from dashboard -->
            <style>
                /* Reuse dashboard CSS manually or link if extracted. For now, inline to ensure consistency without external file dependency issues in this context */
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

                .btn-action {
                    padding: 5px 10px;
                    border-radius: 4px;
                    color: white;
                    text-decoration: none;
                    font-size: 12px;
                    margin-right: 5px;
                }

                .btn-edit {
                    background-color: #f59e0b;
                }

                .btn-delete {
                    background-color: #ef4444;
                }

                .btn-add {
                    background-color: #10b981;
                    padding: 10px 20px;
                    text-decoration: none;
                    color: white;
                    border-radius: 5px;
                    display: inline-block;
                    margin-bottom: 20px;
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
                    <a href="${pageContext.request.contextPath}/teacher/view-exams">Exams & Marks</a>
                    <a href="${pageContext.request.contextPath}/teacher/assignment" class="active">Assignments</a>
                </div>

                <div class="content">
                    <h1>Manage Assignments</h1>
                    <a href="${pageContext.request.contextPath}/teacher/assignment?action=new" class="btn-add">+ Create
                        New Assignment</a>

                    <div class="table-box">
                        <table>
                            <thead>
                                <tr>
                                    <th>Title</th>
                                    <th>Description</th>
                                    <th>Subject</th>
                                    <th>Class</th>
                                    <th>Deadline</th>
                                    <th>Actions</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="assignment" items="${listAssignments}">
                                    <tr>
                                        <td>${assignment.title}</td>
                                        <td>${assignment.description}</td>
                                        <td>${assignment.subject.name}</td>
                                        <td>${assignment.grade.gradeNumber} - ${assignment.grade.section}</td>
                                        <td>${assignment.deadline}</td>
                                        <td>
                                            <a href="${pageContext.request.contextPath}/teacher/assignment?action=delete&id=${assignment.id}"
                                                class="btn-action btn-delete"
                                                onclick="return confirm('Are you sure?')">Delete</a>
                                        </td>
                                    </tr>
                                </c:forEach>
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