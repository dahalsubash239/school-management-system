<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <!DOCTYPE html>
        <html lang="en">

        <head>
            <meta charset="UTF-8">
            <title>Edit Exam - SMS</title>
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
                <h1>Edit Exam</h1>
                <nav>
                    <a href="${pageContext.request.contextPath}/admin/manage-exams">Back to List</a>
                    <a href="${pageContext.request.contextPath}/logout">Logout</a>
                </nav>
            </header>

            <div class="container form-container">
                <form action="${pageContext.request.contextPath}/admin/manage-exams/edit" method="post">
                    <input type="hidden" name="id" value="${exam.id}">

                    <div class="form-group">
                        <label for="date">Date *</label>
                        <input type="date" id="date" name="date" value="${exam.date}" required>
                    </div>

                    <div class="form-group">
                        <label for="subjectId">Subject *</label>
                        <select id="subjectId" name="subjectId" required>
                            <option value="" disabled>Select Subject</option>
                            <c:forEach var="subject" items="${subjects}">
                                <option value="${subject.subjectId}" ${exam.subject.subjectId==subject.subjectId
                                    ? 'selected' : '' }>
                                    ${subject.name} (${subject.subjectCode})
                                </option>
                            </c:forEach>
                        </select>
                    </div>

                    <div class="form-group">
                        <label for="gradeId">Class/Grade *</label>
                        <select id="gradeId" name="gradeId" required>
                            <option value="" disabled>Select Grade</option>
                            <c:forEach var="grade" items="${grades}">
                                <option value="${grade.id}" ${exam.grade.id==grade.id ? 'selected' : '' }>
                                    Class ${grade.gradeNumber} - ${grade.section}
                                </option>
                            </c:forEach>
                        </select>
                    </div>

                    <div class="form-actions">
                        <a href="${pageContext.request.contextPath}/admin/manage-exams"
                            class="btn btn-cancel">Cancel</a>
                        <button type="submit" class="btn">Update Exam</button>
                    </div>
                </form>
            </div>
        </body>

        </html>