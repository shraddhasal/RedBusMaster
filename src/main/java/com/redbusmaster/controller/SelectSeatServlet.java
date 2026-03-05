package com.redbusmaster.controller;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

import com.redbusmaster.dao.SeatDAO;

@WebServlet("/selectSeat")
public class SelectSeatServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,HttpServletResponse response)
            throws ServletException,IOException{

        int tripId = Integer.parseInt(request.getParameter("tripId"));

        request.setAttribute("tripId",tripId);
        request.setAttribute("seatList",SeatDAO.getSeatsByTrip(tripId));

        request.getRequestDispatcher("jsp/user/selectSeat.jsp")
                .forward(request,response);
    }
}