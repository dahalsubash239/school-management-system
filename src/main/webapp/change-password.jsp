<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <!DOCTYPE html>
        <html lang="en">

        <head>
            <meta charset="UTF-8">
            <title>Change Password - School Management System</title>
            <style>
                * {
                    box-sizing: border-box;
                }

                body {
                    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
                    margin: 0;
                    background-color: #f4f6f9;
                    color: #333;
                    min-height: 100vh;
                    display: flex;
                    flex-direction: column;
                    align-items: center;
                    justify-content: center;
                }

                .container {
                    background: white;
                    padding: 40px;
                    border-radius: 12px;
                    box-shadow: 0 4px 25px rgba(0, 0, 0, 0.05);
                    width: 100%;
                    max-width: 400px;
                }

                h2 {
                    text-align: center;
                    margin-bottom: 30px;
                    color: #1e293b;
                    font-size: 1.8rem;
                    margin-top: 0;
                }

                .form-group {
                    margin-bottom: 20px;
                }

                .form-group label {
                    display: block;
                    margin-bottom: 8px;
                    color: #64748b;
                    font-weight: 500;
                    font-size: 0.9rem;
                }

                .form-group input {
                    width: 100%;
                    padding: 12px;
                    border: 1px solid #cbd5e1;
                    border-radius: 8px;
                    font-size: 1rem;
                    transition: all 0.3s;
                    background-color: #f8fafc;
                }

                .form-group input:focus {
                    outline: none;
                    border-color: #2563eb;
                    background-color: #fff;
                    box-shadow: 0 0 0 3px rgba(37, 99, 235, 0.1);
                }

                .btn {
                    width: 100%;
                    padding: 12px;
                    background-color: #2563eb;
                    color: white;
                    border: none;
                    border-radius: 6px;
                    cursor: pointer;
                    font-weight: 600;
                    font-size: 1rem;
                    transition: background-color 0.3s;
                }

                .btn:hover {
                    background-color: #1d4ed8;
                }

                .error {
                    background-color: #fee2e2;
                    color: #b91c1c;
                    padding: 12px;
                    border-radius: 6px;
                    text-align: center;
                    margin-bottom: 20px;
                    font-size: 0.9rem;
                    border: 1px solid #fecaca;
                }

                .success {
                    background-color: #d1fae5;
                    color: #065f46;
                    padding: 12px;
                    border-radius: 6px;
                    text-align: center;
                    margin-bottom: 20px;
                    font-size: 0.9rem;
                    border: 1px solid #a7f3d0;
                }

                .back-link {
                    display: block;
                    text-align: center;
                    margin-top: 20px;
                    color: #64748b;
                    text-decoration: none;
                    font-size: 0.9rem;
                }

                .back-link:hover {
                    color: #2563eb;
                    text-decoration: underline;
                }
            </style>
        </head>

        <body>

            <div class="container">
                <h2>Change Password</h2>

                <c:if test="${not empty error}">
                    <div class="error">${error}</div>
                </c:if>
                <c:if test="${not empty message}">
                    <div class="success">${message}</div>
                </c:if>

                <form action="${pageContext.request.contextPath}/change-password" method="post">
                    <div class="form-group">
                        <label for="oldPassword">Old Password</label>
                        <input type="password" id="oldPassword" name="oldPassword" required>
                    </div>
                    <div class="form-group">
                        <label for="newPassword">New Password</label>
                        <input type="password" id="newPassword" name="newPassword" required>
                    </div>
                    <div class="form-group">
                        <label for="confirmPassword">Confirm New Password</label>
                        <input type="password" id="confirmPassword" name="confirmPassword" required>
                    </div>
                    <button type="submit" class="btn">Update Password</button>
                </form>

                <c:choose>
                    <c:when test="${sessionScope.user.role == 'Teacher'}">
                        <a href="${pageContext.request.contextPath}/teacher/dashboard" class="btn"
                            style="margin-top: 10px; background-color: #64748b;">Back to Dashboard</a>
                    </c:when>
                    <c:when test="${sessionScope.user.role == 'Admin'}">
                        <a href="${pageContext.request.contextPath}/admin/dashboard" class="btn"
                            style="margin-top: 10px; background-color: #64748b;">Back to Dashboard</a>
                    </c:when>
                    <c:when test="${sessionScope.user.role == 'Student'}">
                        <a href="${pageContext.request.contextPath}/student/dashboard.jsp" class="btn"
                            style="margin-top: 10px; background-color: #64748b;">Back to Dashboard</a>
                    </c:when>
                    <c:otherwise>
                        <a href="${pageContext.request.contextPath}/index.jsp" class="btn"
                            style="margin-top: 10px; background-color: #64748b;">Back to Home</a>
                    </c:otherwise>
                </c:choose>
            </div>

        </body>

        </html>