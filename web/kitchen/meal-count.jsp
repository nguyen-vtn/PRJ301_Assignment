<%-- 
    Document   : meal-count
    Created on : 29 thg 5, 2026, 23:33:52
    Author     : Vuong Nguyen
--%>

<%@page import="java.util.List"%>
<%@page import="model.MealCount"%>
<%@page import="model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    User currentUser = (User) session.getAttribute("user");

    if (currentUser == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }

    List<MealCount> mealCounts = (List<MealCount>) request.getAttribute("mealCounts");
    java.sql.Date mealDate = (java.sql.Date) request.getAttribute("mealDate");
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Meal Count</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin.css">
    </head>

    <body>
        <div class="header">
            <h2>Kitchen Dashboard</h2>
        </div>

        <div class="container">
            <h2 class="page-title">Meal Count By Date</h2>

            <form action="${pageContext.request.contextPath}/kitchen/meal-count" method="get" class="top-action">
                <label>Select Date:</label>
                <input type="date" name="date" value="<%= mealDate %>" required>
                <button type="submit" class="btn-add">View</button>
            </form>

            <div class="table-wrapper">
                <table class="data-table">
                    <thead>
                        <tr>
                            <th>Level ID</th>
                            <th>Level Name</th>
                            <th>Total Students</th>
                            <th>Absent Not Charged</th>
                            <th>Meal Count</th>
                        </tr>
                    </thead>

                    <tbody>
                        <%
                            int totalMeal = 0;

                            if (mealCounts != null && !mealCounts.isEmpty()) {
                                for (MealCount mc : mealCounts) {
                                    totalMeal += mc.getMealCount();
                        %>
                        <tr>
                            <td><%= mc.getLevelID() %></td>
                            <td><%= mc.getLevelName() %></td>
                            <td><%= mc.getTotalStudents() %></td>
                            <td><%= mc.getAbsentNotCharged() %></td>
                            <td><strong><%= mc.getMealCount() %></strong></td>
                        </tr>
                        <%
                                }
                        %>
                        <tr>
                            <td colspan="4"><strong>Total Meal Count</strong></td>
                            <td><strong><%= totalMeal %></strong></td>
                        </tr>
                        <%
                            } else {
                        %>
                        <tr>
                            <td colspan="5">No data found.</td>
                        </tr>
                        <%
                            }
                        %>
                    </tbody>
                </table>
            </div>

            <br>
            <a class="logout-link" href="${pageContext.request.contextPath}/kitchen/home.jsp">Back to Dashboard</a>
            |
            <a class="logout-link" href="${pageContext.request.contextPath}/logout">Logout</a>
        </div>
    </body>
</html>
