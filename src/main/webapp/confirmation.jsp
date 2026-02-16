<%@ page contentType="text/html;charset=UTF-8" isELIgnored="false" %>
<!DOCTYPE html>
<html>
<head>
    <title>Reservation Confirmed</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<div class="header">
    <h1>Flight Reservation</h1>
    <div>
        <a href="search-flights">Search Flights</a>
        <a href="logout">Logout</a>
    </div>
</div>

<div class="center">
    <div class="card confirmation-card">
        <div class="confirmation-badge">Confirmed</div>
        <h2 class="confirmation-title">Reservation Successful</h2>
        <p class="confirmation-text">
            Your flight has been reserved successfully.
            You can now view all your bookings and continue searching for more flights.
        </p>

        <div class="confirmation-actions">
            <a href="my-reservations">
                <button type="button">View My Reservations</button>
            </a>
            <a href="all-reservations">
                <button type="button" class="btn-secondary">View All Reservations</button>
            </a>
            <a href="search-flights">
                <button type="button" class="btn-secondary">Search More Flights</button>
            </a>
        </div>
    </div>
</div>

</body>
</html>
