<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <!DOCTYPE html>
        <html lang="en">

        <head>
            <meta charset="UTF-8">
            <title>Approve Admission - SMS</title>
            <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
            <style>
                .form-container {
                    max-width: 600px;
                    margin: 0 auto;
                }

                .form-group {
                    margin-bottom: 15px;
                }

                .form-group label {
                    display: block;
                    margin-bottom: 5px;
                    font-weight: bold;
                }

                .form-group input,
                .form-group select {
                    width: 100%;
                    padding: 10px;
                    border: 1px solid #ccc;
                    border-radius: 4px;
                    box-sizing: border-box;
                }

                .info-group {
                    background: #f8f9fa;
                    padding: 10px;
                    margin-bottom: 15px;
                    border-radius: 4px;
                }

                .form-actions {
                    text-align: right;
                    margin-top: 20px;
                }

                .btn-cancel {
                    background-color: #6c757d;
                    margin-right: 10px;
                }

                .btn-cancel:hover {
                    background-color: #5a6268;
                }
            </style>
        </head>

        <body>
            <header>
                <h1>Approve Admission</h1>
                <nav>
                    <a href="${pageContext.request.contextPath}/admin/manage-admission">Back to List</a>
                    <a href="${pageContext.request.contextPath}/logout">Logout</a>
                </nav>
            </header>

            <div class="container form-container">

                <div class="info-group">
                    <h3>Applicant Details</h3>
                    <p><strong>Name:</strong> ${request.firstName} ${request.lastName}</p>
                    <p><strong>Applying For Class:</strong> ${request.classApplied}</p>
                    <p><strong>Email:</strong> ${request.email}</p>
                </div>

                <form action="${pageContext.request.contextPath}/admin/manage-admission/approve" method="post">
                    <input type="hidden" name="id" value="${request.id}">

                    <div class="form-group">
                        <label for="password">Assign Password *</label>
                        <input type="password" id="password" name="password" required>
                    </div>

                    <div class="form-group">
                        <label for="houseName">Assign House *</label>
                        <select id="houseName" name="houseName" required>
                            <option value="" disabled selected>Select House</option>
                            <c:forEach var="house" items="${houses}">
                                <option value="${house.name}">${house.name}</option>
                            </c:forEach>
                        </select>
                    </div>

                    <div class="form-group">
                        <label for="section">Assign Section *</label>
                        <select id="section" name="section" required>
                            <option value="A">A</option>
                            <option value="B">B</option>
                            <option value="C">C</option>
                        </select>
                    </div>

                    <div class="form-actions">
                        <a href="${pageContext.request.contextPath}/admin/manage-admission"
                            class="btn btn-cancel">Cancel</a>
                        <button type="submit" class="btn">Confirm Approval</button>
                    </div>
                </form>
            </div>
        </body>

        </html>