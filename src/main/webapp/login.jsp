<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <!DOCTYPE html>
        <html lang="en">

        <head>
            <meta charset="UTF-8">
            <title>Login - School Management System</title>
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
                    scroll-behavior: smooth;
                }

                /* Navbar Styles */
                .navbar {
                    background: #ffffff;
                    display: flex;
                    justify-content: space-between;
                    align-items: center;
                    padding: 15px 50px;
                    box-shadow: 0 2px 6px rgba(0, 0, 0, 0.1);
                    position: sticky;
                    top: 0;
                    z-index: 100;
                    flex: 0 0 auto;
                }

                .logo {
                    display: flex;
                    align-items: center;
                    gap: 10px;
                }

                .logo img {
                    height: 40px;
                }

                .logo h2 {
                    margin: 0;
                    font-size: 1.25rem;
                    color: #1e293b;
                }

                .nav-links a {
                    margin-left: 30px;
                    text-decoration: none;
                    color: #1e293b;
                    font-weight: 500;
                    transition: color 0.3s;
                }

                .nav-links a:hover {
                    color: #2563eb;
                }

                /* Shared Button Styles */
                .btn {
                    display: inline-block;
                    padding: 10px 18px;
                    background-color: #2563eb;
                    color: white !important;
                    /* Force override for links */
                    border: none;
                    border-radius: 6px;
                    cursor: pointer;
                    text-decoration: none;
                    font-weight: 600;
                    transition: background-color 0.3s;
                    text-align: center;
                }

                .btn:hover {
                    background-color: #1d4ed8;
                }

                /* Login Card */
                .login-container {
                    background: white;
                    padding: 40px;
                    border-radius: 12px;
                    box-shadow: 0 4px 25px rgba(0, 0, 0, 0.05);
                    width: 100%;
                    max-width: 400px;
                    margin: auto;
                    /* Centers vertically in remaining space */
                }

                .login-container h2 {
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

                /* Specific Button Style for Login Form */
                .login-container .btn {
                    width: 100%;
                    margin-top: 10px;
                    padding: 12px;
                    font-size: 1rem;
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

                /* Responsive */
                @media (max-width: 768px) {
                    .navbar {
                        padding: 15px 20px;
                        flex-direction: column;
                        gap: 15px;
                    }

                    .nav-links {
                        display: flex;
                        gap: 15px;
                        flex-wrap: wrap;
                        justify-content: center;
                    }

                    .nav-links a {
                        margin-left: 0;
                    }

                    .login-container {
                        width: 90%;
                        margin: 20px auto;
                        padding: 30px 20px;
                    }
                }
            </style>
        </head>

        <body>
            <div class="navbar">
                <div class="logo">
                    <img src="${pageContext.request.contextPath}/resources/schoollogo.png" alt="School Logo">
                    <h2>St. George International School</h2>
                </div>
                <div class="nav-links">
                    <a href="${pageContext.request.contextPath}/index.jsp">Home</a>
                    <a href="${pageContext.request.contextPath}/panel/admission.jsp">Admission</a>
                    <a href="${pageContext.request.contextPath}/panel/facilities.jsp">Facilities</a>
                    <a href="#">Contact</a>
                    <a href="${pageContext.request.contextPath}/login.jsp" class="btn">Login</a>
                </div>
            </div>
            <div class="login-container">
                <h2>Login</h2>
                <c:if test="${not empty param.error}">
                    <div class="error">
                        <c:out value="${param.error}" />
                    </div>
                </c:if>
                <form action="${pageContext.request.contextPath}/login" method="post">
                    <div class="form-group">
                        <label for="phoneNumber">Phone Number</label>
                        <input type="text" id="phoneNumber" name="phoneNumber" required>
                    </div>
                    <div class="form-group">
                        <label for="password">Password</label>
                        <input type="password" id="password" name="password" required>
                    </div>
                    <div style="text-align: right; margin-bottom: 15px;">
                        <a href="${pageContext.request.contextPath}/forgot-password"
                            style="text-decoration: none; color: #2563eb; font-size: 0.9rem;">Forgot Password?</a>
                    </div>
                    <button type="submit" class="btn">Login</button>
                </form>
            </div>
        </body>

        </html>