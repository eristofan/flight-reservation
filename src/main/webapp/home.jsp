<%@ page contentType="text/html;charset=UTF-8" isELIgnored="false" %>
<%@ page import="com.airline.model.User" %>

<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    String safeFullName = user.getFullName() == null ? "" :
            user.getFullName().replace("&", "&amp;")
                              .replace("<", "&lt;")
                              .replace(">", "&gt;")
                              .replace("\"", "&quot;")
                              .replace("'", "&#x27;");
    String safeRole = user.getRole() == null ? "" :
            user.getRole().replace("&", "&amp;")
                          .replace("<", "&lt;")
                          .replace(">", "&gt;")
                          .replace("\"", "&quot;")
                          .replace("'", "&#x27;");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Home</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<div class="header">
    <h1>Flight Reservation</h1>
    <div>
        <a href="search-flights">Search Flights</a>
        <a href="my-reservations">My Reservations</a>
        <a href="all-reservations">All Reservations</a>
        <a href="logout">Logout</a>
    </div>
</div>

<div class="center">
    <div class="card">

        <h2>Welcome 👋</h2>

        <p style="margin-top: 15px;">
            Hello <b><%= safeFullName %></b>
        </p>

        <p>
            You are logged in as:
            <b><%= safeRole %></b>
        </p>

        <div style="margin-top: 25px;">
            <a href="search-flights">
                <button>Search Flights</button>
            </a>
        </div>

        <div style="margin-top: 10px;">
            <a href="my-reservations">
                <button>My Reservations</button>
            </a>
        </div>

        <div style="margin-top: 10px;">
            <a href="all-reservations">
                <button>All Reservations</button>
            </a>
        </div>

    </div>
</div>

</body>
</html>
