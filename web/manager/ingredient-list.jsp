<%-- 
    Document   : ingredient-list
    Created on : 25 thg 5, 2026, 00:10:39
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
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Ingredient Management</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin.css">
    </head>
    <body>
        <div class="header">
            <h2>Manager Dashboard</h2>
        </div>

        <div class="container">
            <h2 class="page-title">Ingredient Management</h2>

            <div class="top-action">
                <a class="btn-add" href="${pageContext.request.contextPath}/manager/ingredient-add">
                    + Add New Ingredient
                </a>
            </div>

            <div class="table-wrapper">
                <table class="data-table">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Ingredient Name</th>
                            <th>Unit</th>
                            <th>Quantity In Stock</th>
                            <th>Status</th>
                            <th>Action</th>
                        </tr>
                    </thead>

                    <tbody>
                        <%
                            if (ingredients != null && !ingredients.isEmpty()) {
                                for (Ingredient i : ingredients) {
                        %>
                        <tr>
                            <td><%= i.getIngredientID() %></td>
                            <td><%= i.getIngredientName() %></td>
                            <td><%= i.getUnit() %></td>
                            <td><%= i.getQuantityInStock() %></td>
                            <td>
                                <%
                                    if (i.isStatus()) {
                                %>
                                <span class="badge badge-active">Active</span>
                                <%
                                    } else {
                                %>
                                <span class="badge badge-blocked">Inactive</span>
                                <%
                                    }
                                %>
                            </td>
                            <td>
                                <a class="action-link" href="${pageContext.request.contextPath}/manager/ingredient-edit?id=<%= i.getIngredientID() %>">
                                    Edit
                                </a>

                                <%
                                    if (i.isStatus()) {
                                %>
                                <a class="action-link"
                                   href="${pageContext.request.contextPath}/manager/ingredient-status?id=<%= i.getIngredientID() %>&status=false"
                                   onclick="return confirm('Bạn có chắc muốn khóa nguyên liệu này?');">
                                    Block
                                </a>
                                <%
                                    } else {
                                %>
                                <a class="action-link"
                                   href="${pageContext.request.contextPath}/manager/ingredient-status?id=<%= i.getIngredientID() %>&status=true"
                                   onclick="return confirm('Bạn có chắc muốn mở lại nguyên liệu này?');">
                                    Unblock
                                </a>
                                <%
                                    }
                                %>
                            </td>
                        </tr>
                        <%
                                }
                            } else {
                        %>
                        <tr>
                            <td colspan="6">No ingredients found.</td>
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