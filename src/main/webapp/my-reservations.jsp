<%@ page contentType="text/html;charset=UTF-8" isELIgnored="false" %>
<%@ page import="com.airline.model.User" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<%!
    private String escapeHtml(Object value) {
        String text = value == null ? "" : String.valueOf(value);
        return text.replace("&", "&amp;")
                   .replace("<", "&lt;")
                   .replace(">", "&gt;")
                   .replace("\"", "&quot;")
                   .replace("'", "&#x27;");
    }
%>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    List<Map<String, Object>> reservations =
            (List<Map<String, Object>>) request.getAttribute("reservations");
    if (reservations == null) {
        reservations = java.util.Collections.emptyList();
    }
%>
<html>
<head>
    <link rel="stylesheet" href="css/style.css">
    <title>My Reservations</title>
</head>
<body>

<div class="header">
    <h1>Flight Reservation</h1>
    <div>
        <a href="home.jsp">Home</a>
        <a href="search-flights">Search Flights</a>
        <a href="logout">Logout</a>
    </div>
</div>

<div class="center">
    <div class="card reservations-card">
        <h2>My Reservations</h2>

        <%
            if (reservations.isEmpty()) {
        %>
            <p class="empty-message">You have no reservations yet.</p>
        <%
            } else {
        %>
            <table border="1">
                <tr>
                    <th>Flight</th>
                    <th>Price</th>
                    <th>Status</th>
                </tr>
                <%
                    for (Map<String, Object> r : reservations) {
                        String status = String.valueOf(r.get("status"));
                        String statusClass = "status-pill";
                        if ("CONFIRMED".equalsIgnoreCase(status)) {
                            statusClass += " status-confirmed";
                        }
                %>
                <tr>
                    <td><%= escapeHtml(r.get("flight")) %></td>
                    <td>€ <%= escapeHtml(r.get("price")) %></td>
                    <td><span class="<%= statusClass %>"><%= escapeHtml(status) %></span></td>
                </tr>
                <%
                    }
                %>
            </table>
        <%
            }
        %>
    </div>
</div>

</body>
</html>
