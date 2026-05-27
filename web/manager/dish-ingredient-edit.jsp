<%-- 
    Document   : dish-ingredient-edit
    Created on : 25 thg 5, 2026, 00:24:04
    Author     : Vuong Nguyen
--%>

<%@page import="java.util.List"%>
<%@page import="model.Dish"%>
<%@page import="model.Ingredient"%>
<%@page import="model.DishIngredient"%>
<%@page import="model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    User currentUser = (User) session.getAttribute("user");

    if (currentUser == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }

    DishIngredient dishIngredient = (DishIngredient) request.getAttribute("dishIngredient");
    List<Dish> dishes = (List<Dish>) request.getAttribute("dishes");
    List<Ingredient> ingredients = (List<Ingredient>) request.getAttribute("ingredients");

    if (dishIngredient == null) {
        response.sendRedirect(request.getContextPath() + "/manager/dish-ingredients");
        return;
    }
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Edit Dish Ingredient</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin.css">
    </head>
    <body>
        <div class="header">
            <h2>Manager Dashboard</h2>
        </div>

        <div class="container">
            <h2 class="page-title">Edit Dish Ingredient</h2>

            <div class="table-wrapper">
                <form action="${pageContext.request.contextPath}/manager/dish-ingredient-edit" method="post">
                    <input type="hidden" name="dishIngredientID" value="<%= dishIngredient.getDishIngredientID() %>">

                    <div class="form-group">
                        <label>Dish</label>
                        <select name="dishID" required>
                            <%
                                if (dishes != null) {
                                    for (Dish d : dishes) {
                            %>
                            <option value="<%= d.getDishID() %>"
                                    <%= d.getDishID() == dishIngredient.getDishID() ? "selected" : "" %>>
                                <%= d.getDishName() %>
                            </option>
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
                            <option value="<%= i.getIngredientID() %>"
                                    <%= i.getIngredientID() == dishIngredient.getIngredientID() ? "selected" : "" %>>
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
                        <input type="number" step="0.01" name="quantityPerStudent"
                               value="<%= dishIngredient.getQuantityPerStudent() %>" required>
                    </div>

                    <button type="submit" class="btn-add">Update</button>
                    <a class="action-link" href="${pageContext.request.contextPath}/manager/dish-ingredients">Cancel</a>
                </form>
            </div>
        </div>
    </body>
</html>
