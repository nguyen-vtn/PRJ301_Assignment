<%-- 
    Document   : attendance
    Created on : 25 thg 5, 2026, 02:15:02
    Author     : Vuong Nguyen
--%>

<%@page import="java.util.List"%>
<%@page import="model.Attendance"%>
<%@page import="model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    User currentUser = (User) session.getAttribute("user");

    if (currentUser == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }

    List<Attendance> attendanceList = (List<Attendance>) request.getAttribute("attendanceList");
    java.sql.Date attendanceDate = (java.sql.Date) request.getAttribute("attendanceDate");
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Teacher Attendance</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin.css">
    </head>

    <body>
        <div class="header">
            <h2>Teacher Dashboard</h2>
        </div>

        <div class="container">
            <h2 class="page-title">Attendance Management</h2>

            <form action="${pageContext.request.contextPath}/teacher/attendance" method="get" class="top-action">
                <label>Select Date:</label>
                <input type="date" name="date" value="<%= attendanceDate %>" required>
                <button type="submit" class="btn-add">View</button>
            </form>

            <div class="table-wrapper">
                <table class="data-table">
                    <thead>
                        <tr>
                            <th>Student ID</th>
                            <th>Student Name</th>
                            <th>Date</th>
                            <th>Status</th>
                            <th>Is Charged</th>
                            <th>Note</th>
                            <th>Reported By</th>
                            <th>Reported Time</th>
                            <th>Action</th>
                        </tr>
                    </thead>

                    <tbody>
                        <%
                            if (attendanceList != null && !attendanceList.isEmpty()) {
                                for (Attendance a : attendanceList) {
                        %>
                        <tr>
                            <td><%= a.getStudentID() %></td>
                            <td><%= a.getStudentName() %></td>
                            <td><%= attendanceDate %></td>

                            <td>
                                <%
                                    if ("Present".equals(a.getStatus())) {
                                %>
                                <span class="badge badge-active">Present</span>
                                <%
                                    } else if ("Absent".equals(a.getStatus())) {
                                %>
                                <span class="badge badge-blocked">Absent</span>
                                <%
                                    } else {
                                %>
                                <span class="badge badge-pending">Not Yet</span>
                                <%
                                    }
                                %>
                            </td>

                            <td><%= a.isIsCharged() ? "Yes" : "No" %></td>
                            <td><%= a.getNote() == null ? "" : a.getNote() %></td>
                            <td><%= a.getReportedByName() == null ? "" : a.getReportedByName() %></td>
                            <td><%= a.getReportedTime() == null ? "" : a.getReportedTime() %></td>

                            <td>
                                <form action="${pageContext.request.contextPath}/teacher/attendance-update" method="post" style="display:inline;">
                                    <input type="hidden" name="studentID" value="<%= a.getStudentID() %>">
                                    <input type="hidden" name="attendanceDate" value="<%= attendanceDate %>">
                                    <input type="hidden" name="status" value="Present">
                                    <button type="submit" class="btn-add">Present</button>
                                </form>

                                <form action="${pageContext.request.contextPath}/teacher/attendance-update" method="post" style="display:inline;">
                                    <input type="hidden" name="studentID" value="<%= a.getStudentID() %>">
                                    <input type="hidden" name="attendanceDate" value="<%= attendanceDate %>">
                                    <input type="hidden" name="status" value="Absent">
                                    <button type="submit" class="btn-add">Absent</button>
                                </form>
                            </td>
                        </tr>
                        <%
                                }
                            } else {
                        %>
                        <tr>
                            <td colspan="9">No students found for your class.</td>
                        </tr>
                        <%
                            }
                        %>
                    </tbody>
                </table>
            </div>

            <br>
            <a class="logout-link" href="${pageContext.request.contextPath}/teacher/home.jsp">Back to Dashboard</a>
            |
            <a class="logout-link" href="${pageContext.request.contextPath}/logout">Logout</a>
        </div>
    </body>
</html>