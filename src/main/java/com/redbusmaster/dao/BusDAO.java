package com.redbusmaster.dao;

import java.sql.*;
import java.util.*;
import com.redbusmaster.model.Bus;
import com.redbusmaster.util.DBConnection;

public class BusDAO {

    public static void addBus(Bus bus) {

        try (Connection con = DBConnection.getConnection()) {

            String sql = "INSERT INTO buses (bus_number, bus_type, total_seats, operator_id) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, bus.getBusNumber());
            ps.setString(2, bus.getBusType());
            ps.setInt(3, bus.getTotalSeats());
            ps.setInt(4, bus.getOperatorId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<Bus> getAllBuses() {

        List<Bus> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT * FROM buses";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Bus bus = new Bus(
                        rs.getInt("bus_id"),
                        rs.getString("bus_number"),
                        rs.getString("bus_type"),
                        rs.getInt("total_seats"),
                        rs.getInt("operator_id")
                );

                list.add(bus);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public static void deleteBus(int busId) {

        try (Connection con = DBConnection.getConnection()) {

            String sql = "DELETE FROM buses WHERE bus_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, busId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}