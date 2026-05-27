<%-- 
    Document   : dish-add
    Created on : 24 thg 5, 2026, 00:36:20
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
        <title>Add Dish</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin.css">
    </head>
    <body>
        <div class="header">
            <h2>Manager Dashboard</h2>
        </div>

        <div class="container">
            <h2 class="page-title">Add New Dish</h2>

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

                <form action="${pageContext.request.contextPath}/manager/dish-add" method="post">
                    <div class="form-group">
                        <label>Dish Name</label>
                        <input type="text" name="dishName" required>
                    </div>

                    <div class="form-group">
                        <label>Description</label>
                        <input type="text" name="description">
                    </div>

                    <div class="form-group">
                        <label>Status</label>
                        <select name="status" required>
                            <option value="true">Active</option>
                            <option value="false">Inactive</option>
                        </select>
                    </div>

                    <button type="submit" class="btn-add">Save Dish</button>
                    <a class="action-link" href="${pageContext.request.contextPath}/manager/dishes">Cancel</a>
                </form>
            </div>
        </div>
    </body>
</html>