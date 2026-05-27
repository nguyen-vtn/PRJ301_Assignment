<%-- 
    Document   : notification-list
    Created on : 25 thg 5, 2026, 01:36:44
    Author     : Vuong Nguyen
--%>

<%@page import="java.util.List"%>
<%@page import="model.Notification"%>
<%@page import="model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    User currentUser = (User) session.getAttribute("user");

    if (currentUser == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }

    List<Notification> notifications = (List<Notification>) request.getAttribute("notifications");

    String backUrl = request.getContextPath() + "/login";
    String title = "Notifications";

    if ("Teacher".equals(currentUser.getRoleName())) {
        backUrl = request.getContextPath() + "/teacher/home.jsp";
        title = "Teacher Notifications";
    } else if ("Manager".equals(currentUser.getRoleName())) {
        backUrl = request.getContextPath() + "/manager/home.jsp";
        title = "Manager Notifications";
    } else if ("KitchenStaff".equals(currentUser.getRoleName())) {
        backUrl = request.getContextPath() + "/kitchen/home.jsp";
        title = "Kitchen Notifications";
    }

String readUrl = "";
String deleteUrl = "";

if ("Teacher".equals(currentUser.getRoleName())) {
    readUrl = request.getContextPath() + "/teacher/notification-read";
    deleteUrl = request.getContextPath() + "/teacher/notification-delete";
} else if ("Manager".equals(currentUser.getRoleName())) {
    readUrl = request.getContextPath() + "/manager/notification-read";
    deleteUrl = request.getContextPath() + "/manager/notification-delete";
} else if ("KitchenStaff".equals(currentUser.getRoleName())) {
    readUrl = request.getContextPath() + "/kitchen/notification-read";
    deleteUrl = request.getContextPath() + "/kitchen/notification-delete";
}
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title><%= title %></title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin.css">
    </head>
    <body>
        <div class="header">
            <h2><%= title %></h2>
        </div>

        <div class="container">
            <h2 class="page-title">Notification List</h2>

            <div class="table-wrapper">
                <table class="data-table">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Title</th>
                            <th>Message</th>
                            <th>Type</th>
                            <th>Created At</th>
                            <th>Status</th>
                            <th>Read At</th>
                            <th>Action</th>
                        </tr>
                    </thead>

                    <tbody>
                        <%
                            if (notifications != null && !notifications.isEmpty()) {
                                for (Notification n : notifications) {
                        %>
                        <tr>
                            <td><%= n.getUserNotificationID() %></td>
                            <td><%= n.getTitle() %></td>
                            <td>
                                <%
                                    String msg = n.getMessage();

                                    if (msg == null) {
                                        msg = "";
                                    }

                                    msg = msg.replace(". Lý do:", "\n- Lý do:");
                                    msg = msg.replace(". Báo trước", "\n- Trạng thái suất ăn: Báo trước");
                                    msg = msg.replace(". Báo sau", "\n- Trạng thái suất ăn: Báo sau");
                                    msg = msg.replace(". Cần cập nhật", "\n- Yêu cầu: Cần cập nhật");
                                    msg = msg.replace(" Cần cập nhật", "\n- Yêu cầu: Cần cập nhật");

                                    msg = "- " + msg;
                                %>

                                <div class="notification-message">
                                    <%= msg %>
                                </div>
                            </td>
                            <td><%= n.getNotificationType() %></td>
                            <td><%= n.getCreatedAt() %></td>
                            <td>
                                <%
                                    if (n.isIsRead()) {
                                %>
                                <span class="badge badge-active">Read</span>
                                <%
                                    } else {
                                %>
                                <span class="badge badge-pending">Unread</span>
                                <%
                                    }
                                %>
                            </td>
                            <td><%= n.getReadAt() == null ? "" : n.getReadAt() %></td>
                            <td>
                                <%
                                    if (!n.isIsRead()) {
                                %>
                                <a class="action-link"
                                   href="<%= readUrl %>?id=<%= n.getUserNotificationID() %>">
                                    Mark as Read
                                </a>
                                <br>
                                <%
                                    }
                                %>

                                <a class="action-link"
                                   href="<%= deleteUrl %>?id=<%= n.getUserNotificationID() %>"
                                   onclick="return confirm('Bạn có chắc muốn xóa thông báo này?');">
                                    Delete
                                </a>
                            </td>
                        </tr>
                        <%
                                }
                            } else {
                        %>
                        <tr>
                            <td colspan="8">No notifications found.</td>
                        </tr>
                        <%
                            }
                        %>
                    </tbody>
                </table>
            </div>

            <br>
            <a class="logout-link" href="<%= backUrl %>">Back to Dashboard</a>
            |
            <a class="logout-link" href="${pageContext.request.contextPath}/logout">Logout</a>
        </div>
    </body>
</html>