<%-- 
    Document   : ingredient-usage-add
    Created on : 30 thg 5, 2026, 00:25:29
    Author     : Vuong Nguyen
--%>

<%@page import="java.util.List"%>
<%@page import="model.Ingredient"%>
<%@page import="model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    User currentUser = (User) session.getAttribute("user");

    if (currentUser == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }

    List<Ingredient> ingredients = (List<Ingredient>) request.getAttribute("ingredients");
    String error = (String) request.getAttribute("error");
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Add Ingredient Usage</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin.css">
    </head>

    <body>
        <div class="header">
            <h2>Kitchen Dashboard</h2>
        </div>

        <div class="container">
            <h2 class="page-title">Add Ingredient Usage</h2>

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

                <form action="${pageContext.request.contextPath}/kitchen/ingredient-usage-add" method="post">
                    <div class="form-group">
                        <label>Usage Date</label>
                        <input type="date" name="usageDate" required>
                    </div>

                    <div class="form-group">
                        <label>Ingredient</label>
                        <select name="ingredientID" required>
                            <%
                                if (ingredients != null && !ingredients.isEmpty()) {
                                    for (Ingredient i : ingredients) {
                            %>
                            <option value="<%= i.getIngredientID() %>">
                                <%= i.getIngredientName() %> - <%= i.getUnit() %>
                                | Stock: <%= String.format("%.2f", i.getQuantityInStock()) %>
                            </option>
                            <%
                                    }
                                } else {
                            %>
                            <option value="">No active ingredients found</option>
                            <%
                                }
                            %>
                        </select>
                    </div>

                    <div class="form-group">
                        <label>Quantity Used</label>
                        <input type="number" step="0.01" min="0.01" name="quantityUsed" required>
                    </div>

                    <div class="form-group">
                        <label>Note</label>
                        <input type="text" name="note" placeholder="Ghi chú sử dụng nguyên liệu">
                    </div>

                    <button type="submit" class="btn-add">Save Usage</button>
                    <a class="action-link" href="${pageContext.request.contextPath}/kitchen/ingredient-usages">Cancel</a>
                </form>
            </div>
        </div>
    </body>
</html>