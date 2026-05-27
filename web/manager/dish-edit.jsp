<%-- 
    Document   : dish-edit
    Created on : 24 thg 5, 2026, 00:36:48
    Author     : Vuong Nguyen
--%>

<%@page import="model.Dish"%>
<%@page import="model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    User currentUser = (User) session.getAttribute("user");

    if (currentUser == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }

    Dish dish = (Dish) request.getAttribute("dish");

    if (dish == null) {
        response.sendRedirect(request.getContextPath() + "/manager/dishes");
        return;
    }
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Edit Dish</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin.css">
    </head>
    <body>
        <div class="header">
            <h2>Manager Dashboard</h2>
        </div>

        <div class="container">
            <h2 class="page-title">Edit Dish</h2>

            <div class="table-wrapper">
                <form action="${pageContext.request.contextPath}/manager/dish-edit" method="post">
                    <input type="hidden" name="dishID" value="<%= dish.getDishID() %>">

                    <div class="form-group">
                        <label>Dish Name</label>
                        <input type="text" name="dishName" value="<%= dish.getDishName() %>" required>
                    </div>

                    <div class="form-group">
                        <label>Description</label>
                        <input type="text" name="description" value="<%= dish.getDescription() == null ? "" : dish.getDescription() %>">
                    </div>

                    <div class="form-group">
                        <label>Status</label>
                        <select name="status" required>
                            <option value="true" <%= dish.isStatus() ? "selected" : "" %>>Active</option>
                            <option value="false" <%= !dish.isStatus() ? "selected" : "" %>>Inactive</option>
                        </select>
                    </div>

                    <button type="submit" class="btn-add">Update Dish</button>
                    <a class="action-link" href="${pageContext.request.contextPath}/manager/dishes">Cancel</a>
                </form>
            </div>
        </div>
    </body>
</html>