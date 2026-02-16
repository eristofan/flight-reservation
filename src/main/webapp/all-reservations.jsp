<%@ page contentType="text/html;charset=UTF-8" isELIgnored="false" %>
<%@ page import="com.airline.model.User" %>
<%@ page import="com.airline.model.ReservationView" %>
<%@ page import="java.util.List" %>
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

    List<ReservationView> reservations =
            (List<ReservationView>) request.getAttribute("reservations");
    if (reservations == null) {
        reservations = java.util.Collections.emptyList();
    }
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>All Reservations</title>
<link rel="stylesheet" href="css/style.css">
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
    <div class="card" style="width: 1000px; max-width: 95vw;">
        <h2>All Reserved Flights</h2>

        <table border="1">
            <tr>
                <th>Reservation #</th>
                <th>User</th>
                <th>Full Name</th>
                <th>Flight</th>
                <th>From</th>
                <th>To</th>
                <th>Departure</th>
                <th>Price</th>
                <th>Status</th>
            </tr>

            <%
                for (ReservationView r : reservations) {
            %>
            <tr>
                <td><%= r.getReservationId() %></td>
                <td><%= escapeHtml(r.getUsername()) %></td>
                <td><%= escapeHtml(r.getFullName()) %></td>
                <td><%= escapeHtml(r.getFlightNumber()) %></td>
                <td><%= escapeHtml(r.getOrigin()) %></td>
                <td><%= escapeHtml(r.getDestination()) %></td>
                <td><%= escapeHtml(r.getDepartureDate()) %></td>
                <td><%= escapeHtml(r.getTotalPrice()) %></td>
                <td><%= escapeHtml(r.getStatus()) %></td>
            </tr>
            <%
                }
            %>
        </table>

        <%
            if (reservations.isEmpty()) {
        %>
        <p>No reservations found yet.</p>
        <%
            }
        %>
    </div>
</div>

</body>
</html>
