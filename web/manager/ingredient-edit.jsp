<%-- 
    Document   : ingredient-edit
    Created on : 25 thg 5, 2026, 00:11:20
    Author     : Vuong Nguyen
--%>

<%@page import="model.Ingredient"%>
<%@page import="model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    User currentUser = (User) session.getAttribute("user");

    if (currentUser == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }

    Ingredient ingredient = (Ingredient) request.getAttribute("ingredient");

    if (ingredient == null) {
        response.sendRedirect(request.getContextPath() + "/manager/ingredients");
        return;
    }
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Edit Ingredient</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin.css">
    </head>
    <body>
        <div class="header">
            <h2>Manager Dashboard</h2>
        </div>

        <div class="container">
            <h2 class="page-title">Edit Ingredient</h2>

            <div class="table-wrapper">
                <form action="${pageContext.request.contextPath}/manager/ingredient-edit" method="post">
                    <input type="hidden" name="ingredientID" value="<%= ingredient.getIngredientID() %>">

                    <div class="form-group">
                        <label>Ingredient Name</label>
                        <input type="text" name="ingredientName" value="<%= ingredient.getIngredientName() %>" required>
                    </div>

                    <div class="form-group">
                        <label>Unit</label>
                        <input type="text" name="unit" value="<%= ingredient.getUnit() %>" required>
                    </div>

                    <div class="form-group">
                        <label>Quantity In Stock</label>
                        <input type="number" step="0.01" name="quantityInStock" value="<%= ingredient.getQuantityInStock() %>" required>
                    </div>

                    <div class="form-group">
                        <label>Status</label>
                        <select name="status" required>
                            <option value="true" <%= ingredient.isStatus() ? "selected" : "" %>>Active</option>
                            <option value="false" <%= !ingredient.isStatus() ? "selected" : "" %>>Inactive</option>
                        </select>
                    </div>

                    <button type="submit" class="btn-add">Update Ingredient</button>
                    <a class="action-link" href="${pageContext.request.contextPath}/manager/ingredients">Cancel</a>
                </form>
            </div>
        </div>
    </body>
</html>