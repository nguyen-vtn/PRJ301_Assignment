<%-- 
    Document   : ingredient-add
    Created on : 25 thg 5, 2026, 00:10:59
    Author     : Vuong Nguyen
--%>

<%@page import="model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    User currentUser = (User) session.getAttribute("user");

    if (currentUser == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }

    String error = (String) request.getAttribute("error");
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Add Ingredient</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin.css">
    </head>
    <body>
        <div class="header">
            <h2>Manager Dashboard</h2>
        </div>

        <div class="container">
            <h2 class="page-title">Add New Ingredient</h2>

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

                <form action="${pageContext.request.contextPath}/manager/ingredient-add" method="post">
                    <div class="form-group">
                        <label>Ingredient Name</label>
                        <input type="text" name="ingredientName" required>
                    </div>

                    <div class="form-group">
                        <label>Unit</label>
                        <input type="text" name="unit" placeholder="kg, hộp, lít..." required>
                    </div>

                    <div class="form-group">
                        <label>Quantity In Stock</label>
                        <input type="number" step="0.01" name="quantityInStock" value="0" required>
                    </div>

                    <div class="form-group">
                        <label>Status</label>
                        <select name="status" required>
                            <option value="true">Active</option>
                            <option value="false">Inactive</option>
                        </select>
                    </div>

                    <button type="submit" class="btn-add">Save Ingredient</button>
                    <a class="action-link" href="${pageContext.request.contextPath}/manager/ingredients">Cancel</a>
                </form>
            </div>
        </div>
    </body>
</html>