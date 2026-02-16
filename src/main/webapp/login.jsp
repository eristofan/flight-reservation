<%@ page contentType="text/html;charset=UTF-8" isELIgnored="false" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<div class="center">
    <div class="card">
        <h2>Login</h2>

        <form action="login" method="post">
            <input type="text" name="username" placeholder="Username" required>
            <input type="password" name="password" placeholder="Password" required>
            <button type="submit">Login</button>
        </form>

        <div class="link">
            Nuk ke llogari?
            <a href="register.jsp">Regjistrohu</a>
        </div>

        <%
            String error = (String) request.getAttribute("error");
            if (error != null && !error.isBlank()) {
        %>
            <div class="error"><%= error %></div>
        <%
            }
        %>
    </div>
</div>
</body>
</html>
