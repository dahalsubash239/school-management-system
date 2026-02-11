<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <!DOCTYPE html>
        <html lang="en">

        <head>
            <meta charset="UTF-8">
            <title>Manage Houses - SMS</title>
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
                <h1>Manage Houses</h1>
                <nav>
                    <a href="${pageContext.request.contextPath}/admin/dashboard">Dashboard</a>
                    <a href="${pageContext.request.contextPath}/logout">Logout</a>
                </nav>
            </header>
            <div class="container">
                <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px;">
                    <h2>All Houses</h2>
                    <a href="${pageContext.request.contextPath}/admin/manage-houses/add" class="btn btn-view"
                        style="padding: 10px 20px; font-size: 16px;">+ Add New House</a>
                </div>

                <div class="container">

                    <table>
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>House Name</th>
                                <th>Actions</th>
                            </tr>
                        </thead>

                        <tbody>
                            <c:choose>
                                <c:when test="${empty houses}">
                                    <tr>
                                        <td colspan="3" class="no-data">No houses found</td>
                                    </tr>
                                </c:when>

                                <c:otherwise>
                                    <c:forEach var="house" items="${houses}">
                                        <tr>
                                            <td>${house.houseId}</td>
                                            <td>${house.name}</td>

                                            <td class="actions">
                                                <a class="btn-edit"
                                                    href="${pageContext.request.contextPath}/admin/manage-houses/edit?id=${house.houseId}">
                                                    Edit
                                                </a>
                                                <a class="btn-delete" onclick="return confirm('Delete this house?')"
                                                    href="${pageContext.request.contextPath}/admin/manage-houses/delete?id=${house.houseId}">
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