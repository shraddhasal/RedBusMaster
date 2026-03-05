package com.redbusmaster.controller;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.*;

import java.io.IOException;
import java.sql.*;

import com.redbusmaster.model.User;
import com.redbusmaster.util.DBConnection;

@WebServlet("/loginUser")
public class LoginServlet extends HttpServlet {

protected void doPost(HttpServletRequest request,HttpServletResponse response)
throws ServletException,IOException{

String email=request.getParameter("email");
String password=request.getParameter("password");

try(Connection con=DBConnection.getConnection()){

String sql="SELECT * FROM users WHERE email=? AND password=?";

PreparedStatement ps=con.prepareStatement(sql);

ps.setString(1,email);
ps.setString(2,password);

ResultSet rs=ps.executeQuery();

if(rs.next()){

User user=new User();

user.setUserId(rs.getInt("user_id"));
user.setName(rs.getString("name"));
user.setEmail(rs.getString("email"));
user.setRole(rs.getString("role"));

HttpSession session=request.getSession();

session.setAttribute("loggedUser",user);

response.sendRedirect("home.jsp");

}else{

response.sendRedirect("jsp/user/login.jsp");

}

}catch(Exception e){
e.printStackTrace();
}

}
}