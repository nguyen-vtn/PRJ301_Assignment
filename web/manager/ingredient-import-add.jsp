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
        <title>Add Ingredient Import</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin.css">
    </head>

    <body>
        <div class="header">
            <h2>Manager Dashboard</h2>
        </div>

        <div class="container">
            <h2 class="page-title">Add Ingredient Import</h2>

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

                <form action="${pageContext.request.contextPath}/manager/ingredient-import-add" method="post">
                    <div class="form-group">
                        <label>Import Date</label>
                        <input type="date" name="importDate" required>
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
                        <label>Quantity</label>
                        <input type="number" step="0.01" min="0.01" name="quantity" required>
                    </div>

                    <div class="form-group">
                        <label>Unit Price</label>
                        <input type="number" step="100" min="0" name="unitPrice" required>
                    </div>

                    <div class="form-group">
                        <label>Supplier Name</label>
                        <input type="text" name="supplierName" placeholder="Tên nhà cung cấp">
                    </div>

                    <div class="form-group">
                        <label>Note</label>
                        <input type="text" name="note" placeholder="Ghi chú nhập hàng">
                    </div>

                    <button type="submit" class="btn-add">Save Import</button>
                    <a class="action-link" href="${pageContext.request.contextPath}/manager/ingredient-imports">Cancel</a>
                </form>
            </div>
        </div>
    </body>
</html>