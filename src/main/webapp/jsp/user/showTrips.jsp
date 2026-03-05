<%@ page import="java.util.List"%>
<%@ page import="com.redbusmaster.model.Trip"%>

<!DOCTYPE html>
<html>
<head>

<title>Available Buses</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

</head>

<body class="bg-light">

<div class="container mt-5">

<h3 class="mb-4">Available Buses</h3>

<table class="table table-bordered bg-white">

<thead class="table-dark">

<tr>
<th>Trip ID</th>
<th>Bus</th>
<th>Departure</th>
<th>Arrival</th>
<th>Fare</th>
<th>Book</th>
</tr>

</thead>

<tbody>

<%

List<Trip> trips = (List<Trip>)request.getAttribute("tripList");

if(trips!=null && trips.size()>0){

for(Trip t:trips){

%>

<tr>

<td><%=t.getTripId()%></td>

<td><%=t.getBusId()%></td>

<td><%=t.getDepartureTime()%></td>

<td><%=t.getArrivalTime()%></td>

<td>₹ <%=t.getFare()%></td>

<td>

<a href="<%=request.getContextPath()%>/selectSeat?tripId=<%=t.getTripId()%>"
class="btn btn-primary btn-sm">

Select Seat

</a>

</td>

</tr>

<%

}

}else{

%>

<tr>

<td colspan="6" class="text-center">

No buses available

</td>

</tr>

<%

}

%>

</tbody>

</table>

</div>

</body>
</html>
