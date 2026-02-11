<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <!DOCTYPE html>
        <html lang="en">

        <head>
            <meta charset="UTF-8">
            <title>Edit Grade - SMS</title>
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
                <h1>Edit Grade</h1>
                <nav>
                    <a href="${pageContext.request.contextPath}/admin/manage-grades">Back to List</a>
                    <a href="${pageContext.request.contextPath}/logout">Logout</a>
                </nav>
            </header>

            <div class="container form-container">
                <form action="${pageContext.request.contextPath}/admin/manage-grades/edit" method="post">
                    <input type="hidden" name="id" value="${grade.id}">

                    <div class="form-group">
                        <label for="gradeNumber">Grade Number *</label>
                        <input type="number" id="gradeNumber" name="gradeNumber" value="${grade.gradeNumber}" required>
                    </div>

                    <div class="form-group">
                        <label for="room">Room Number *</label>
                        <input type="number" id="room" name="room" value="${grade.room}" required>
                    </div>

                    <div class="form-group">
                        <label for="section">Section *</label>
                        <input type="text" id="section" name="section" value="${grade.section}" required>
                    </div>

                    <div class="form-actions">
                        <a href="${pageContext.request.contextPath}/admin/manage-grades"
                            class="btn btn-cancel">Cancel</a>
                        <button type="submit" class="btn">Update Grade</button>
                    </div>
                </form>
            </div>
        </body>

        </html>