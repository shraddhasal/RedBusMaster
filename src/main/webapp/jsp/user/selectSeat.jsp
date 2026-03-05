
<%@ page import="java.util.List"%>
<%@ page import="com.redbusmaster.model.Seat"%>

<!DOCTYPE html>
<html>
<head>

<title>Select Seat</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

<style>

.seat{
width:60px;
height:40px;
margin:5px;
border-radius:5px;
}

.available{
background:green;
color:white;
}

.booked{
background:red;
color:white;
}

</style>

</head>

<body class="bg-light">

<div class="container mt-5">

<h3>Select Seat</h3>

<form action="<%=request.getContextPath()%>/bookSeat" method="post">

<input type="hidden" name="tripId" value="<%=request.getAttribute("tripId")%>">

<div class="d-flex flex-wrap">

<%

List<Seat> seats = (List<Seat>)request.getAttribute("seatList");

for(Seat s:seats){

if("BOOKED".equals(s.getStatus())){

%>

<button class="seat booked" disabled>
<%=s.getSeatNumber()%>
</button>

<%

}else{

%>

<label class="seat available text-center">

<input type="radio" name="seatNumber"
value="<%=s.getSeatNumber()%>" required>

<%=s.getSeatNumber()%>

</label>

<%

}

}

%>

</div>

<br>

<button class="btn btn-success">Confirm Booking</button>

</form>

</div>

</body>
</html>
