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
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Ingredient Import Management</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin.css">
    </head>

    <body>
        <div class="header">
            <h2>Manager Dashboard</h2>
        </div>

        <div class="container">
            <h2 class="page-title">Ingredient Import Management</h2>

            <div class="top-action">
                <a class="btn-add" href="${pageContext.request.contextPath}/manager/ingredient-import-add">
                    + Add Ingredient Import
                </a>
            </div>

            <div class="table-wrapper">
                <table class="data-table">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Import Date</th>
                            <th>Ingredient</th>
                            <th>Unit</th>
                            <th>Quantity</th>
                            <th>Unit Price</th>
                            <th>Total Price</th>
                            <th>Supplier</th>
                            <th>Note</th>
                            <th>Created By</th>
                        </tr>
                    </thead>

                    <tbody>
                        <%
                            if (imports != null && !imports.isEmpty()) {
                                for (IngredientImport item : imports) {
                        %>
                        <tr>
                            <td><%= item.getImportID() %></td>
                            <td><%= item.getImportDate() %></td>
                            <td><%= item.getIngredientName() %></td>
                            <td><%= item.getUnit() %></td>
                            <td><%= String.format("%.2f", item.getQuantity()) %></td>
                            <td><%= String.format("%.0f", item.getUnitPrice()) %></td>
                            <td><strong><%= String.format("%.0f", item.getTotalPrice()) %></strong></td>
                            <td><%= item.getSupplierName() == null ? "" : item.getSupplierName() %></td>
                            <td><%= item.getNote() == null ? "" : item.getNote() %></td>
                            <td><%= item.getCreatedByName() == null ? "" : item.getCreatedByName() %></td>
                        </tr>
                        <%
                                }
                            } else {
                        %>
                        <tr>
                            <td colspan="10">No ingredient import data found.</td>
                        </tr>
                        <%
                            }
                        %>
                    </tbody>
                </table>
            </div>

            <br>
            <a class="logout-link" href="${pageContext.request.contextPath}/manager/home.jsp">Back to Dashboard</a>
            |
            <a class="logout-link" href="${pageContext.request.contextPath}/logout">Logout</a>
        </div>
    </body>
</html>