<%-- 
    Document   : menu-detail
    Created on : 25 thg 5, 2026, 00:51:09
    Author     : Vuong Nguyen
--%>

<%@page import="java.util.List"%>
<%@page import="model.MenuDetail"%>
<%@page import="model.Menu"%>
<%@page import="model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    User currentUser = (User) session.getAttribute("user");

    if (currentUser == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }

    Menu menu = (Menu) request.getAttribute("menu");
    List<MenuDetail> details = (List<MenuDetail>) request.getAttribute("details");

    if (menu == null) {
        response.sendRedirect(request.getContextPath() + "/manager/menus");
        return;
    }
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Menu Detail</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin.css">
    </head>
    <body>
        <div class="header">
            <h2>Manager Dashboard</h2>
        </div>

        <div class="container">
            <h2 class="page-title">Menu Detail</h2>

            <p>
                <strong>Level:</strong> <%= menu.getLevelName() %><br>
                <strong>Week:</strong> <%= menu.getWeekStartDate() %> to <%= menu.getWeekEndDate() %>
            </p>

            <div class="top-action">
                <a class="btn-add" href="${pageContext.request.contextPath}/manager/menu-detail-add?menuID=<%= menu.getMenuID() %>">
                    + Add Dish To Menu
                </a>
            </div>

            <div class="table-wrapper">
                <table class="data-table">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Date</th>
                            <th>Meal Type</th>
                            <th>Dish</th>
                            <th>Action</th>
                        </tr>
                    </thead>

                    <tbody>
                        <%
                            if (details != null && !details.isEmpty()) {
                                for (MenuDetail d : details) {
                        %>
                        <tr>
                            <td><%= d.getMenuDetailID() %></td>
                            <td><%= d.getMenuDate() %></td>
                            <td><%= d.getMealTypeName() %></td>
                            <td><%= d.getDishName() %></td>
                            <td>
                                <a class="action-link"
                                   href="${pageContext.request.contextPath}/manager/menu-detail-edit?id=<%= d.getMenuDetailID() %>">
                                    Edit
                                </a>

                                <a class="action-link"
                                   href="${pageContext.request.contextPath}/manager/menu-detail-delete?id=<%= d.getMenuDetailID() %>&menuID=<%= menu.getMenuID() %>"
                                   onclick="return confirm('Bạn có chắc muốn xóa món này khỏi menu?');">
                                    Delete
                                </a>
                            </td>
                        </tr>
                        <%
                                }
                            } else {
                        %>
                        <tr>
                            <td colspan="5">No menu details found.</td>
                        </tr>
                        <%
                            }
                        %>
                    </tbody>
                </table>
            </div>

            <br>
            <a class="logout-link" href="${pageContext.request.contextPath}/manager/menus">Back to Menus</a>
            |
            <a class="logout-link" href="${pageContext.request.contextPath}/logout">Logout</a>
        </div>
    </body>
</html>