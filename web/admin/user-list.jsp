<%-- 
    Document   : user-list
    Created on : 23 thg 5, 2026, 23:15:11
    Author     : Vuong Nguyen
--%>

<%@page import="java.util.List"%>
<%@page import="model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    User currentUser = (User) session.getAttribute("user");

    if (currentUser == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }

    List<User> users = (List<User>) request.getAttribute("users");
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>User Management</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin.css">
    </head>
    <body>
        <div class="header">
            <h2>Admin Dashboard</h2>
        </div>

        <div class="container">
            <h2 class="page-title">User Management</h2>

            <div class="top-action">
                <a class="btn-add" href="${pageContext.request.contextPath}/admin/user-add">
                    + Add New User
                </a>
            </div>

            <div class="table-wrapper">
                <table class="data-table">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Username</th>
                            <th>Full Name</th>
                            <th>Email</th>
                            <th>Phone</th>
                            <th>Role</th>
                            <th>Status</th>
                            <th>Action</th>
                        </tr>
                    </thead>

                    <tbody>
                        <%
                            if (users != null && !users.isEmpty()) {
                                for (User u : users) {
                        %>
                        <tr>
                            <td><%= u.getUserID() %></td>
                            <td><%= u.getUsername() %></td>
                            <td><%= u.getFullName() %></td>
                            <td><%= u.getEmail() %></td>
                            <td><%= u.getPhone() %></td>
                            <td><%= u.getRoleName() %></td>
                            <td>
                                <%
                                    if (u.getStatus() == 1) {
                                %>
                                <span class="badge badge-active">Active</span>
                                <%
                                    } else if (u.getStatus() == 0) {
                                %>
                                <span class="badge badge-pending">Pending</span>
                                <%
                                    } else {
                                %>
                                <span class="badge badge-blocked">Blocked</span>
                                <%
                                    }
                                %>
                            </td>
                            <td>
                                <a class="action-link" href="${pageContext.request.contextPath}/admin/user-edit?id=<%= u.getUserID() %>">
                                    Edit
                                </a>

                                <%
                                    if (u.getStatus() == 1) {
                                %>
                                <a class="action-link" href="${pageContext.request.contextPath}/admin/user-status?id=<%= u.getUserID() %>&status=2"
                                   onclick="return confirm('Bạn có chắc muốn khóa tài khoản này?');">
                                    Block
                                </a>
                                <%
                                    } else {
                                %>
                                <a class="action-link" href="${pageContext.request.contextPath}/admin/user-status?id=<%= u.getUserID() %>&status=1"
                                   onclick="return confirm('Bạn có chắc muốn mở khóa tài khoản này?');">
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
                            <td colspan="8">No users found.</td>
                        </tr>
                        <%
                            }
                        %>
                    </tbody>
                </table>
            </div>

            <br>
            <a class="logout-link" href="${pageContext.request.contextPath}/admin/home.jsp">Back to Dashboard</a>
            |
            <a class="logout-link" href="${pageContext.request.contextPath}/logout">Logout</a>
        </div>
    </body>
</html>