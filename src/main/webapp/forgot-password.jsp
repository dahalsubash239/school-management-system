<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <!DOCTYPE html>
        <html lang="en">

        <head>
            <meta charset="UTF-8">
            <title>Forgot Password - School Management System</title>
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
                    margin-bottom: 20px;
                    color: #1e293b;
                }

                .form-group {
                    margin-bottom: 20px;
                }

                .form-group label {
                    display: block;
                    margin-bottom: 8px;
                    color: #64748b;
                    font-weight: 500;
                }

                .form-group input {
                    width: 100%;
                    padding: 12px;
                    border: 1px solid #cbd5e1;
                    border-radius: 8px;
                    transition: all 0.3s;
                }

                .form-group input:focus {
                    outline: none;
                    border-color: #2563eb;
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
                    border: 1px solid #fecaca;
                }

                .back-link {
                    display: block;
                    text-align: center;
                    margin-top: 20px;
                    color: #64748b;
                    text-decoration: none;
                }

                .back-link:hover {
                    color: #2563eb;
                    text-decoration: underline;
                }
            </style>
        </head>

        <body>
            <div class="container">
                <h2>Forgot Password</h2>
                <p style="text-align: center; color: #64748b; margin-bottom: 20px;">Enter your registered phone number
                    and email to reset your password.</p>

                <c:if test="${not empty error}">
                    <div class="error">${error}</div>
                </c:if>

                <form action="${pageContext.request.contextPath}/forgot-password" method="post">
                    <input type="hidden" name="action" value="verify">
                    <div class="form-group">
                        <label for="phoneNumber">Phone Number</label>
                        <input type="text" id="phoneNumber" name="phoneNumber" required>
                    </div>
                    <div class="form-group">
                        <label for="email">Email</label>
                        <input type="email" id="email" name="email" required>
                    </div>
                    <button type="submit" class="btn">Verify & Reset</button>
                </form>
                <a href="${pageContext.request.contextPath}/login.jsp" class="back-link">Back to Login</a>
            </div>
        </body>

        </html>