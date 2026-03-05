package com.redbusmaster.controller;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.*;

import java.io.IOException;

import com.redbusmaster.dao.BookingDAO;
import com.redbusmaster.model.User;

@WebServlet("/bookSeat")
public class BookingServlet extends HttpServlet {

protected void doPost(HttpServletRequest request,HttpServletResponse response)
throws IOException,ServletException{

int tripId=Integer.parseInt(request.getParameter("tripId"));
String seatNumber=request.getParameter("seatNumber");

HttpSession session=request.getSession();
User user=(User)session.getAttribute("loggedUser");

int userId=user.getUserId();

// create booking first
int bookingId = BookingDAO.createBooking(tripId,userId,seatNumber);

// redirect to payment page
response.sendRedirect("jsp/user/payment.jsp?bookingId="+bookingId);

}
}