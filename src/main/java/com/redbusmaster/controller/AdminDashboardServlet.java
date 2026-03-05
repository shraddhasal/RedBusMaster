package com.redbusmaster.controller;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import com.redbusmaster.dao.AdminDAO;
import com.redbusmaster.model.User;

@WebServlet("/adminDashboard")
public class AdminDashboardServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("loggedUser");

        if (user == null || !"ADMIN".equals(user.getRole())) {
        	response.sendRedirect(request.getContextPath() + "/home.jsp");
            return;
        }

        request.setAttribute("totalUsers", AdminDAO.getTotalUsers());
        request.setAttribute("totalBookings", AdminDAO.getTotalBookings());
        request.setAttribute("cancelledBookings", AdminDAO.getCancelledBookings());
        request.setAttribute("totalRevenue", AdminDAO.getTotalRevenue());

        request.getRequestDispatcher("jsp/admin/adminDashboard.jsp")
                .forward(request, response);
    }
}