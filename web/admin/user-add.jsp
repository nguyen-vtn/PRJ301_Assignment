<%-- 
    Document   : user-add
    Created on : 23 thg 5, 2026, 23:30:42
    Author     : Vuong Nguyen
--%>

<%@page import="java.util.List"%>
<%@page import="model.Role"%>
<%@page import="model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    User currentUser = (User) session.getAttribute("user");

    if (currentUser == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }

    List<Role> roles = (List<Role>) request.getAttribute("roles");
    String error = (String) request.getAttribute("error");
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Add User</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin.css">
    </head>
    <body>
        <div class="header">
            <h2>Admin Dashboard</h2>
        </div>

        <div class="container">
            <h2 class="page-title">Add New User</h2>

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

                <form action="${pageContext.request.contextPath}/admin/user-add" method="post">
                    <div class="form-group">
                        <label>Username</label>
                        <input type="text" name="username" required>
                    </div>

                    <div class="form-group">
                        <label>Password</label>
                        <input type="password" name="password" required>
                    </div>

                    <div class="form-group">
                        <label>Full Name</label>
                        <input type="text" name="fullName" required>
                    </div>

                    <div class="form-group">
                        <label>Email</label>
                        <input type="email" name="email">
                    </div>

                    <div class="form-group">
                        <label>Phone</label>
                        <input type="text" name="phone">
                    </div>

                    <div class="form-group">
                        <label>Role</label>
                        <select name="roleID" required>
                            <%
                                if (roles != null) {
                                    for (Role r : roles) {
                            %>
                            <option value="<%= r.getRoleID() %>"><%= r.getRoleName() %></option>
                            <%
                                    }
                                }
                            %>
                        </select>
                    </div>

                    <div class="form-group">
                        <label>Status</label>
                        <select name="status" required>
                            <option value="1">Active</option>
                            <option value="0">Pending</option>
                            <option value="2">Blocked</option>
                        </select>
                    </div>

                    <button type="submit" class="btn-add">Save User</button>
                    <a class="action-link" href="${pageContext.request.contextPath}/admin/users">Cancel</a>
                </form>
            </div>
        </div>
    </body>
</html>
