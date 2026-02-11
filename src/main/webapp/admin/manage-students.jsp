<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

        <!DOCTYPE html>
        <html lang="en">

        <head>
            <meta charset="UTF-8">
            <title>Manage Students - SMS</title>

            <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">

            <style>
                table {
                    width: 100%;
                    border-collapse: collapse;
                    margin-top: 15px;
                    background: #fff;
                }

                th,
                td {
                    border: 1px solid #ddd;
                    padding: 10px;
                    text-align: left;
                }

                th {
                    background-color: #f4f6f8;
                }

                tr:hover {
                    background-color: #f9f9f9;
                }

                .actions a {
                    margin-right: 6px;
                    text-decoration: none;
                    padding: 5px 8px;
                    border-radius: 4px;
                    font-size: 13px;
                }

                .btn-view {
                    background: #3498db;
                    color: #fff;
                }

                .btn-edit {
                    background: #f1c40f;
                    color: #000;
                }

                .btn-disable {
                    background: #e74c3c;
                    color: #fff;
                }

                .btn-enable {
                    background: #2ecc71;
                    color: #fff;
                }

                .btn-delete {
                    background: red;
                    color: #fff;
                }

                .badge {
                    padding: 4px 8px;
                    border-radius: 12px;
                    font-size: 12px;
                    color: #fff;
                }

                .badge-active {
                    background: #2ecc71;
                }

                .badge-inactive {
                    background: #e74c3c;
                }

                .filter-box {
                    display: flex;
                    gap: 10px;
                    margin-bottom: 10px;
                }

                .filter-box input,
                .filter-box select {
                    padding: 6px;
                }

                .no-data {
                    text-align: center;
                    padding: 20px;
                    color: #777;
                }
            </style>
        </head>

        <body>

            <header>
                <h1>Manage Students</h1>
                <nav>
                    <a href="${pageContext.request.contextPath}/admin/dashboard">Dashboard</a>
                    <a href="${pageContext.request.contextPath}/logout">Logout</a>
                </nav>
            </header>
            <div class="container">
                <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px;">
                    <h2>All Students</h2>
                    <a href="${pageContext.request.contextPath}/admin/manage-students/add" class="btn btn-view"
                        style="padding: 10px 20px; font-size: 16px;">+ Add New Student</a>
                </div>

                <div class="container">

                    <h2>All Students</h2>

                    <!-- 🔍 Search & Filter -->
                    <form method="get" action="${pageContext.request.contextPath}/admin/manage-students">
                        <div class="filter-box">
                            <input type="text" name="keyword" placeholder="Search by name or email"
                                value="${param.keyword}">

                            <select name="grade">
                                <option value="">All Grades</option>
                                <c:forEach var="g" items="${grades}">
                                    <option value="${g.id}" ${param.grade==g.id ? 'selected' : '' }>
                                        Grade ${g.gradeNumber} - ${g.section}
                                    </option>
                                </c:forEach>
                            </select>

                            <button type="submit">Search</button>
                        </div>
                    </form>

                    <!-- 📋 Students Table -->
                    <table>
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Name</th>
                                <th>Email</th>
                                <th>Phone</th>
                                <th>Grade</th>
                                <th>House</th>
                                <th>Status</th>
                                <th>Actions</th>
                            </tr>
                        </thead>

                        <tbody>
                            <c:choose>
                                <c:when test="${empty students}">
                                    <tr>
                                        <td colspan="8" class="no-data">No students found</td>
                                    </tr>
                                </c:when>

                                <c:otherwise>
                                    <c:forEach var="student" items="${students}">
                                        <tr>
                                            <td>${student.id}</td>
                                            <td>${student.firstName} ${student.lastName}</td>
                                            <td>${student.email}</td>
                                            <td>${student.phoneNumber}</td>
                                            <td>${student.grade.gradeNumber} - ${student.grade.section}</td>
                                            <td>${student.house.name}</td>

                                            <td>
                                                <c:choose>
                                                    <c:when test="${student.getActive() == 'active'}">
                                                        <span class="badge badge-active">Active</span>
                                                    </c:when>
                                                    <c:otherwise>
                                                        <span class="badge badge-inactive">Inactive</span>
                                                    </c:otherwise>
                                                </c:choose>
                                            </td>

                                            <td class="actions">
                                                <a class="btn-view"
                                                    href="${pageContext.request.contextPath}/admin/manage-students/view?id=${student.id}">
                                                    View
                                                </a>

                                                <a class="btn-edit"
                                                    href="${pageContext.request.contextPath}/admin/manage-students/edit?id=${student.id}">
                                                    Edit
                                                </a>

                                                <c:choose>
                                                    <c:when test="${student.getActive() == 'active'}">
                                                        <a class="btn-disable"
                                                            onclick="return confirm('Deactivate this student?')"
                                                            href="${pageContext.request.contextPath}/admin/manage-students/deactivate?id=${student.id}">
                                                            Disable
                                                        </a>
                                                    </c:when>
                                                    <c:otherwise>
                                                        <a class="btn-enable"
                                                            onclick="return confirm('Activate this student?')"
                                                            href="${pageContext.request.contextPath}/admin/manage-students/activate?id=${student.id}">
                                                            Enable
                                                        </a>
                                                    </c:otherwise>
                                                </c:choose>
                                                <a class="btn-delete" onclick="return confirm('Delete this student?')"
                                                    href="${pageContext.request.contextPath}/admin/manage-students/delete?id=${student.id}">
                                                    Delete
                                                </a>
                                            </td>

                                        </tr>
                                    </c:forEach>
                                </c:otherwise>
                            </c:choose>
                        </tbody>
                    </table>

                </div>

        </body>

        </html>