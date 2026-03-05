package com.redbusmaster.dao;

import java.sql.*;
import java.util.*;
import com.redbusmaster.util.DBConnection;

public class AdminDAO {

    public static int getTotalUsers() {
        return getCount("SELECT COUNT(*) FROM users WHERE role='CUSTOMER'");
    }

    public static int getTotalBookings() {
        return getCount("SELECT COUNT(*) FROM bookings");
    }

    public static int getCancelledBookings() {
        return getCount("SELECT COUNT(*) FROM bookings WHERE status='CANCELLED'");
    }

    public static double getTotalRevenue() {

        double revenue = 0;

        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT SUM(amount) FROM payments WHERE payment_status='SUCCESS'";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                revenue = rs.getDouble(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return revenue;
    }

    private static int getCount(String query) {

        int count = 0;

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                count = rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return count;
    }
}