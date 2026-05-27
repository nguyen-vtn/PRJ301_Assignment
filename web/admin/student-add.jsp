<%-- 
    Document   : student-add
    Created on : 24 thg 5, 2026, 00:18:16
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
    List<User> parents = (List<User>) request.getAttribute("parents");
    String error = (String) request.getAttribute("error");
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Add Student</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin.css">
    </head>
    <body>
        <div class="header">
            <h2>Admin Dashboard</h2>
        </div>

        <div class="container">
            <h2 class="page-title">Add New Student</h2>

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

                <form action="${pageContext.request.contextPath}/admin/student-add" method="post">
                    <div class="form-group">
                        <label>Student Code</label>
                        <input type="text" name="studentCode" required>
                    </div>

                    <div class="form-group">
                        <label>Student Name</label>
                        <input type="text" name="studentName" required>
                    </div>

                    <div class="form-group">
                        <label>Date Of Birth</label>
                        <input type="date" name="dateOfBirth" required>
                    </div>

                    <div class="form-group">
                        <label>Gender</label>
                        <select name="gender" required>
                            <option value="true">Nam</option>
                            <option value="false">Nữ</option>
                        </select>
                    </div>

                    <div class="form-group">
                        <label>Class</label>
                        <select name="classID" required>
                            <%
                                if (classes != null) {
                                    for (ClassRoom c : classes) {
                            %>
                            <option value="<%= c.getClassID() %>">
                                <%= c.getClassName() %> - <%= c.getLevelName() %>
                            </option>
                            <%
                                    }
                                }
                            %>
                        </select>
                    </div>

                    <div class="form-group">
                        <label>Parent</label>
                        <select name="parentID" required>
                            <%
                                if (parents != null) {
                                    for (User p : parents) {
                            %>
                            <option value="<%= p.getUserID() %>">
                                <%= p.getFullName() %> - <%= p.getUsername() %>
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
                            <option value="true">Active</option>
                            <option value="false">Inactive</option>
                        </select>
                    </div>

                    <button type="submit" class="btn-add">Save Student</button>
                    <a class="action-link" href="${pageContext.request.contextPath}/admin/students">Cancel</a>
                </form>
            </div>
        </div>
    </body>
</html>