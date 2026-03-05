package com.redbusmaster.dao;

import java.sql.*;
import java.util.*;
import com.redbusmaster.model.Seat;
import com.redbusmaster.util.DBConnection;

public class SeatDAO {

    public static List<Seat> getSeatsByTrip(int tripId){

        List<Seat> list = new ArrayList<>();

        try(Connection con = DBConnection.getConnection()){

            String sql = "SELECT * FROM seats WHERE trip_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1,tripId);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                Seat s = new Seat(
                        rs.getInt("seat_id"),
                        rs.getInt("trip_id"),
                        rs.getString("seat_number"),
                        rs.getString("status")
                );

                list.add(s);
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return list;
    }

    public static void bookSeat(int tripId,String seatNumber){

        try(Connection con = DBConnection.getConnection()){

            String sql =
            "UPDATE seats SET status='BOOKED' WHERE trip_id=? AND seat_number=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1,tripId);
            ps.setString(2,seatNumber);

            ps.executeUpdate();

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}