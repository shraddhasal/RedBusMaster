package com.redbusmaster.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

import com.redbusmaster.dao.BusDAO;
import com.redbusmaster.dao.RouteDAO;
import com.redbusmaster.dao.TripDAO;
import com.redbusmaster.model.Trip;

@WebServlet("/manageTrip")
public class TripServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,HttpServletResponse response)
            throws ServletException,IOException{

        request.setAttribute("tripList", TripDAO.getAllTrips());

        request.setAttribute("busList", BusDAO.getAllBuses());
        request.setAttribute("routeList", RouteDAO.getAllRoutes());

        request.getRequestDispatcher("jsp/admin/manageTrip.jsp")
                .forward(request,response);
    }
    // Add new trip
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {

            int busId = Integer.parseInt(request.getParameter("busId"));
            int routeId = Integer.parseInt(request.getParameter("routeId"));

            String departure = request.getParameter("departure");
            String arrival = request.getParameter("arrival");

            double fare = Double.parseDouble(request.getParameter("fare"));

            Trip trip = new Trip(0, busId, routeId, departure, arrival, fare);

            TripDAO.addTrip(trip);

        } catch (Exception e) {
            e.printStackTrace();
        }

        response.sendRedirect(request.getContextPath() + "/manageTrip");
    }
}