<%-- 
    Document   : menu-add
    Created on : 25 thg 5, 2026, 00:33:30
    Author     : Vuong Nguyen
--%>

<%@page import="java.util.List"%>
<%@page import="model.Level"%>
<%@page import="model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    User currentUser = (User) session.getAttribute("user");

    if (currentUser == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }

    List<Level> levels = (List<Level>) request.getAttribute("levels");
    String error = (String) request.getAttribute("error");
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Add Menu</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin.css">
    </head>
    <body>
        <div class="header">
            <h2>Manager Dashboard</h2>
        </div>

        <div class="container">
            <h2 class="page-title">Add New Menu</h2>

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

                <form action="${pageContext.request.contextPath}/manager/menu-add" method="post">
                    <div class="form-group">
                        <label>Level</label>
                        <select name="levelID" required>
                            <%
                                if (levels != null) {
                                    for (Level l : levels) {
                            %>
                            <option value="<%= l.getLevelID() %>">
                                <%= l.getLevelName() %>
                            </option>
                            <%
                                    }
                                }
                            %>
                        </select>
                    </div>

                    <div class="form-group">
                        <label>Week Start Date</label>
                        <input type="date" name="weekStartDate" required>
                    </div>

                    <div class="form-group">
                        <label>Week End Date</label>
                        <input type="date" name="weekEndDate" required>
                    </div>

                    <div class="form-group">
                        <label>Status</label>
                        <select name="status" required>
                            <option value="true">Active</option>
                            <option value="false">Inactive</option>
                        </select>
                    </div>

                    <button type="submit" class="btn-add">Save Menu</button>
                    <a class="action-link" href="${pageContext.request.contextPath}/manager/menus">Cancel</a>
                </form>
            </div>
        </div>
    </body>
</html>