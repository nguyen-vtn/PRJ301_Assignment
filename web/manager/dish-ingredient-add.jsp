<%-- 
    Document   : dish-ingredient-add
    Created on : 25 thg 5, 2026, 00:23:47
    Author     : Vuong Nguyen
--%>

<%@page import="java.util.List"%>
<%@page import="model.Dish"%>
<%@page import="model.Ingredient"%>
<%@page import="model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    User currentUser = (User) session.getAttribute("user");

    if (currentUser == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }

    List<Dish> dishes = (List<Dish>) request.getAttribute("dishes");
    List<Ingredient> ingredients = (List<Ingredient>) request.getAttribute("ingredients");
    String error = (String) request.getAttribute("error");
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Add Dish Ingredient</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin.css">
    </head>
    <body>
        <div class="header">
            <h2>Manager Dashboard</h2>
        </div>

        <div class="container">
            <h2 class="page-title">Add Ingredient To Dish</h2>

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

                <form action="${pageContext.request.contextPath}/manager/dish-ingredient-add" method="post">
                    <div class="form-group">
                        <label>Dish</label>
                        <select name="dishID" required>
                            <%
                                if (dishes != null) {
                                    for (Dish d : dishes) {
                            %>
                            <option value="<%= d.getDishID() %>"><%= d.getDishName() %></option>
                            <%
                                    }
                                }
                            %>
                        </select>
                    </div>

                    <div class="form-group">
                        <label>Ingredient</label>
                        <select name="ingredientID" required>
                            <%
                                if (ingredients != null) {
                                    for (Ingredient i : ingredients) {
                            %>
                            <option value="<%= i.getIngredientID() %>">
                                <%= i.getIngredientName() %> - <%= i.getUnit() %>
                            </option>
                            <%
                                    }
                                }
                            %>
                        </select>
                    </div>

                    <div class="form-group">
                        <label>Quantity Per Student</label>
                        <input type="number" step="0.01" name="quantityPerStudent" required>
                    </div>

                    <button type="submit" class="btn-add">Save</button>
                    <a class="action-link" href="${pageContext.request.contextPath}/manager/dish-ingredients">Cancel</a>
                </form>
            </div>
        </div>
    </body>
</html>
