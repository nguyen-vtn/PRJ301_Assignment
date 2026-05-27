<%-- 
    Document   : report-absence
    Created on : 25 thg 5, 2026, 01:16:25
    Author     : Vuong Nguyen
--%>

<%@page import="model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    User currentUser = (User) session.getAttribute("user");

    if (currentUser == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }

    String studentID = request.getParameter("studentID");
    String error = (String) request.getAttribute("error");

    if (studentID == null) {
        response.sendRedirect(request.getContextPath() + "/parent/children");
        return;
    }
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Report Absence</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin.css">
    </head>
    <body>
        <div class="header">
            <h2>Parent Dashboard</h2>
        </div>

        <div class="container">
            <h2 class="page-title">Report Absence</h2>

            <div class="table-wrapper">
                <%
                    if (error != null) {
                %>
                <div class="error-message">
                    <%= error %>
                </div>
                <%
                    }
                %>

                <form action="${pageContext.request.contextPath}/parent/report-absence" method="post">
                    <input type="hidden" name="studentID" value="<%= studentID %>">

                    <div class="form-group">
                        <label>Absence Date</label>
                        <input type="date" name="attendanceDate" required>
                    </div>

                    <div class="form-group">
                        <label>Note</label>
                        <input type="text" name="note" placeholder="Lý do nghỉ học...">
                    </div>

                    <button type="submit" class="btn-add">Submit Absence</button>
                    <a class="action-link" href="${pageContext.request.contextPath}/parent/children">Cancel</a>
                </form>
            </div>
        </div>
    </body>
</html>
