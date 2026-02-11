<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <!DOCTYPE html>
        <html lang="en">

        <head>
            <meta charset="UTF-8">
            <title>Manage Teachers - SMS</title>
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
                <h1>Manage Teachers</h1>
                <nav>
                    <a href="${pageContext.request.contextPath}/admin/dashboard">Dashboard</a>
                    <a href="${pageContext.request.contextPath}/logout">Logout</a>
                </nav>
            </header>
            <div class="container">
                <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px;">
                    <h2>All Teachers</h2>
                    <a href="${pageContext.request.contextPath}/admin/manage-teachers/add" class="btn btn-view"
                        style="padding: 10px 20px; font-size: 16px;">+ Add New Teacher</a>
                </div>

                <div class="container">

                    <!-- 📋 Teachers Table -->
                    <table>
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Name</th>
                                <th>Email</th>
                                <th>Phone</th>
                                <th>Subject</th>
                                <th>Qualification</th>
                                <th>Status</th>
                                <th>Actions</th>
                            </tr>
                        </thead>

                        <tbody>
                            <c:choose>
                                <c:when test="${empty teachers}">
                                    <tr>
                                        <td colspan="8" class="no-data">No teachers found</td>
                                    </tr>
                                </c:when>

                                <c:otherwise>
                                    <c:forEach var="teacher" items="${teachers}">
                                        <tr>
                                            <td>${teacher.id}</td>
                                            <td>${teacher.firstName} ${teacher.lastName}</td>
                                            <td>${teacher.email}</td>
                                            <td>${teacher.phoneNumber}</td>
                                            <td>${teacher.subject.name}</td>
                                            <td>${teacher.qualification}</td>

                                            <td>
                                                <c:choose>
                                                    <c:when
                                                        test="${teacher.active == 'Active' || teacher.active == 'active'}">
                                                        <span class="badge badge-active">Active</span>
                                                    </c:when>
                                                    <c:otherwise>
                                                        <span class="badge badge-inactive">Inactive</span>
                                                    </c:otherwise>
                                                </c:choose>
                                            </td>

                                            <td class="actions">
                                                <a class="btn-view"
                                                    href="${pageContext.request.contextPath}/admin/manage-teachers/view?id=${teacher.id}">
                                                    View
                                                </a>

                                                <a class="btn-edit"
                                                    href="${pageContext.request.contextPath}/admin/manage-teachers/edit?id=${teacher.id}">
                                                    Edit
                                                </a>

                                                <c:choose>
                                                    <c:when
                                                        test="${teacher.active == 'Active' || teacher.active == 'active'}">
                                                        <a class="btn-disable"
                                                            onclick="return confirm('Deactivate this teacher?')"
                                                            href="${pageContext.request.contextPath}/admin/manage-teachers/deactivate?id=${teacher.id}">
                                                            Disable
                                                        </a>
                                                    </c:when>
                                                    <c:otherwise>
                                                        <a class="btn-enable"
                                                            onclick="return confirm('Activate this teacher?')"
                                                            href="${pageContext.request.contextPath}/admin/manage-teachers/activate?id=${teacher.id}">
                                                            Enable
                                                        </a>
                                                    </c:otherwise>
                                                </c:choose>
                                                <a class="btn-delete" onclick="return confirm('Delete this teacher?')"
                                                    href="${pageContext.request.contextPath}/admin/manage-teachers/delete?id=${teacher.id}">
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