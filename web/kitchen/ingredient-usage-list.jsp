<%-- 
    Document   : ingredient-usage-list
    Created on : 30 thg 5, 2026, 00:25:07
    Author     : Vuong Nguyen
--%>

<%@page import="java.util.List"%>
<%@page import="model.IngredientUsage"%>
<%@page import="model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    User currentUser = (User) session.getAttribute("user");

    if (currentUser == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }

    List<IngredientUsage> usages = (List<IngredientUsage>) request.getAttribute("usages");
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Ingredient Usage Management</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin.css">
    </head>

    <body>
        <div class="header">
            <h2>Kitchen Dashboard</h2>
        </div>

        <div class="container">
            <h2 class="page-title">Ingredient Usage Management</h2>

            <div class="top-action">
                <a class="btn-add" href="${pageContext.request.contextPath}/kitchen/ingredient-usage-add">
                    + Add Ingredient Usage
                </a>
            </div>

            <div class="table-wrapper">
                <table class="data-table">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Usage Date</th>
                            <th>Ingredient</th>
                            <th>Unit</th>
                            <th>Quantity Used</th>
                            <th>Note</th>
                            <th>Created By</th>
                        </tr>
                    </thead>

                    <tbody>
                        <%
                            if (usages != null && !usages.isEmpty()) {
                                for (IngredientUsage item : usages) {
                        %>
                        <tr>
                            <td><%= item.getUsageID() %></td>
                            <td><%= item.getUsageDate() %></td>
                            <td><%= item.getIngredientName() %></td>
                            <td><%= item.getUnit() %></td>
                            <td><%= String.format("%.2f", item.getQuantityUsed()) %></td>
                            <td><%= item.getNote() == null ? "" : item.getNote() %></td>
                            <td><%= item.getCreatedByName() == null ? "" : item.getCreatedByName() %></td>
                        </tr>
                        <%
                                }
                            } else {
                        %>
                        <tr>
                            <td colspan="7">No ingredient usage data found.</td>
                        </tr>
                        <%
                            }
                        %>
                    </tbody>
                </table>
            </div>

            <br>
            <a class="logout-link" href="${pageContext.request.contextPath}/kitchen/home.jsp">Back to Dashboard</a>
            |
            <a class="logout-link" href="${pageContext.request.contextPath}/logout">Logout</a>
        </div>
    </body>
</html>
