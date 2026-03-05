<%@ page import="com.redbusmaster.model.User" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Red Bus Master - Book Bus Tickets Online</title>

    <!-- Bootstrap 5 -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

    <!-- Font Awesome -->
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.2/css/all.min.css" rel="stylesheet">

    <!-- Google Font -->
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600;700&display=swap" rel="stylesheet">

    <style>
        body {
            font-family: 'Poppins', sans-serif;
            background: #f4f6f9;
        }

        /* Navbar */
        .navbar {
            background: #d32f2f;
            box-shadow: 0 3px 10px rgba(0,0,0,0.15);
        }

        .navbar-brand {
            font-weight: 700;
            color: white !important;
        }

        .nav-link {
            color: white !important;
            font-weight: 500;
        }

        /* Hero */
        .hero {
            background: linear-gradient(rgba(0,0,0,0.65), rgba(0,0,0,0.65)),
                        url('https://images.unsplash.com/photo-1507525428034-b723cf961d3e');
            background-size: cover;
            background-position: center;
            height: 500px;
            display: flex;
            align-items: center;
            justify-content: center;
        }

        .search-box {
            background: white;
            padding: 35px;
            border-radius: 18px;
            box-shadow: 0 15px 35px rgba(0,0,0,0.3);
            max-width: 1000px;
            width: 100%;
        }

        .btn-search {
            background: #d32f2f;
            color: white;
            font-weight: 600;
        }

        .btn-search:hover {
            background: #b71c1c;
        }

        /* Section Titles */
        .section-title {
            font-weight: 700;
            margin-bottom: 40px;
        }

        /* Cards */
        .custom-card {
            border: none;
            border-radius: 15px;
            transition: 0.3s;
        }

        .custom-card:hover {
            transform: translateY(-8px);
            box-shadow: 0 10px 25px rgba(0,0,0,0.15);
        }

        /* Stats */
        .stats {
            background: #d32f2f;
            color: white;
            padding: 60px 0;
        }

        .stats h3 {
            font-weight: 700;
        }

        footer {
            background: #212529;
            color: white;
            padding: 40px 0;
        }

        footer a {
            color: #ccc;
            text-decoration: none;
        }

        footer a:hover {
            color: white;
        }
    </style>
</head>

<body>

<!-- Navbar -->
<nav class="navbar navbar-expand-lg sticky-top">
    <div class="container">
        <a class="navbar-brand" href="home.jsp">
            <i class="fa-solid fa-bus"></i> Red Bus Master
        </a>

        <ul class="navbar-nav ms-auto">

<%
    User loggedUser = (User) session.getAttribute("loggedUser");

    if (loggedUser == null) {
%>

        <!-- If NOT logged in -->
        <li class="nav-item">
            <a class="nav-link" href="jsp/user/login.jsp">Login</a>
        </li>
        <li class="nav-item">
            <a class="nav-link" href="jsp/user/register.jsp">Register</a>
        </li>

<%
    } else {
%>

        <!-- If Logged In -->
        <li class="nav-item">
            <a class="nav-link" href="<%=request.getContextPath()%>/myBookings">
                My Bookings
            </a>
        </li>

        <li class="nav-item">
            <span class="nav-link">
                Hi, <%= loggedUser.getName() %>
            </span>
        </li>

        <li class="nav-item">
            <a class="nav-link" href="<%=request.getContextPath()%>/logout">
                Logout
            </a>
        </li>

<%
    }
%>

</ul>
    </div>
</nav>

<!-- Hero Section -->
<div class="hero">
    <div class="search-box">

        <h3 class="text-center mb-4 fw-bold">Find & Book Your Bus Tickets</h3>

        <form action="${pageContext.request.contextPath}/searchTrip" method="post">
            <div class="row g-3">

                <div class="col-md-3">
                    <input type="text" name="source" class="form-control" placeholder="From">
                </div>

                <div class="col-md-3">
                    <input type="text" name="destination" class="form-control" placeholder="To">
                </div>

                <div class="col-md-3">
                    <input type="date" name="date" class="form-control">
                </div>

                <div class="col-md-3">
                    <button type="submit" class="btn btn-search w-100">
                        <i class="fa-solid fa-magnifying-glass"></i> Search Buses
                    </button>
                </div>

            </div>
        </form>

    </div>
</div>

<!-- Popular Routes -->
<div class="container my-5">
    <h2 class="text-center section-title">Popular Routes</h2>
    <div class="row">

        <div class="col-md-4">
            <div class="card custom-card p-4 text-center">
                <h5>Pune → Mumbai</h5>
                <p>Starting ₹350</p>
            </div>
        </div>

        <div class="col-md-4">
            <div class="card custom-card p-4 text-center">
                <h5>Pune → Bangalore</h5>
                <p>Starting ₹1200</p>
            </div>
        </div>

        <div class="col-md-4">
            <div class="card custom-card p-4 text-center">
                <h5>Mumbai → Goa</h5>
                <p>Starting ₹800</p>
            </div>
        </div>

    </div>
</div>

<!-- Offers Section -->
<div class="container my-5">
    <h2 class="text-center section-title">Offers For You</h2>
    <div class="row">

        <div class="col-md-6">
            <div class="card custom-card p-4">
                <h5><i class="fa-solid fa-tags text-danger"></i> FESTIVE50</h5>
                <p>Get 50% off up to ₹300 on your first booking.</p>
            </div>
        </div>

        <div class="col-md-6">
            <div class="card custom-card p-4">
                <h5><i class="fa-solid fa-gift text-danger"></i> WELCOME100</h5>
                <p>Flat ₹100 cashback for new users.</p>
            </div>
        </div>

    </div>
</div>

<!-- Stats Section -->
<div class="stats text-center">
    <div class="container">
        <div class="row">
            <div class="col-md-3">
                <h3>10K+</h3>
                <p>Daily Users</p>
            </div>
            <div class="col-md-3">
                <h3>500+</h3>
                <p>Routes</p>
            </div>
            <div class="col-md-3">
                <h3>1000+</h3>
                <p>Buses</p>
            </div>
            <div class="col-md-3">
                <h3>4.8 ⭐</h3>
                <p>Customer Rating</p>
            </div>
        </div>
    </div>
</div>

<!-- Footer -->
<footer>
    <div class="container text-center">
        <p>© 2026 Red Bus Master | Designed by Shraddha 🚀</p>
        <p>
            <a href="#">About Us</a> |
            <a href="#">Contact</a> |
            <a href="#">Privacy Policy</a>
        </p>
    </div>
</footer>

</body>
</html>

