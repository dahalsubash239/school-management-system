<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <!DOCTYPE html>
        <html lang="en">

        <head>
            <meta charset="UTF-8">
            <title>Edit Teacher - SMS</title>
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
                <h1>Edit Teacher</h1>
                <nav>
                    <a href="${pageContext.request.contextPath}/admin/manage-teachers">Back to List</a>
                    <a href="${pageContext.request.contextPath}/logout">Logout</a>
                </nav>
            </header>

            <div class="container form-container">
                <form action="${pageContext.request.contextPath}/admin/manage-teachers/edit" method="post">
                    <input type="hidden" name="id" value="${teacher.id}">

                    <div class="form-group">
                        <label for="firstName">First Name *</label>
                        <input type="text" id="firstName" name="firstName" value="${teacher.firstName}" required>
                    </div>

                    <div class="form-group">
                        <label for="middleName">Middle Name</label>
                        <input type="text" id="middleName" name="middleName" value="${teacher.middleName}">
                    </div>

                    <div class="form-group">
                        <label for="lastName">Last Name *</label>
                        <input type="text" id="lastName" name="lastName" value="${teacher.lastName}" required>
                    </div>

                    <div class="form-group">
                        <label for="email">Email</label>
                        <input type="email" id="email" name="email" value="${teacher.email}">
                    </div>

                    <div class="form-group">
                        <label for="phoneNumber">Phone Number *</label>
                        <input type="text" id="phoneNumber" name="phoneNumber" value="${teacher.phoneNumber}" required>
                    </div>

                    <div class="form-group">
                        <label for="gender">Gender *</label>
                        <select id="gender" name="gender" required>
                            <option value="" disabled>Select Gender</option>
                            <option value="male" ${teacher.gender=='male' ? 'selected' : '' }>Male</option>
                            <option value="female" ${teacher.gender=='female' ? 'selected' : '' }>Female</option>
                            <option value="other" ${teacher.gender=='other' ? 'selected' : '' }>Other</option>
                        </select>
                    </div>

                    <div class="form-group">
                        <label for="password">Password (Leave blank to keep current)</label>
                        <input type="password" id="password" name="password" placeholder="********">
                    </div>

                    <div class="form-group">
                        <label for="qualification">Qualification</label>
                        <input type="text" id="qualification" name="qualification" value="${teacher.qualification}">
                    </div>

                    <div class="form-group">
                        <label for="subjectId">Subject *</label>
                        <select id="subjectId" name="subjectId" required>
                            <option value="" disabled>Select Subject</option>
                            <c:forEach var="subject" items="${subjects}">
                                <option value="${subject.subjectId}" ${teacher.subject.subjectId==subject.subjectId
                                    ? 'selected' : '' }>
                                    ${subject.name} (${subject.subjectCode})
                                </option>
                            </c:forEach>
                        </select>
                    </div>

                    <div class="form-actions">
                        <a href="${pageContext.request.contextPath}/admin/manage-teachers"
                            class="btn btn-cancel">Cancel</a>
                        <button type="submit" class="btn">Update Teacher</button>
                    </div>
                </form>
            </div>
        </body>

        </html>