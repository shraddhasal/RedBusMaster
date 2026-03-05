package com.redbusmaster.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

import com.redbusmaster.dao.TripDAO;
import com.redbusmaster.model.Trip;

@WebServlet("/searchTrip")
public class SearchTripServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String source = request.getParameter("source");
        String destination = request.getParameter("destination");

        List<Trip> trips = TripDAO.searchTrips(source, destination);

        request.setAttribute("tripList", trips);

        request.getRequestDispatcher("jsp/user/showTrips.jsp")
                .forward(request, response);
    }
}