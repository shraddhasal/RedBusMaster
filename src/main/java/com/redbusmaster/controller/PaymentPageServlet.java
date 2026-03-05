package com.redbusmaster.controller;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/paymentPage")
public class PaymentPageServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int tripId = Integer.parseInt(request.getParameter("tripId"));
        String seatNumber = request.getParameter("seatNumber");

        request.setAttribute("tripId", tripId);
        request.setAttribute("seatNumber", seatNumber);

        request.getRequestDispatcher("jsp/user/payment.jsp")
                .forward(request, response);
    }
}