<%-- 
    Document   : menu-detail-add
    Created on : 25 thg 5, 2026, 00:51:35
    Author     : Vuong Nguyen
--%>

<%@page import="java.util.List"%>
<%@page import="model.Dish"%>
<%@page import="model.MealType"%>
<%@page import="model.Menu"%>
<%@page import="model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    User currentUser = (User) session.getAttribute("user");

    if (currentUser == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }

    Menu menu = (Menu) request.getAttribute("menu");
    List<MealType> mealTypes = (List<MealType>) request.getAttribute("mealTypes");
    List<Dish> dishes = (List<Dish>) request.getAttribute("dishes");

    if (menu == null) {
        response.sendRedirect(request.getContextPath() + "/manager/menus");
        return;
    }
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Add Dish To Menu</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin.css">
    </head>
    <body>
        <div class="header">
            <h2>Manager Dashboard</h2>
        </div>

        <div class="container">
            <h2 class="page-title">Add Dish To Menu</h2>

            <p>
                <strong>Level:</strong> <%= menu.getLevelName() %><br>
                <strong>Week:</strong> <%= menu.getWeekStartDate() %> to <%= menu.getWeekEndDate() %>
            </p>

            <div class="table-wrapper">
                <form action="${pageContext.request.contextPath}/manager/menu-detail-add" method="post">
                    <input type="hidden" name="menuID" value="<%= menu.getMenuID() %>">

                    <div class="form-group">
                        <label>Menu Date</label>
                        <input type="date" name="menuDate" required>
                    </div>

                    <div class="form-group">
                        <label>Meal Type</label>
                        <select name="mealTypeID" required>
                            <%
                                if (mealTypes != null) {
                                    for (MealType mt : mealTypes) {
                            %>
                            <option value="<%= mt.getMealTypeID() %>">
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
                            <option value="<%= d.getDishID() %>">
                                <%= d.getDishName() %>
                            </option>
                            <%
                                    }
                                }
                            %>
                        </select>
                    </div>

                    <button type="submit" class="btn-add">Save</button>
                    <a class="action-link" href="${pageContext.request.contextPath}/manager/menu-detail?menuID=<%= menu.getMenuID() %>">Cancel</a>
                </form>
            </div>
        </div>
    </body>
</html>