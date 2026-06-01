<%-- 
    Document   : home
    Created on : 23 thg 5, 2026, 21:21:20
    Author     : Vuong Nguyen
--%>

<%@page import="model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    User user = (User) session.getAttribute("user");

    if (user == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Kitchen Staff Dashboard</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
    </head>
    <body>
        <div class="header">
            <h2>Kitchen Dashboard</h2>
        </div>

        <div class="container">
            <div class="card">
                <h3>Xin chào, <%= user.getFullName() %></h3>
                <p>Role: <%= user.getRoleName() %></p>

                <p>
                    <a class="logout-link" href="${pageContext.request.contextPath}/kitchen/notifications">
                        View Notifications
                    </a>
                </p>

                <p>
                    <a class="logout-link" href="${pageContext.request.contextPath}/kitchen/meal-count">
                        View Meal Count
                    </a>
                </p>

                <p>
                    <a class="logout-link" href="${pageContext.request.contextPath}/kitchen/ingredient-needs">
                        View Ingredient Needs
                    </a>
                </p>

                <p>
                    <a class="logout-link" href="${pageContext.request.contextPath}/kitchen/ingredient-usages">
                        Manage Ingredient Usages
                    </a>
                </p>
                <a class="logout-link" href="${pageContext.request.contextPath}/logout">Logout</a>
            </div>
        </div>
    </body>
</html>
