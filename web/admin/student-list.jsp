<%-- 
    Document   : student-list
    Created on : 24 thg 5, 2026, 00:17:53
    Author     : Vuong Nguyen
--%>

<%@page import="java.util.List"%>
<%@page import="model.Student"%>
<%@page import="model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    User currentUser = (User) session.getAttribute("user");

    if (currentUser == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }

    List<Student> students = (List<Student>) request.getAttribute("students");
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Student Management</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin.css">
    </head>
    <body>
        <div class="header">
            <h2>Admin Dashboard</h2>
        </div>

        <div class="container">
            <h2 class="page-title">Student Management</h2>

            <div class="top-action">
                <a class="btn-add" href="${pageContext.request.contextPath}/admin/student-add">
                    + Add New Student
                </a>
            </div>

            <div class="table-wrapper">
                <table class="data-table">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Code</th>
                            <th>Student Name</th>
                            <th>Date Of Birth</th>
                            <th>Gender</th>
                            <th>Class</th>
                            <th>Parent</th>
                            <th>Status</th>
                            <th>Action</th>
                        </tr>
                    </thead>

                    <tbody>
                        <%
                            if (students != null && !students.isEmpty()) {
                                for (Student s : students) {
                        %>
                        <tr>
                            <td><%= s.getStudentID() %></td>
                            <td><%= s.getStudentCode() %></td>
                            <td><%= s.getStudentName() %></td>
                            <td><%= s.getDateOfBirth() %></td>
                            <td><%= s.isGender() ? "Nam" : "Nữ" %></td>
                            <td><%= s.getClassName() %></td>
                            <td><%= s.getParentName() == null ? "Not assigned" : s.getParentName() %></td>
                            <td>
                                <%
                                    if (s.isStatus()) {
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
                                <a class="action-link" href="${pageContext.request.contextPath}/admin/student-edit?id=<%= s.getStudentID() %>">
                                    Edit
                                </a>

                                <%
                                    if (s.isStatus()) {
                                %>
                                <a class="action-link"
                                   href="${pageContext.request.contextPath}/admin/student-status?id=<%= s.getStudentID() %>&status=false"
                                   onclick="return confirm('Bạn có chắc muốn khóa học sinh này?');">
                                    Block
                                </a>
                                <%
                                    } else {
                                %>
                                <a class="action-link"
                                   href="${pageContext.request.contextPath}/admin/student-status?id=<%= s.getStudentID() %>&status=true"
                                   onclick="return confirm('Bạn có chắc muốn mở lại học sinh này?');">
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
                            <td colspan="9">No students found.</td>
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
