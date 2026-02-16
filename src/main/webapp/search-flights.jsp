<%@ page contentType="text/html;charset=UTF-8" isELIgnored="false" %>
<%@ page import="com.airline.model.User" %>
<%@ page import="com.airline.model.Flight" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Collections" %>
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

    private String escapeJs(Object value) {
        String text = value == null ? "" : String.valueOf(value);
        return text.replace("\\", "\\\\")
                   .replace("'", "\\'")
                   .replace("\"", "\\\"")
                   .replace("\n", "\\n")
                   .replace("\r", "\\r");
    }
%>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    List<Flight> flights = (List<Flight>) request.getAttribute("flights");
    List<String> originOptions = (List<String>) request.getAttribute("originOptions");
    List<String> destinationOptions = (List<String>) request.getAttribute("destinationOptions");
    Map<String, List<String>> destinationMap = (Map<String, List<String>>) request.getAttribute("destinationMap");
    if (originOptions == null) {
        originOptions = Collections.emptyList();
    }
    if (destinationOptions == null) {
        destinationOptions = Collections.emptyList();
    }
    if (destinationMap == null) {
        destinationMap = Collections.emptyMap();
    }
    String originParam = request.getParameter("origin");
    String destinationParam = request.getParameter("destination");
    String error = (String) request.getAttribute("error");
%>

<html>
<head>
    <title>Search Flights</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<div class="header">
    <h1>Flight Reservation</h1>
    <div>
        <a href="home.jsp">Home</a>
        <a href="logout">Logout</a>
    </div>
</div>

<div class="center">
    <div class="card search-card">

        <h2>Search Flights</h2>

        <form action="search-flights" method="get">
            <input type="text" name="origin" placeholder="Origin" required
                   list="originSuggestions" value="<%= originParam == null ? "" : escapeHtml(originParam) %>">
            <datalist id="originSuggestions">
                <%
                    for (String originOption : originOptions) {
                %>
                <option value="<%= escapeHtml(originOption) %>"></option>
                <%
                    }
                %>
            </datalist>

            <input type="text" name="destination" placeholder="Destination" required
                   list="destinationSuggestions" value="<%= destinationParam == null ? "" : escapeHtml(destinationParam) %>">
            <datalist id="destinationSuggestions">
                <%
                    for (String destinationOption : destinationOptions) {
                %>
                <option value="<%= escapeHtml(destinationOption) %>"></option>
                <%
                    }
                %>
            </datalist>
            <button type="submit">Search</button>
        </form>

        <%
            if (flights != null && !flights.isEmpty()) {
        %>
            <div class="flight-results">
                <%
                    for (Flight f : flights) {
                %>
                <div class="flight-item">
                    <div class="flight-info">
                        <div class="flight-route">
                            <strong><%= escapeHtml(f.getOrigin()) %></strong>
                            <span>→</span>
                            <strong><%= escapeHtml(f.getDestination()) %></strong>
                        </div>
                        <div class="flight-meta">
                            <span>Flight: <%= escapeHtml(f.getFlightNumber()) %></span>
                            <span>Departure: <%= escapeHtml(f.getDepartureDate()) %></span>
                            <span>Price: € <%= escapeHtml(f.getPrice()) %></span>
                        </div>
                    </div>
                    <form action="reserve" method="post" class="flight-action">
                        <input type="hidden" name="flightId" value="<%= f.getId() %>">
                        <button type="submit">Reserve</button>
                    </form>
                </div>
                <%
                    }
                %>
            </div>
        <%
            }
        %>

        <%
            if (originParam != null && destinationParam != null &&
                (flights == null || flights.isEmpty())) {
        %>
            <p>No flights found.</p>
        <%
            }
            if (error != null && !error.isBlank()) {
        %>
            <p class="error"><%= escapeHtml(error) %></p>
        <%
            }
        %>

    </div>
</div>

<script>
    const allDestinationOptions = [
        <% for (int i = 0; i < destinationOptions.size(); i++) { %>
        '<%= escapeJs(destinationOptions.get(i)) %>'<%= (i + 1 < destinationOptions.size()) ? "," : "" %>
        <% } %>
    ];

    const destinationMap = {
        <%
            int mapIndex = 0;
            for (Map.Entry<String, List<String>> entry : destinationMap.entrySet()) {
        %>
        '<%= escapeJs(entry.getKey()) %>': [
            <%
                List<String> values = entry.getValue();
                for (int i = 0; i < values.size(); i++) {
            %>
            '<%= escapeJs(values.get(i)) %>'<%= (i + 1 < values.size()) ? "," : "" %>
            <%
                }
            %>
        ]<%= (++mapIndex < destinationMap.size()) ? "," : "" %>
        <%
            }
        %>
    };

    const originInput = document.querySelector('input[name="origin"]');
    const destinationInput = document.querySelector('input[name="destination"]');
    const destinationList = document.getElementById('destinationSuggestions');

    function getDestinationsForOrigin(originValue) {
        if (!originValue) return allDestinationOptions;

        const normalizedInput = originValue.trim().toLowerCase();
        for (const [origin, destinations] of Object.entries(destinationMap)) {
            if (origin.toLowerCase() === normalizedInput) {
                return destinations;
            }
        }
        return allDestinationOptions;
    }

    function renderDestinationSuggestions(values) {
        destinationList.innerHTML = '';
        values.forEach((value) => {
            const option = document.createElement('option');
            option.value = value;
            destinationList.appendChild(option);
        });
    }

    function syncDestinationSuggestions() {
        const allowedValues = getDestinationsForOrigin(originInput.value);
        renderDestinationSuggestions(allowedValues);

        const currentDestination = destinationInput.value.trim().toLowerCase();
        if (currentDestination && !allowedValues.some(v => v.toLowerCase() === currentDestination)) {
            destinationInput.value = '';
        }
    }

    originInput.addEventListener('input', syncDestinationSuggestions);
    syncDestinationSuggestions();
</script>

</body>
</html>
