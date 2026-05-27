<%-- 
    Document   : menu-detail-edit
    Created on : 25 thg 5, 2026, 00:51:55
    Author     : Vuong Nguyen
--%>

<%@page import="java.util.List"%>
<%@page import="model.Dish"%>
<%@page import="model.MealType"%>
<%@page import="model.MenuDetail"%>
<%@page import="model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    User currentUser = (User) session.getAttribute("user");

    if (currentUser == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }

    MenuDetail detail = (MenuDetail) request.getAttribute("detail");
    List<MealType> mealTypes = (List<MealType>) request.getAttribute("mealTypes");
    List<Dish> dishes = (List<Dish>) request.getAttribute("dishes");

    if (detail == null) {
        response.sendRedirect(request.getContextPath() + "/manager/menus");
        return;
    }
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Edit Menu Detail</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin.css">
    </head>
    <body>
        <div class="header">
            <h2>Manager Dashboard</h2>
        </div>

        <div class="container">
            <h2 class="page-title">Edit Menu Detail</h2>

            <div class="table-wrapper">
                <form action="${pageContext.request.contextPath}/manager/menu-detail-edit" method="post">
                    <input type="hidden" name="menuDetailID" value="<%= detail.getMenuDetailID() %>">
                    <input type="hidden" name="menuID" value="<%= detail.getMenuID() %>">

                    <div class="form-group">
                        <label>Menu Date</label>
                        <input type="date" name="menuDate" value="<%= detail.getMenuDate() %>" required>
                    </div>

                    <div class="form-group">
                        <label>Meal Type</label>
                        <select name="mealTypeID" required>
                            <%
                                if (mealTypes != null) {
                                    for (MealType mt : mealTypes) {
                            %>
                            <option value="<%= mt.getMealTypeID() %>"
                                    <%= mt.getMealTypeID() == detail.getMealTypeID() ? "selected" : "" %>>
                                <%= mt.getMealTypeName() %>
                            </option>
                            <%
                                    }
                                }
                            %>
                        </select>
                    </div>

                    <div class="form-group">
                        <label>Dish</label>
                        <select name="dishID" required>
                            <%
                                if (dishes != null) {
                                    for (Dish d : dishes) {
                            %>
                            <option value="<%= d.getDishID() %>"
                                    <%= d.getDishID() == detail.getDishID() ? "selected" : "" %>>
                                <%= d.getDishName() %>
                            </option>
                            <%
                                    }
                                }
                            %>
                        </select>
                    </div>

                    <button type="submit" class="btn-add">Update</button>
                    <a class="action-link" href="${pageContext.request.contextPath}/manager/menu-detail?menuID=<%= detail.getMenuID() %>">Cancel</a>
                </form>
            </div>
        </div>
    </body>
</html>