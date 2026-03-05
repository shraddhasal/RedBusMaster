package com.redbusmaster.controller;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

import com.redbusmaster.dao.BusDAO;
import com.redbusmaster.model.Bus;

@WebServlet("/manageBus")
public class BusServlet extends HttpServlet {

    // Show all buses
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("busList", BusDAO.getAllBuses());

        request.getRequestDispatcher("jsp/admin/manageBus.jsp")
               .forward(request, response);
    }

    // Add new bus
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String busNumber = request.getParameter("busNumber");
        String busType = request.getParameter("busType");
        int seats = Integer.parseInt(request.getParameter("totalSeats"));
        int operatorId = Integer.parseInt(request.getParameter("operatorId"));

        Bus bus = new Bus(0, busNumber, busType, seats, operatorId);

        BusDAO.addBus(bus);

        response.sendRedirect(request.getContextPath() + "/manageBus");
    }
}