<%@ page import="java.util.List" %>
<%@ page import="com.redbusmaster.model.Seat" %>

<!DOCTYPE html>
<html>
<head>
    <title>Select Seat</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body { background: #f4f6f9; }

        .seat {
            width: 50px;
            height: 50px;
            margin: 8px;
            border-radius: 8px;
            text-align: center;
            line-height: 50px;
            font-weight: bold;
            cursor: pointer;
        }

        .available {
            background: #4caf50;
            color: white;
        }

        .booked {
            background: #e53935;
            color: white;
            cursor: not-allowed;
        }

        .selected {
            background: #ff9800 !important;
        }
    </style>

    <script>
        function selectSeat(element) {
            if (!element.classList.contains("booked")) {
                element.classList.toggle("selected");
                document.getElementById("seatNumber").value = element.innerText;
            }
        }
    </script>
</head>

<body>

<div class="container mt-5">
    <h3 class="mb-4">Select Your Seat</h3>

    <%
        List<Seat> seats = (List<Seat>) request.getAttribute("seatList");
        int tripId = (Integer) request.getAttribute("tripId");
    %>

    <div class="d-flex flex-wrap">

        <% for (Seat seat : seats) { %>

            <div class="seat <%= seat.getStatus().equals("BOOKED") ? "booked" : "available" %>"
                 onclick="selectSeat(this)">
                <%= seat.getSeatNumber() %>
            </div>

        <% } %>

    </div>

    <form action="<%=request.getContextPath()%>/paymentPage" method="post" class="mt-4">
        <input type="hidden" name="tripId" value="<%= tripId %>">
        <input type="hidden" id="seatNumber" name="seatNumber">
        <button type="submit" class="btn btn-danger">Proceed to Booking</button>
    </form>

</div>

</body>
</html>

