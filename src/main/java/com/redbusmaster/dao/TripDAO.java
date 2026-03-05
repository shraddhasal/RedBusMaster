package com.redbusmaster.dao;

import java.sql.*;
import java.util.*;
import com.redbusmaster.model.Trip;
import com.redbusmaster.util.DBConnection;

public class TripDAO {

    public static void addTrip(Trip trip){

        try(Connection con=DBConnection.getConnection()){

            String sql="INSERT INTO trips(bus_id,route_id,departure_time,arrival_time,fare) VALUES(?,?,?,?,?)";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setInt(1,trip.getBusId());
            ps.setInt(2,trip.getRouteId());
            ps.setString(3,trip.getDepartureTime());
            ps.setString(4,trip.getArrivalTime());
            ps.setDouble(5,trip.getFare());

            ps.executeUpdate();

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public static List<Trip> getAllTrips(){

        List<Trip> list=new ArrayList<>();

        try(Connection con=DBConnection.getConnection()){

            String sql="SELECT * FROM trips";
            PreparedStatement ps=con.prepareStatement(sql);

            ResultSet rs=ps.executeQuery();

            while(rs.next()){

                Trip t=new Trip(
                        rs.getInt("trip_id"),
                        rs.getInt("bus_id"),
                        rs.getInt("route_id"),
                        rs.getString("departure_time"),
                        rs.getString("arrival_time"),
                        rs.getDouble("fare")
                );

                list.add(t);
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return list;
    }
    public static List<Trip> searchTrips(String source, String destination){

        List<Trip> list = new ArrayList<>();

        try(Connection con = DBConnection.getConnection()){

            String sql =
            "SELECT t.*, b.bus_number, r.source, r.destination " +
            "FROM trips t " +
            "JOIN buses b ON t.bus_id = b.bus_id " +
            "JOIN routes r ON t.route_id = r.route_id " +
            "WHERE r.source=? AND r.destination=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, source);
            ps.setString(2, destination);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                Trip trip = new Trip(
                        rs.getInt("trip_id"),
                        rs.getInt("bus_id"),
                        rs.getInt("route_id"),
                        rs.getString("departure_time"),
                        rs.getString("arrival_time"),
                        rs.getDouble("fare")
                );

                list.add(trip);
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return list;
    }
}