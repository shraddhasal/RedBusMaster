package com.redbusmaster.controller;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.*;

import java.io.IOException;
import java.sql.*;

import com.redbusmaster.util.DBConnection;

@WebServlet("/registerUser")
public class RegisterServlet extends HttpServlet {

protected void doPost(HttpServletRequest request, HttpServletResponse response)
throws ServletException, IOException {

String name=request.getParameter("name");
String email=request.getParameter("email");
String password=request.getParameter("password");
String phone=request.getParameter("phone");

try(Connection con=DBConnection.getConnection()){

	String sql = "INSERT INTO users(name,email,password,phone,role,status) VALUES (?,?,?,?,?,?)";

	PreparedStatement ps = con.prepareStatement(sql);

	ps.setString(1, name);
	ps.setString(2, email);
	ps.setString(3, password);
	ps.setString(4, phone);
	ps.setString(5, "CUSTOMER");   // ✅ FIXED
	ps.setString(6, "ACTIVE");


	ps.executeUpdate();


response.sendRedirect("jsp/user/login.jsp");

}catch(Exception e){
e.printStackTrace();
}

}
}