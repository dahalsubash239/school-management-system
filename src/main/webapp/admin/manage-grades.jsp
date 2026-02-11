<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <!DOCTYPE html>
        <html lang="en">

        <head>
            <meta charset="UTF-8">
            <title>Manage Grades - SMS</title>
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

                .btn-delete {
                    background: red;
                    color: #fff;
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
                <h1>Manage Grades</h1>
                <nav>
                    <a href="${pageContext.request.contextPath}/admin/dashboard">Dashboard</a>
                    <a href="${pageContext.request.contextPath}/logout">Logout</a>
                </nav>
            </header>
            <div class="container">
                <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px;">
                    <h2>All Grades</h2>
                    <a href="${pageContext.request.contextPath}/admin/manage-grades/add" class="btn btn-view"
                        style="padding: 10px 20px; font-size: 16px;">+ Add New Grade</a>
                </div>

                <div class="container">

                    <table>
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Grade Number</th>
                                <th>Room Number</th>
                                <th>Section</th>
                                <th>Actions</th>
                            </tr>
                        </thead>

                        <tbody>
                            <c:choose>
                                <c:when test="${empty grades}">
                                    <tr>
                                        <td colspan="5" class="no-data">No grades found</td>
                                    </tr>
                                </c:when>

                                <c:otherwise>
                                    <c:forEach var="grade" items="${grades}">
                                        <tr>
                                            <td>${grade.id}</td>
                                            <td>${grade.gradeNumber}</td>
                                            <td>${grade.room}</td>
                                            <td>${grade.section}</td>

                                            <td class="actions">
                                                <a class="btn-edit"
                                                    href="${pageContext.request.contextPath}/admin/manage-grades/edit?id=${grade.id}">
                                                    Edit
                                                </a>
                                                <a class="btn-delete" onclick="return confirm('Delete this grade?')"
                                                    href="${pageContext.request.contextPath}/admin/manage-grades/delete?id=${grade.id}">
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
            </div>
        </body>

        </html>