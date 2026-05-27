<%-- 
    Document   : class-list
    Created on : 24 thg 5, 2026, 00:10:53
    Author     : Vuong Nguyen
--%>

<%@page import="java.util.List"%>
<%@page import="model.ClassRoom"%>
<%@page import="model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    User currentUser = (User) session.getAttribute("user");

    if (currentUser == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }

    List<ClassRoom> classes = (List<ClassRoom>) request.getAttribute("classes");
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Class Management</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin.css">
    </head>
    <body>
        <div class="header">
            <h2>Admin Dashboard</h2>
        </div>

        <div class="container">
            <h2 class="page-title">Class Management</h2>

            <div class="top-action">
                <a class="btn-add" href="${pageContext.request.contextPath}/admin/class-add">
                    + Add New Class
                </a>
            </div>

            <div class="table-wrapper">
                <table class="data-table">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Class Name</th>
                            <th>Level</th>
                            <th>Teacher</th>
                            <th>Status</th>
                            <th>Action</th>
                        </tr>
                    </thead>

                    <tbody>
                        <%
                            if (classes != null && !classes.isEmpty()) {
                                for (ClassRoom c : classes) {
                        %>
                        <tr>
                            <td><%= c.getClassID() %></td>
                            <td><%= c.getClassName() %></td>
                            <td><%= c.getLevelName() %></td>
                            <td><%= c.getTeacherName() == null ? "Not assigned" : c.getTeacherName() %></td>
                            <td>
                                <%
                                    if (c.isStatus()) {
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
                                <a class="action-link" href="#">Edit</a>
                                <a class="action-link" href="#">Block</a>
                            </td>
                        </tr>
                        <%
                                }
                            } else {
                        %>
                        <tr>
                            <td colspan="6">No classes found.</td>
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