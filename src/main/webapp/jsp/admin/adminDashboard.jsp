<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body { background:#f4f6f9; }

        .card {
            border-radius: 15px;
            padding: 25px;
            box-shadow: 0 8px 20px rgba(0,0,0,0.1);
        }

        .stat-number {
            font-size: 28px;
            font-weight: bold;
        }
        .card:hover{
transform: translateY(-6px);
transition:0.3s;
box-shadow:0 15px 30px rgba(0,0,0,0.2);
}
    </style>
</head>

<body>

<div class="container mt-5">

    <h2 class="mb-4">Admin Dashboard</h2>

    <div class="row g-4">

        <div class="col-md-3">
            <div class="card text-center bg-primary text-white">
                <div>Total Users</div>
                <div class="stat-number">${totalUsers}</div>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card text-center bg-success text-white">
                <div>Total Bookings</div>
                <div class="stat-number">${totalBookings}</div>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card text-center bg-danger text-white">
                <div>Cancelled</div>
                <div class="stat-number">${cancelledBookings}</div>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card text-center bg-dark text-white">
                <div>Total Revenue</div>
                <div class="stat-number"> ${totalRevenue}</div>
            </div>
        </div>

    </div>

<!-- Management Section -->

<div class="container mt-5">

<h4 class="mb-4">Management Panel</h4>

<div class="row g-4">

<!-- Manage Bus -->
<div class="col-md-4">
<a href="<%=request.getContextPath()%>/manageBus" style="text-decoration:none">

<div class="card text-center p-4 shadow">

<h5>Manage Buses</h5>

<p>Add, Update, Delete buses</p>

<button class="btn btn-primary">
Open Bus Manager
</button>

</div>

</a>
</div>


<!-- Manage Route -->
<div class="col-md-4">
<a href="<%=request.getContextPath()%>/manageRoute" style="text-decoration:none">

<div class="card text-center p-4 shadow">

<h5>Manage Routes</h5>

<p>Create and manage routes</p>

<button class="btn btn-success">
Open Route Manager
</button>

</div>

</a>
</div>


<!-- Manage Trip -->
<div class="col-md-4">
<a href="<%=request.getContextPath()%>/manageTrip" style="text-decoration:none">

<div class="card text-center p-4 shadow">

<h5>Manage Trips</h5>

<p>Schedule bus trips</p>

<button class="btn btn-danger">
Open Trip Manager
</button>

</div>

</a>
</div>

</div>

</div>

</div>

</body>
</html>

