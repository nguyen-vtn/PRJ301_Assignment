<%-- 
    Document   : home
    Created on : 23 thg 5, 2026, 21:21:15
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
        <title>Manager Dashboard</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
    </head>
    <body>
        <div class="header">
            <h2>Manager Dashboard</h2>
        </div>

        <div class="container">
            <div class="card">
                <h3>Xin chào, <%= user.getFullName() %></h3>
                <p>Role: <%= user.getRoleName() %></p>

                <p>
                    <a class="logout-link" href="${pageContext.request.contextPath}/manager/dishes">
                        Manage Dishes
                    </a>
                </p>

                <p>
                    <a class="logout-link" href="${pageContext.request.contextPath}/manager/ingredients">
                        Manage Ingredients
                    </a>
                </p>

                <p>
                    <a class="logout-link" href="${pageContext.request.contextPath}/manager/dish-ingredients">
                        Manage Dish Ingredients
                    </a>
                </p>

                <p>
                    <a class="logout-link" href="${pageContext.request.contextPath}/manager/menus">
                        Manage Menus
                    </a>
                </p>

                <p>
                    <a class="logout-link" href="${pageContext.request.contextPath}/manager/notifications">
                        View Notifications
                    </a>
                </p>

                <p>
                    <a class="logout-link" href="${pageContext.request.contextPath}/manager/ingredient-imports">
                        Manage Ingredient Imports
                    </a>
                </p>

                <a class="logout-link" href="${pageContext.request.contextPath}/logout">Logout</a>
            </div>
        </div>
    </body>
</html>
