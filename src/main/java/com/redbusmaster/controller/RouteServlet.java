package com.redbusmaster.controller;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

import com.redbusmaster.dao.RouteDAO;
import com.redbusmaster.model.Route;

@WebServlet("/manageRoute")
public class RouteServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,HttpServletResponse response)
            throws ServletException,IOException{

        request.setAttribute("routeList",RouteDAO.getAllRoutes());

        request.getRequestDispatcher("jsp/admin/manageRoute.jsp")
                .forward(request,response);
    }

    protected void doPost(HttpServletRequest request,HttpServletResponse response)
            throws IOException{

        String source=request.getParameter("source");
        String destination=request.getParameter("destination");
        int distance=Integer.parseInt(request.getParameter("distance"));

        Route route=new Route(0,source,destination,distance);

        RouteDAO.addRoute(route);

        response.sendRedirect(request.getContextPath()+"/manageRoute");
    }
}