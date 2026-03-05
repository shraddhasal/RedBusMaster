package com.redbusmaster.controller;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import com.redbusmaster.dao.BookingDAO;
import com.redbusmaster.dao.PaymentDAO;
import com.redbusmaster.model.User;

@WebServlet("/processPayment")
public class ProcessPaymentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int tripId = Integer.parseInt(request.getParameter("tripId"));
        String seatNumber = request.getParameter("seatNumber");

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("loggedUser");

        if (user == null) {
            response.sendRedirect("jsp/user/login.jsp");
            return;
        }

        int userId = user.getUserId();

        // 1️⃣ Create booking with real user
        int bookingId = BookingDAO.createBooking(tripId, userId, seatNumber);

        // 2️⃣ Save payment
        PaymentDAO.savePayment(bookingId, 500, "CARD");

        // 3️⃣ Update seat
        BookingDAO.updateSeatStatus(tripId, seatNumber);

        request.setAttribute("bookingId", bookingId);
        request.getRequestDispatcher("jsp/user/bookingSuccess.jsp")
                .forward(request, response);
    }
}