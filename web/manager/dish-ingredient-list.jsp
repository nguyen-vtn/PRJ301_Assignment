<%-- 
    Document   : dish-ingredient-list
    Created on : 25 thg 5, 2026, 00:23:25
    Author     : Vuong Nguyen
--%>

<%@page import="java.util.List"%>
<%@page import="model.DishIngredient"%>
<%@page import="model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    User currentUser = (User) session.getAttribute("user");

    if (currentUser == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }

    List<DishIngredient> dishIngredients = (List<DishIngredient>) request.getAttribute("dishIngredients");
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Dish Ingredient Management</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin.css">
    </head>
    <body>
        <div class="header">
            <h2>Manager Dashboard</h2>
        </div>

        <div class="container">
            <h2 class="page-title">Dish Ingredient Management</h2>

            <div class="top-action">
                <a class="btn-add" href="${pageContext.request.contextPath}/manager/dish-ingredient-add">
                    + Add Ingredient To Dish
                </a>
            </div>

            <div class="table-wrapper">
                <table class="data-table">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Dish</th>
                            <th>Ingredient</th>
                            <th>Unit</th>
                            <th>Quantity / Student</th>
                            <th>Action</th>
                        </tr>
                    </thead>

                    <tbody>
                        <%
                            if (dishIngredients != null && !dishIngredients.isEmpty()) {
                                for (DishIngredient di : dishIngredients) {
                        %>
                        <tr>
                            <td><%= di.getDishIngredientID() %></td>
                            <td><%= di.getDishName() %></td>
                            <td><%= di.getIngredientName() %></td>
                            <td><%= di.getUnit() %></td>
                            <td><%= di.getQuantityPerStudent() %></td>
                            <td>
                                <a class="action-link"
                                   href="${pageContext.request.contextPath}/manager/dish-ingredient-edit?id=<%= di.getDishIngredientID() %>">
                                    Edit
                                </a>

                                <a class="action-link"
                                   href="${pageContext.request.contextPath}/manager/dish-ingredient-delete?id=<%= di.getDishIngredientID() %>"
                                   onclick="return confirm('Bạn có chắc muốn xóa nguyên liệu này khỏi món ăn?');">
                                    Delete
                                </a>
                            </td>
                        </tr>
                        <%
                                }
                            } else {
                        %>
                        <tr>
                            <td colspan="6">No dish ingredients found.</td>
                        </tr>
                        <%
                            }
                        %>
                    </tbody>
                </table>
            </div>

            <br>
            <a class="logout-link" href="${pageContext.request.contextPath}/manager/home.jsp">Back to Dashboard</a>
            |
            <a class="logout-link" href="${pageContext.request.contextPath}/logout">Logout</a>
        </div>
    </body>
</html>
