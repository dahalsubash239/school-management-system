<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <%@ include file="../header.jsp" %>
            <!DOCTYPE html>
            <html>

            <head>
                <title>My Marks</title>
                <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
            </head>

            <body>
                <div class="container mt-5">
                    <h2>My Marks</h2>
                    <table class="table table-bordered">
                        <thead>
                            <tr>
                                <th>Date</th>
                                <th>Subject</th>
                                <th>Full Marks</th>
                                <th>Pass Marks</th>
                                <th>Obtained Marks</th>
                                <th>Result</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="mark" items="${marks}">
                                <tr>
                                    <td>${mark.exam.date}</td>
                                    <td>${mark.exam.subject.name}</td>
                                    <td>${mark.exam.subject.fullMarks}</td>
                                    <td>${mark.exam.subject.passMarks}</td>
                                    <td>${mark.mark}</td>
                                    <td>
                                        <c:choose>
                                            <c:when test="${mark.mark >= mark.exam.subject.passMarks}">
                                                <span class="text-success">Pass</span>
                                            </c:when>
                                            <c:otherwise>
                                                <span class="text-danger">Fail</span>
                                            </c:otherwise>
                                        </c:choose>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                    <a href="${pageContext.request.contextPath}/student/dashboard" class="btn btn-secondary">Back to
                        Dashboard</a>
                </div>
            </body>

            </html>