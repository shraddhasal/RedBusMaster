package com.redbusmaster.controller;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.*;

import java.io.IOException;

import com.redbusmaster.dao.BookingDAO;

@WebServlet("/paymentSuccess")
public class PaymentSuccessServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int bookingId = Integer.parseInt(request.getParameter("bookingId"));

        // Generate PNR
        String pnr = "RBM" + System.currentTimeMillis();

        // Confirm booking
        BookingDAO.confirmBooking(bookingId, pnr);

        // Redirect to success page
        response.sendRedirect("jsp/user/bookingSuccess.jsp?pnr=" + pnr);
    }
}