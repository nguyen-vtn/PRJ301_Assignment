<%-- 
    Document   : student-edit
    Created on : 24 thg 5, 2026, 00:30:14
    Author     : Vuong Nguyen
--%>

<%@page import="java.util.List"%>
<%@page import="model.ClassRoom"%>
<%@page import="model.Student"%>
<%@page import="model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    User currentUser = (User) session.getAttribute("user");

    if (currentUser == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }

    Student student = (Student) request.getAttribute("student");
    List<ClassRoom> classes = (List<ClassRoom>) request.getAttribute("classes");
    List<User> parents = (List<User>) request.getAttribute("parents");

    if (student == null) {
        response.sendRedirect(request.getContextPath() + "/admin/students");
        return;
    }
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Edit Student</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin.css">
    </head>
    <body>
        <div class="header">
            <h2>Admin Dashboard</h2>
        </div>

        <div class="container">
            <h2 class="page-title">Edit Student</h2>

            <div class="table-wrapper">
                <form action="${pageContext.request.contextPath}/admin/student-edit" method="post">
                    <input type="hidden" name="studentID" value="<%= student.getStudentID() %>">

                    <div class="form-group">
                        <label>Student Code</label>
                        <input type="text" name="studentCode" value="<%= student.getStudentCode() %>" required>
                    </div>

                    <div class="form-group">
                        <label>Student Name</label>
                        <input type="text" name="studentName" value="<%= student.getStudentName() %>" required>
                    </div>

                    <div class="form-group">
                        <label>Date Of Birth</label>
                        <input type="date" name="dateOfBirth" value="<%= student.getDateOfBirth() %>" required>
                    </div>

                    <div class="form-group">
                        <label>Gender</label>
                        <select name="gender" required>
                            <option value="true" <%= student.isGender() ? "selected" : "" %>>Nam</option>
                            <option value="false" <%= !student.isGender() ? "selected" : "" %>>Nữ</option>
                        </select>
                    </div>

                    <div class="form-group">
                        <label>Class</label>
                        <select name="classID" required>
                            <%
                                if (classes != null) {
                                    for (ClassRoom c : classes) {
                            %>
                            <option value="<%= c.getClassID() %>"
                                    <%= c.getClassID() == student.getClassID() ? "selected" : "" %>>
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
                            <option value="<%= p.getUserID() %>"
                                    <%= p.getUserID() == student.getParentID() ? "selected" : "" %>>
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
                            <option value="true" <%= student.isStatus() ? "selected" : "" %>>Active</option>
                            <option value="false" <%= !student.isStatus() ? "selected" : "" %>>Inactive</option>
                        </select>
                    </div>

                    <button type="submit" class="btn-add">Update Student</button>
                    <a class="action-link" href="${pageContext.request.contextPath}/admin/students">Cancel</a>
                </form>
            </div>
        </div>
    </body>
</html>
