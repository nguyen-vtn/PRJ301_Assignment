<%-- 
    Document   : dish-list
    Created on : 24 thg 5, 2026, 00:35:55
    Author     : Vuong Nguyen
--%>

<%@page import="java.util.List"%>
<%@page import="model.Dish"%>
<%@page import="model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    User currentUser = (User) session.getAttribute("user");

    if (currentUser == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }

    List<Dish> dishes = (List<Dish>) request.getAttribute("dishes");
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Dish Management</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin.css">
    </head>
    <body>
        <div class="header">
            <h2>Manager Dashboard</h2>
        </div>

        <div class="container">
            <h2 class="page-title">Dish Management</h2>

            <div class="top-action">
                <a class="btn-add" href="${pageContext.request.contextPath}/manager/dish-add">
                    + Add New Dish
                </a>
            </div>

            <div class="table-wrapper">
                <table class="data-table">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Dish Name</th>
                            <th>Description</th>
                            <th>Status</th>
                            <th>Action</th>
                        </tr>
                    </thead>

                    <tbody>
                        <%
                            if (dishes != null && !dishes.isEmpty()) {
                                for (Dish d : dishes) {
                        %>
                        <tr>
                            <td><%= d.getDishID() %></td>
                            <td><%= d.getDishName() %></td>
                            <td><%= d.getDescription() == null ? "" : d.getDescription() %></td>
                            <td>
                                <%
                                    if (d.isStatus()) {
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
                                <a class="action-link" href="${pageContext.request.contextPath}/manager/dish-edit?id=<%= d.getDishID() %>">
                                    Edit
                                </a>

                                <%
                                    if (d.isStatus()) {
                                %>
                                <a class="action-link"
                                   href="${pageContext.request.contextPath}/manager/dish-status?id=<%= d.getDishID() %>&status=false"
                                   onclick="return confirm('Bạn có chắc muốn khóa món ăn này?');">
                                    Block
                                </a>
                                <%
                                    } else {
                                %>
                                <a class="action-link"
                                   href="${pageContext.request.contextPath}/manager/dish-status?id=<%= d.getDishID() %>&status=true"
                                   onclick="return confirm('Bạn có chắc muốn mở lại món ăn này?');">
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
                            <td colspan="5">No dishes found.</td>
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