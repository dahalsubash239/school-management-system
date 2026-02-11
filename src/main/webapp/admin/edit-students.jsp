<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <!DOCTYPE html>
        <html lang="en">

        <head>
            <meta charset="UTF-8">
            <title>Edit Student - SMS</title>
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
                <h1>Edit Student</h1>
                <nav>
                    <a href="${pageContext.request.contextPath}/admin/manage-students">Back to List</a>
                    <a href="${pageContext.request.contextPath}/logout">Logout</a>
                </nav>
            </header>

            <div class="container form-container">
                <form action="${pageContext.request.contextPath}/admin/manage-students/edit" method="post">
                    <input type="hidden" name="id" value="${student.id}">

                    <div class="form-group">
                        <label for="firstName">First Name *</label>
                        <input type="text" id="firstName" name="firstName" value="${student.firstName}" required>
                    </div>

                    <div class="form-group">
                        <label for="middleName">Middle Name</label>
                        <input type="text" id="middleName" name="middleName" value="${student.middleName}">
                    </div>

                    <div class="form-group">
                        <label for="lastName">Last Name *</label>
                        <input type="text" id="lastName" name="lastName" value="${student.lastName}" required>
                    </div>

                    <div class="form-group">
                        <label for="email">Email</label>
                        <input type="email" id="email" name="email" value="${student.email}">
                    </div>

                    <div class="form-group">
                        <label for="phoneNumber">Phone Number *</label>
                        <input type="text" id="phoneNumber" name="phoneNumber" value="${student.phoneNumber}" required>
                    </div>

                    <div class="form-group">
                        <label for="gender">Gender *</label>
                        <select id="gender" name="gender" required>
                            <option value="male" ${student.gender=='male' ? 'selected' : '' }>Male</option>
                            <option value="female" ${student.gender=='female' ? 'selected' : '' }>Female</option>
                            <option value="other" ${student.gender=='other' ? 'selected' : '' }>Other</option>
                        </select>
                    </div>

                    <div class="form-group">
                        <label for="gradeId">Grade (Class) *</label>
                        <select id="gradeId" name="gradeId" required>
                            <c:forEach var="grade" items="${grades}">
                                <option value="${grade.id}" ${student.grade.id==grade.id ? 'selected' : '' }>Grade
                                    ${grade.gradeNumber} - ${grade.section}</option>
                            </c:forEach>
                        </select>
                    </div>

                    <div class="form-group">
                        <label for="houseId">House *</label>
                        <select id="houseId" name="houseId" required>
                            <c:forEach var="house" items="${houses}">
                                <option value="${house.houseId}" ${student.house.houseId==house.houseId ? 'selected'
                                    : '' }>${house.name}</option>
                            </c:forEach>
                        </select>
                    </div>

                    <div class="form-actions">
                        <a href="${pageContext.request.contextPath}/admin/manage-students"
                            class="btn btn-cancel">Cancel</a>
                        <button type="submit" class="btn">Update Student</button>
                    </div>
                </form>
            </div>
        </body>

        </html>