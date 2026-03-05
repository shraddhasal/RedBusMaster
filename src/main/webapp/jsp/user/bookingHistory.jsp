<%@ page import="java.util.List" %>

<!DOCTYPE html>
<html>
<head>
    <title>My Bookings</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body style="background:#f4f6f9">

<div class="container mt-5">

    <h3 class="mb-4 fw-bold">My Bookings</h3>

    <%
        List<Object[]> bookings = (List<Object[]>) request.getAttribute("bookingList");

        if (bookings == null || bookings.isEmpty()) {
    %>
        <div class="alert alert-info">No bookings found.</div>
    <%
        } else {
    %>

    <table class="table table-bordered table-hover bg-white shadow">
        <thead class="table-danger">
            <tr>
                <th>PNR</th>
                <th>Route</th>
                <th>Departure</th>
                <th>Seat</th>
                <th>Booking Status</th>
                <th>Payment</th>
            </tr>
        </thead>
        <tbody>

        <%
            for (Object[] row : bookings) {
        %>

            <tr>
    <td><%= row[1] %></td>
    <td><%= row[5] %> To <%= row[6] %></td>
    <td><%= row[4] %></td>
    <td><%= row[2] %></td>

    <td>
        <% if ("CONFIRMED".equals(row[3])) { %>
            <span class="badge bg-success">CONFIRMED</span>
        <% } else { %>
            <span class="badge bg-danger">CANCELLED</span>
        <% } %>
    </td>

    <td>
        <span class="badge bg-primary"><%= row[7] %></span>
    </td>

    <td>
        <% if ("CONFIRMED".equals(row[3])) { %>
            <form action="<%=request.getContextPath()%>/cancelBooking" method="post">
                <input type="hidden" name="bookingId" value="<%= row[0] %>">
                <button type="submit" class="btn btn-sm btn-danger">
                    Cancel
                </button>
            </form>
        <% } %>
    </td>
</tr>

        <%
            }
        %>

        </tbody>
    </table>

    <%
        }
    %>

</div>

</body>
</html>

