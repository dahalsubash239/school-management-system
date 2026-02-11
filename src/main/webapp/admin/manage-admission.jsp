<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <!DOCTYPE html>
        <html lang="en">

        <head>
            <meta charset="UTF-8">
            <title>Manage Admissions - SMS</title>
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

                .btn-approve {
                    background: #2ecc71;
                    color: #fff;
                }

                .btn-reject {
                    background: #e74c3c;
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
                <h1>Manage Admissions</h1>
                <nav>
                    <a href="${pageContext.request.contextPath}/admin/dashboard">Dashboard</a>
                    <a href="${pageContext.request.contextPath}/logout">Logout</a>
                </nav>
            </header>
            <div class="container">
                <h2>Pending Admission Requests</h2>

                <div class="container">

                    <table>
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Name</th>
                                <th>Class Applied</th>
                                <th>Prev School</th>
                                <th>Contact</th>
                                <th>Details</th>
                                <th>Actions</th>
                            </tr>
                        </thead>

                        <tbody>
                            <c:choose>
                                <c:when test="${empty requests}">
                                    <tr>
                                        <td colspan="7" class="no-data">No pending admission requests</td>
                                    </tr>
                                </c:when>

                                <c:otherwise>
                                    <c:forEach var="req" items="${requests}">
                                        <tr>
                                            <td>${req.id}</td>
                                            <td>${req.firstName} ${req.lastName}</td>
                                            <td>${req.classApplied}</td>
                                            <td>${req.previousSchool}</td>
                                            <td>${req.mobile}</td>
                                            <td>
                                                <!-- Could add a view modal or separate page, for now showing basics -->
                                                Parent: ${req.parentName}<br>
                                                Address: ${req.address}
                                            </td>

                                            <td class="actions">
                                                <a class="btn-approve"
                                                    href="${pageContext.request.contextPath}/admin/manage-admission/approve?id=${req.id}">
                                                    Approve
                                                </a>
                                                <a class="btn-reject"
                                                    onclick="return confirm('Reject this application?')"
                                                    href="${pageContext.request.contextPath}/admin/manage-admission/reject?id=${req.id}">
                                                    Reject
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