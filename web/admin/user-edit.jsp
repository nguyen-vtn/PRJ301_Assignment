<%-- 
    Document   : user-edit
    Created on : 23 thg 5, 2026, 23:52:20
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

    User editUser = (User) request.getAttribute("editUser");
    List<Role> roles = (List<Role>) request.getAttribute("roles");

    if (editUser == null) {
        response.sendRedirect(request.getContextPath() + "/admin/users");
        return;
    }
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Edit User</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin.css">
    </head>
    <body>
        <div class="header">
            <h2>Admin Dashboard</h2>
        </div>

        <div class="container">
            <h2 class="page-title">Edit User</h2>

            <div class="table-wrapper">
                <form action="${pageContext.request.contextPath}/admin/user-edit" method="post">
                    <input type="hidden" name="userID" value="<%= editUser.getUserID() %>">

                    <div class="form-group">
                        <label>Username</label>
                        <input type="text" value="<%= editUser.getUsername() %>" readonly>
                    </div>

                    <div class="form-group">
                        <label>Password</label>
                        <input type="text" name="password" value="<%= editUser.getPassword() %>" required>
                    </div>

                    <div class="form-group">
                        <label>Full Name</label>
                        <input type="text" name="fullName" value="<%= editUser.getFullName() %>" required>
                    </div>

                    <div class="form-group">
                        <label>Email</label>
                        <input type="email" name="email" value="<%= editUser.getEmail() == null ? "" : editUser.getEmail() %>">
                    </div>

                    <div class="form-group">
                        <label>Phone</label>
                        <input type="text" name="phone" value="<%= editUser.getPhone() == null ? "" : editUser.getPhone() %>">
                    </div>

                    <div class="form-group">
                        <label>Role</label>
                        <select name="roleID" required>
                            <%
                                if (roles != null) {
                                    for (Role r : roles) {
                            %>
                            <option value="<%= r.getRoleID() %>"
                                    <%= r.getRoleID() == editUser.getRoleID() ? "selected" : "" %>>
                                <%= r.getRoleName() %>
                            </option>
                            <%
                                    }
                                }
                            %>
                        </select>
                    </div>

                    <div class="form-group">
                        <label>Status</label>
                        <select name="status" required>
                            <option value="1" <%= editUser.getStatus() == 1 ? "selected" : "" %>>Active</option>
                            <option value="0" <%= editUser.getStatus() == 0 ? "selected" : "" %>>Pending</option>
                            <option value="2" <%= editUser.getStatus() == 2 ? "selected" : "" %>>Blocked</option>
                        </select>
                    </div>

                    <button type="submit" class="btn-add">Update User</button>
                    <a class="action-link" href="${pageContext.request.contextPath}/admin/users">Cancel</a>
                </form>
            </div>
        </div>
    </body>
</html>
