package com.redbusmaster.controller;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import com.redbusmaster.dao.BookingDAO;

@WebServlet("/cancelBooking")
public class CancelBookingServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int bookingId = Integer.parseInt(request.getParameter("bookingId"));

        BookingDAO.cancelBooking(bookingId);

        response.sendRedirect(request.getContextPath() + "/myBookings");
    }
}