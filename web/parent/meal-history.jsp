<%-- 
    Document   : meal-history
    Created on : 30 thg 5, 2026, 00:38:28
    Author     : Vuong Nguyen
--%>

<%@page import="java.util.List"%>
<%@page import="model.ChildMealHistory"%>
<%@page import="model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    User currentUser = (User) session.getAttribute("user");

    if (currentUser == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }

    List<ChildMealHistory> histories = (List<ChildMealHistory>) request.getAttribute("histories");
    java.sql.Date fromDate = (java.sql.Date) request.getAttribute("fromDate");
    java.sql.Date toDate = (java.sql.Date) request.getAttribute("toDate");
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Child Meal History</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin.css">
    </head>

    <body>
        <div class="header">
            <h2>Parent Dashboard</h2>
        </div>

        <div class="container">
            <h2 class="page-title">Child Meal History</h2>

            <form action="${pageContext.request.contextPath}/parent/meal-history" method="get" class="top-action">
                <label>From:</label>
                <input type="date" name="fromDate" value="<%= fromDate == null ? "" : fromDate %>">

                <label>To:</label>
                <input type="date" name="toDate" value="<%= toDate == null ? "" : toDate %>">

                <button type="submit" class="btn-add">Filter</button>
            </form>

            <div class="table-wrapper">
                <table class="data-table">
                    <thead>
                        <tr>
                            <th>Student</th>
                            <th>Class</th>
                            <th>Date</th>
                            <th>Meal Type</th>
                            <th>Dish</th>
                            <th>Attendance</th>
                            <th>Charged</th>
                            <th>Note</th>
                        </tr>
                    </thead>

                    <tbody>
                        <%
                            if (histories != null && !histories.isEmpty()) {
                                for (ChildMealHistory item : histories) {
                        %>
                        <tr>
                            <td><%= item.getStudentName() %></td>
                            <td><%= item.getClassName() %></td>
                            <td><%= item.getMealDate() %></td>
                            <td><%= item.getMealTypeName() %></td>
                            <td><%= item.getDishName() %></td>

                            <td>
                                <%
                                    if ("Present".equals(item.getAttendanceStatus())) {
                                %>
                                <span class="badge badge-active">Present</span>
                                <%
                                    } else if ("Absent".equals(item.getAttendanceStatus())) {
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

                            <td>
                                <%
                                    if (item.isIsCharged()) {
                                %>
                                <span class="badge badge-pending">Yes</span>
                                <%
                                    } else {
                                %>
                                <span class="badge badge-active">No</span>
                                <%
                                    }
                                %>
                            </td>

                            <td><%= item.getNote() == null ? "" : item.getNote() %></td>
                        </tr>
                        <%
                                }
                            } else {
                        %>
                        <tr>
                            <td colspan="8">No meal history found.</td>
                        </tr>
                        <%
                            }
                        %>
                    </tbody>
                </table>
            </div>

            <br>
            <a class="logout-link" href="${pageContext.request.contextPath}/parent/home.jsp">Back to Dashboard</a>
            |
            <a class="logout-link" href="${pageContext.request.contextPath}/logout">Logout</a>
        </div>
    </body>
</html>
