
<%@ page import="java.util.List" %>
<%@ page import="com.redbusmaster.model.Bus" %>

<!DOCTYPE html>
<html>
<head>
    <title>Manage Buses</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body{
            background:#f4f6f9;
        }
        .card{
            border-radius:12px;
        }
    </style>
</head>

<body>

<div class="container mt-5">

    <h2 class="mb-4">Bus Management</h2>

    <!-- ADD BUS FORM -->
    <div class="card p-4 mb-4 shadow">

        <h5 class="mb-3">Add New Bus</h5>

        <form action="<%=request.getContextPath()%>/manageBus" method="post">

            <div class="row g-3">

                <div class="col-md-3">
                    <input type="text" name="busNumber" class="form-control"
                           placeholder="Bus Number" required>
                </div>

                <div class="col-md-3">
                    <select name="busType" class="form-control">
                        <option value="AC">AC</option>
                        <option value="Non-AC">Non-AC</option>
                        <option value="Sleeper">Sleeper</option>
                        <option value="Seater">Seater</option>
                    </select>
                </div>

                <div class="col-md-2">
                    <input type="number" name="totalSeats"
                           class="form-control" placeholder="Total Seats" required>
                </div>

                <div class="col-md-2">
                    <input type="number" name="operatorId"
                           class="form-control" placeholder="Operator ID" required>
                </div>

                <div class="col-md-2">
                    <button type="submit" class="btn btn-success w-100">
                        Add Bus
                    </button>
                </div>

            </div>

        </form>

    </div>


    <!-- BUS LIST TABLE -->

    <div class="card p-4 shadow">

        <h5 class="mb-3">All Buses</h5>

        <table class="table table-bordered table-hover">

            <thead class="table-dark">
                <tr>
                    <th>ID</th>
                    <th>Bus Number</th>
                    <th>Bus Type</th>
                    <th>Total Seats</th>
                    <th>Operator ID</th>
                    <th>Action</th>
                </tr>
            </thead>

            <tbody>

            <%
                List<Bus> buses = (List<Bus>) request.getAttribute("busList");

                if(buses != null){
                    for(Bus bus : buses){
            %>

                <tr>
                    <td><%=bus.getBusId()%></td>
                    <td><%=bus.getBusNumber()%></td>
                    <td><%=bus.getBusType()%></td>
                    <td><%=bus.getTotalSeats()%></td>
                    <td><%=bus.getOperatorId()%></td>

                    <td>
                        <a href="<%=request.getContextPath()%>/deleteBus?busId=<%=bus.getBusId()%>"
                           class="btn btn-danger btn-sm">
                           Delete
                        </a>
                    </td>
                </tr>

            <%
                    }
                }
            %>

            </tbody>

        </table>

    </div>

</div>

</body>
</html>
