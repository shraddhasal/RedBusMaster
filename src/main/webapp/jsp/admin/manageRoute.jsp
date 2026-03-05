<%@ page import="java.util.List"%>
<%@ page import="com.redbusmaster.model.Route"%>

<!DOCTYPE html>
<html>
<head>
<title>Manage Routes</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<div class="container mt-5">

<h3 class="mb-4">Route Management</h3>

<form action="<%=request.getContextPath()%>/manageRoute" method="post" class="row g-3 mb-4">

<div class="col-md-3">
<input type="text" name="source" class="form-control" placeholder="Source City">
</div>

<div class="col-md-3">
<input type="text" name="destination" class="form-control" placeholder="Destination City">
</div>

<div class="col-md-3">
<input type="number" name="distance" class="form-control" placeholder="Distance KM">
</div>

<div class="col-md-3">
<button class="btn btn-success w-100">Add Route</button>
</div>

</form>

<table class="table table-bordered bg-white">

<thead class="table-dark">
<tr>
<th>ID</th>
<th>Source</th>
<th>Destination</th>
<th>Distance</th>
</tr>
</thead>

<tbody>

<%
List<Route> routes=(List<Route>)request.getAttribute("routeList");

if(routes!=null){
for(Route r:routes){
%>

<tr>
<td><%=r.getRouteId()%></td>
<td><%=r.getSource()%></td>
<td><%=r.getDestination()%></td>
<td><%=r.getDistanceKm()%> km</td>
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

