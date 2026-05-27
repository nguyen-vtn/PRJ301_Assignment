<%-- 
    Document   : menu-list
    Created on : 25 thg 5, 2026, 00:33:16
    Author     : Vuong Nguyen
--%>

<%@page import="java.util.List"%>
<%@page import="model.Menu"%>
<%@page import="model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    User currentUser = (User) session.getAttribute("user");

    if (currentUser == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }

    List<Menu> menus = (List<Menu>) request.getAttribute("menus");
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Menu Management</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin.css">
    </head>
    <body>
        <div class="header">
            <h2>Manager Dashboard</h2>
        </div>

        <div class="container">
            <h2 class="page-title">Menu Management</h2>

            <div class="top-action">
                <a class="btn-add" href="${pageContext.request.contextPath}/manager/menu-add">
                    + Add New Menu
                </a>
            </div>

            <div class="table-wrapper">
                <table class="data-table">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Level</th>
                            <th>Week Start</th>
                            <th>Week End</th>
                            <th>Created By</th>
                            <th>Status</th>
                            <th>Action</th>
                        </tr>
                    </thead>

                    <tbody>
                        <%
                            if (menus != null && !menus.isEmpty()) {
                                for (Menu m : menus) {
                        %>
                        <tr>
                            <td><%= m.getMenuID() %></td>
                            <td><%= m.getLevelName() %></td>
                            <td><%= m.getWeekStartDate() %></td>
                            <td><%= m.getWeekEndDate() %></td>
                            <td><%= m.getCreatedByName() %></td>
                            <td>
                                <%
                                    if (m.isStatus()) {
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
                                <a class="action-link"
                                   href="${pageContext.request.contextPath}/manager/menu-detail?menuID=<%= m.getMenuID() %>">
                                    Details
                                </a>

                                <%
                                    if (m.isStatus()) {
                                %>
                                <a class="action-link"
                                   href="${pageContext.request.contextPath}/manager/menu-status?id=<%= m.getMenuID() %>&status=false"
                                   onclick="return confirm('Bạn có chắc muốn khóa menu này?');">
                                    Block
                                </a>
                                <%
                                    } else {
                                %>
                                <a class="action-link"
                                   href="${pageContext.request.contextPath}/manager/menu-status?id=<%= m.getMenuID() %>&status=true"
                                   onclick="return confirm('Bạn có chắc muốn mở lại menu này?');">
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
                            <td colspan="7">No menus found.</td>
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
