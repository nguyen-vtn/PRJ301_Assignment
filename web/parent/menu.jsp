<%-- 
    Document   : menu
    Created on : 25 thg 5, 2026, 01:01:29
    Author     : Vuong Nguyen
--%>

<%@page import="java.util.List"%>
<%@page import="model.MenuDetail"%>
<%@page import="model.Student"%>
<%@page import="model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    User currentUser = (User) session.getAttribute("user");

    if (currentUser == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }

    Student student = (Student) request.getAttribute("student");
    List<MenuDetail> menuDetails = (List<MenuDetail>) request.getAttribute("menuDetails");

    if (student == null) {
        response.sendRedirect(request.getContextPath() + "/parent/children");
        return;
    }
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Student Menu</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin.css">
    </head>
    <body>
        <div class="header">
            <h2>Parent Dashboard</h2>
        </div>

        <div class="container">
            <h2 class="page-title">Menu Of <%= student.getStudentName() %></h2>

            <p>
                <strong>Class:</strong> <%= student.getClassName() %>
            </p>

            <div class="table-wrapper">
                <table class="data-table">
                    <thead>
                        <tr>
                            <th>Date</th>
                            <th>Meal Type</th>
                            <th>Dish</th>
                        </tr>
                    </thead>

                    <tbody>
                        <%
                            if (menuDetails != null && !menuDetails.isEmpty()) {
                                for (MenuDetail m : menuDetails) {
                        %>
                        <tr>
                            <td><%= m.getMenuDate() %></td>
                            <td><%= m.getMealTypeName() %></td>
                            <td><%= m.getDishName() %></td>
                        </tr>
                        <%
                                }
                            } else {
                        %>
                        <tr>
                            <td colspan="3">No menu found.</td>
                        </tr>
                        <%
                            }
                        %>
                    </tbody>
                </table>
            </div>

            <br>
            <a class="logout-link" href="${pageContext.request.contextPath}/parent/children">Back to My Children</a>
            |
            <a class="logout-link" href="${pageContext.request.contextPath}/logout">Logout</a>
        </div>
    </body>
</html>