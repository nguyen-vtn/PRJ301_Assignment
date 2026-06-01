<%-- 
    Document   : ingredient-imports
    Created on : 2 thg 6, 2026, 01:13:28
    Author     : Vuong Nguyen
--%>

<%@page import="java.util.List"%>
<%@page import="model.IngredientImport"%>
<%@page import="model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    User currentUser = (User) session.getAttribute("user");

    if (currentUser == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }

    List<IngredientImport> imports = (List<IngredientImport>) request.getAttribute("imports");
    java.sql.Date fromDate = (java.sql.Date) request.getAttribute("fromDate");
    java.sql.Date toDate = (java.sql.Date) request.getAttribute("toDate");
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Ingredient Import Transparency</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin.css">
    </head>

    <body>
        <div class="header">
            <h2>Parent Dashboard</h2>
        </div>

        <div class="container">
            <h2 class="page-title">Ingredient Import Transparency</h2>

            <p>
                Phụ huynh có thể xem nguyên liệu nhà trường đã nhập, bao gồm số lượng,
                đơn giá, tổng tiền và nhà cung cấp.
            </p>

            <form action="${pageContext.request.contextPath}/parent/ingredient-imports" method="get" class="top-action">
                <label>From:</label>
                <input type="date" name="fromDate" value="<%= fromDate %>" required>

                <label>To:</label>
                <input type="date" name="toDate" value="<%= toDate %>" required>

                <button type="submit" class="btn-add">View</button>
            </form>

            <div class="table-wrapper">
                <table class="data-table">
                    <thead>
                        <tr>
                            <th>Date</th>
                            <th>Ingredient</th>
                            <th>Unit</th>
                            <th>Quantity</th>
                            <th>Unit Price</th>
                            <th>Total Price</th>
                            <th>Supplier</th>
                            <th>Created By</th>
                            <th>Note</th>
                        </tr>
                    </thead>

                    <tbody>
                        <%
                            double totalCost = 0;

                            if (imports != null && !imports.isEmpty()) {
                                for (IngredientImport item : imports) {
                                    totalCost += item.getTotalPrice();
                        %>
                        <tr>
                            <td><%= item.getImportDate() %></td>
                            <td><%= item.getIngredientName() %></td>
                            <td><%= item.getUnit() %></td>
                            <td><%= String.format("%.2f", item.getQuantity()) %></td>
                            <td><%= String.format("%.0f", item.getUnitPrice()) %></td>
                            <td><strong><%= String.format("%.0f", item.getTotalPrice()) %></strong></td>
                            <td><%= item.getSupplierName() == null ? "" : item.getSupplierName() %></td>
                            <td><%= item.getCreatedByName() == null ? "" : item.getCreatedByName() %></td>
                            <td><%= item.getNote() == null ? "" : item.getNote() %></td>
                        </tr>
                        <%
                                }
                        %>
                        <tr>
                            <td colspan="5"><strong>Total Cost</strong></td>
                            <td><strong><%= String.format("%.0f", totalCost) %></strong></td>
                            <td colspan="3"></td>
                        </tr>
                        <%
                            } else {
                        %>
                        <tr>
                            <td colspan="9">No ingredient import data found.</td>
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
