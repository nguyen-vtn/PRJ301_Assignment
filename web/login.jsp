<%-- 
    Document   : login
    Created on : 23 thg 5, 2026, 21:15:21
    Author     : Vuong Nguyen
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Login - Kindergarten Kitchen</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/login.css">
    </head>
    <body>
        <div class="login-page">
            <div class="login-box">
                <h2 class="login-title">Kindergarten Kitchen</h2>
                <p class="login-subtitle">School meal management system</p>

                <%
                    String error = (String) request.getAttribute("error");
                    if (error != null) {
                %>
                <div class="error-message">
                    <%= error %>
                </div>
                <%
                    }
                %>

                <form action="${pageContext.request.contextPath}/login" method="post">
                    <div class="form-group">
                        <label>Username</label>
                        <input type="text" name="username" required>
                    </div>

                    <div class="form-group">
                        <label>Password</label>
                        <input type="password" name="password" required>
                    </div>

                    <button type="submit" class="btn-login">Login</button>
                </form>

                <div class="test-account">
                    <strong>Test account:</strong><br>
                    admin / 123456<br>
                    manager01 / 123456<br>
                    teacher01 / 123456<br>
                    parent01 / 123456<br>
                    kitchen01 / 123456
                </div>
            </div>
        </div>
    </body>
</html>
