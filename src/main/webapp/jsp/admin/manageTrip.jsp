
<%@ page import="java.util.List" %>
<%@ page import="com.redbusmaster.model.Trip" %>
<%@ page import="com.redbusmaster.model.Bus" %>
<%@ page import="com.redbusmaster.model.Route" %>

<!DOCTYPE html>
<html>
<head>
<title>Manage Trips</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

</head>

<body class="bg-light">

<div class="container mt-5">

<h3 class="mb-4">Trip Management</h3>

<form action="<%=request.getContextPath()%>/manageTrip" method="post" class="row g-3 mb-4">

<!-- BUS DROPDOWN -->

<div class="col-md-2">

<select name="busId" class="form-control">

<%
List<Bus> buses = (List<Bus>)request.getAttribute("busList");

if(buses!=null){
for(Bus b:buses){
%>

<option value="<%=b.getBusId()%>">
<%=b.getBusNumber()%>
</option>

<%
}
}
%>

</select>

</div>

<!-- ROUTE DROPDOWN -->

<div class="col-md-3">

<select name="routeId" class="form-control">

<%
List<Route> routes = (List<Route>)request.getAttribute("routeList");

if(routes!=null){
for(Route r:routes){
%>

<option value="<%=r.getRouteId()%>">
<%=r.getSource()%> → <%=r.getDestination()%>
</option>

<%
}
}
%>

</select>

</div>

<div class="col-md-2">
<input type="datetime-local" name="departure" class="form-control">
</div>

<div class="col-md-2">
<input type="datetime-local" name="arrival" class="form-control">
</div>

<div class="col-md-2">
<input type="number" name="fare" class="form-control" placeholder="Fare">
</div>

<div class="col-md-1">
<button class="btn btn-success w-100">Add</button>
</div>

</form>

<!-- TRIP TABLE -->

<table class="table table-bordered bg-white">

<thead class="table-dark">
<tr>
<th>ID</th>
<th>Bus</th>
<th>Route</th>
<th>Departure</th>
<th>Arrival</th>
<th>Fare</th>
</tr>
</thead>

<tbody>

<%
List<Trip> trips=(List<Trip>)request.getAttribute("tripList");

if(trips!=null){
for(Trip t:trips){
%>

<tr>

<td><%=t.getTripId()%></td>
<td><%=t.getBusId()%></td>
<td><%=t.getRouteId()%></td>
<td><%=t.getDepartureTime()%></td>
<td><%=t.getArrivalTime()%></td>
<td><%=t.getFare()%></td>

</tr>

<%
}
}
%>

</tbody>

</table>

</div>

</body>
</html>

