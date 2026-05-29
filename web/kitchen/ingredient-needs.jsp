<%-- 
    Document   : ingredient-needs
    Created on : 29 thg 5, 2026, 23:38:19
    Author     : Vuong Nguyen
--%>

<%@page import="java.util.List"%>
<%@page import="model.IngredientNeed"%>
<%@page import="model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    User currentUser = (User) session.getAttribute("user");

    if (currentUser == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }

    List<IngredientNeed> ingredientNeeds = (List<IngredientNeed>) request.getAttribute("ingredientNeeds");
    java.sql.Date needDate = (java.sql.Date) request.getAttribute("needDate");
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Ingredient Needs</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin.css">
    </head>

    <body>
        <div class="header">
            <h2>Kitchen Dashboard</h2>
        </div>

        <div class="container">
            <h2 class="page-title">Ingredient Needs By Date</h2>

            <form action="${pageContext.request.contextPath}/kitchen/ingredient-needs" method="get" class="top-action">
                <label>Select Date:</label>
                <input type="date" name="date" value="<%= needDate %>" required>
                <button type="submit" class="btn-add">View</button>
            </form>

            <div class="table-wrapper">
                <table class="data-table">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Ingredient Name</th>
                            <th>Unit</th>
                            <th>Quantity In Stock</th>
                            <th>Total Needed</th>
                            <th>Difference</th>
                            <th>Status</th>
                        </tr>
                    </thead>

                    <tbody>
                        <%
                            if (ingredientNeeds != null && !ingredientNeeds.isEmpty()) {
                                for (IngredientNeed item : ingredientNeeds) {
                        %>
                        <tr>
                            <td><%= item.getIngredientID() %></td>
                            <td><%= item.getIngredientName() %></td>
                            <td><%= item.getUnit() %></td>
                            <td><%= String.format("%.2f", item.getQuantityInStock()) %></td>
                            <td><strong><%= String.format("%.2f", item.getTotalNeeded()) %></strong></td>
                            <td><%= String.format("%.2f", item.getDifference()) %></td>
                            <td>
                                <%
                                    if (item.getDifference() >= 0) {
                                %>
                                <span class="badge badge-active">Enough</span>
                                <%
                                    } else {
                                %>
                                <span class="badge badge-blocked">Not Enough</span>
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
                            <td colspan="7">No ingredient data found. Please check menu details for this date.</td>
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


