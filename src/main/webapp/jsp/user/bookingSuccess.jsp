
<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>

<title>Booking Success</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

</head>

<body class="bg-light">

<div class="container mt-5 text-center">

<div class="card p-5 shadow">

<h2 class="text-success">Booking Confirmed 🎉</h2>

<h4>Your PNR Number</h4>

<h3 class="text-primary">
<%=request.getParameter("pnr")%>
</h3>

<p>Your seat has been successfully booked.</p>

<a href="<%=request.getContextPath()%>/myBookings"
class="btn btn-primary mt-3">

View My Bookings

</a>

</div>

</div>

</body>
</html>


