<%-- 
    Document   : access-denied
    Created on : 23 thg 5, 2026, 22:20:53
    Author     : Vuong Nguyen
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Access Denied</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css">
    </head>
    <body>
        <div class="header">
            <h2>Access Denied</h2>
        </div>

        <div class="container">
            <div class="card">
                <h3>Bạn không có quyền truy cập trang này.</h3>
                <p>Vui lòng quay lại đúng khu vực chức năng của bạn.</p>
                <a class="logout-link" href="${pageContext.request.contextPath}/logout">Logout</a>
            </div>
        </div>
    </body>
</html>
