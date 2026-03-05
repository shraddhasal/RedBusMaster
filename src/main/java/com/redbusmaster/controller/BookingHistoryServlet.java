package com.redbusmaster.controller;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

import com.redbusmaster.dao.BookingDAO;
import com.redbusmaster.model.User;

@WebServlet("/myBookings")
public class BookingHistoryServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("loggedUser");

        if (user == null) {
            response.sendRedirect("jsp/user/login.jsp");
            return;
        }

        List<Object[]> bookings = BookingDAO.getUserBookings(user.getUserId());

        request.setAttribute("bookingList", bookings);
        request.getRequestDispatcher("jsp/user/bookingHistory.jsp")
                .forward(request, response);
    }
}