package com.redbusmaster.dao;

import java.sql.*;
import java.util.*;
import com.redbusmaster.model.Route;
import com.redbusmaster.util.DBConnection;

public class RouteDAO {

    public static void addRoute(Route route){

        try(Connection con=DBConnection.getConnection()){

            String sql="INSERT INTO routes(source,destination,distance) VALUES(?,?,?)";

            PreparedStatement ps=con.prepareStatement(sql);
            ps.setString(1,route.getSource());
            ps.setString(2,route.getDestination());
            ps.setInt(3,route.getDistanceKm());

            ps.executeUpdate();

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public static List<Route> getAllRoutes(){

        List<Route> list=new ArrayList<>();

        try(Connection con=DBConnection.getConnection()){

            String sql="SELECT * FROM routes";
            PreparedStatement ps=con.prepareStatement(sql);

            ResultSet rs=ps.executeQuery();

            while(rs.next()){

                Route r=new Route(
                        rs.getInt("route_id"),
                        rs.getString("source"),
                        rs.getString("destination"),
                        rs.getInt("distance")
                );

                list.add(r);
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return list;
    }

    public static void deleteRoute(int id){

        try(Connection con=DBConnection.getConnection()){

            String sql="DELETE FROM routes WHERE route_id=?";
            PreparedStatement ps=con.prepareStatement(sql);

            ps.setInt(1,id);
            ps.executeUpdate();

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}