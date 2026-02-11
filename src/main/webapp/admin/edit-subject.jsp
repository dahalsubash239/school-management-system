<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <!DOCTYPE html>
        <html lang="en">

        <head>
            <meta charset="UTF-8">
            <title>Edit Subject - SMS</title>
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
                <h1>Edit Subject</h1>
                <nav>
                    <a href="${pageContext.request.contextPath}/admin/manage-subjects">Back to List</a>
                    <a href="${pageContext.request.contextPath}/logout">Logout</a>
                </nav>
            </header>

            <div class="container form-container">
                <form action="${pageContext.request.contextPath}/admin/manage-subjects/edit" method="post">
                    <input type="hidden" name="id" value="${subject.subjectId}">

                    <div class="form-group">
                        <label for="name">Subject Name *</label>
                        <input type="text" id="name" name="name" value="${subject.name}" required>
                    </div>

                    <div class="form-group">
                        <label for="code">Subject Code *</label>
                        <input type="text" id="code" name="code" value="${subject.subjectCode}" required>
                    </div>

                    <div class="form-group">
                        <label for="fullMarks">Full Marks *</label>
                        <input type="number" id="fullMarks" name="fullMarks" value="${subject.fullMarks}" required>
                    </div>

                    <div class="form-group">
                        <label for="passMarks">Pass Marks *</label>
                        <input type="number" id="passMarks" name="passMarks" value="${subject.passMarks}" required>
                    </div>

                    <div class="form-actions">
                        <a href="${pageContext.request.contextPath}/admin/manage-subjects"
                            class="btn btn-cancel">Cancel</a>
                        <button type="submit" class="btn">Update Subject</button>
                    </div>
                </form>
            </div>
        </body>

        </html>