
<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
<title>Payment</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

</head>

<body class="bg-light">

<div class="container mt-5">

<div class="card p-4 shadow text-center">

<h3>Complete Payment</h3>

<form action="<%=request.getContextPath()%>/paymentSuccess" method="post">

<input type="hidden" name="bookingId"
value="<%=request.getParameter("bookingId")%>">

<button class="btn btn-success mt-3">
Pay Now
</button>

</form>

</div>

</div>

</body>
</html>
