<%-- 
    Document   : children
    Created on : 25 thg 5, 2026, 01:01:05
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

    List<Student> children = (List<Student>) request.getAttribute("children");
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>My Children</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin.css">
    </head>
    <body>
        <div class="header">
            <h2>Parent Dashboard</h2>
        </div>

        <div class="container">
            <h2 class="page-title">My Children</h2>

            <div class="table-wrapper">
                <table class="data-table">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Student Code</th>
                            <th>Student Name</th>
                            <th>Date Of Birth</th>
                            <th>Gender</th>
                            <th>Class</th>
                            <th>Action</th>
                        </tr>
                    </thead>

                    <tbody>
                        <%
                            if (children != null && !children.isEmpty()) {
                                for (Student s : children) {
                        %>
                        <tr>
                            <td><%= s.getStudentID() %></td>
                            <td><%= s.getStudentCode() %></td>
                            <td><%= s.getStudentName() %></td>
                            <td><%= s.getDateOfBirth() %></td>
                            <td><%= s.isGender() ? "Nam" : "Nữ" %></td>
                            <td><%= s.getClassName() %></td>
                            <td>
                                <a class="action-link"
                                   href="${pageContext.request.contextPath}/parent/menu?studentID=<%= s.getStudentID() %>">
                                    View Menu
                                </a>

                                <a class="action-link"
                                   href="${pageContext.request.contextPath}/parent/report-absence?studentID=<%= s.getStudentID() %>">
                                    Report Absence
                                </a>

                            </td>
                        </tr>
                        <%
                                }
                            } else {
                        %>
                        <tr>
                            <td colspan="7">No children found.</td>
                        </tr>
                        <%
                            }
                        %>
                    </tbody>
                </table>
            </div>

            <br>
            <a class="logout-link" href="${pageContext.request.contextPath}/parent/home.jsp">Back to Dashboard</a>
            |
            <a class="logout-link" href="${pageContext.request.contextPath}/logout">Logout</a>
        </div>
    </body>
</html>