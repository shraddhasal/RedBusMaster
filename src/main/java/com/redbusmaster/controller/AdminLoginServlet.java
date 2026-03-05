package com.redbusmaster.controller;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;

import com.redbusmaster.model.User;
import com.redbusmaster.util.DBConnection;

@WebServlet("/adminLogin")
public class AdminLoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try (Connection con = DBConnection.getConnection()) {

        	String sql = "SELECT * FROM users WHERE email=? AND role='ADMIN'";
        	PreparedStatement ps = con.prepareStatement(sql);
        	ps.setString(1, email);

        	ResultSet rs = ps.executeQuery();

        	if (rs.next()) {

        	    String dbPassword = rs.getString("password");

        	    System.out.println("Entered Password: " + password);
        	    System.out.println("DB Password: " + dbPassword);

        	    if (!dbPassword.equals(password)) {
        	        request.setAttribute("error", "Wrong Password!");
        	        request.getRequestDispatcher("jsp/admin/adminLogin.jsp")
        	                .forward(request, response);
        	        return;
        	    }

        	    User admin = new User();
        	    admin.setUserId(rs.getInt("user_id"));
        	    admin.setName(rs.getString("name"));
        	    admin.setEmail(rs.getString("email"));
        	    admin.setRole(rs.getString("role"));

        	    HttpSession session = request.getSession();
        	    session.setAttribute("loggedUser", admin);

        	    response.sendRedirect(request.getContextPath() + "/adminDashboard");

        	} else {

        	    request.setAttribute("error", "Admin Email Not Found!");
        	    request.getRequestDispatcher("jsp/admin/adminLogin.jsp")
        	            .forward(request, response);
        	}

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}