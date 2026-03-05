package com.redbusmaster.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.redbusmaster.util.DBConnection;

public class BookingDAO {

    public static int createBooking(int tripId, int userId, String seatNumber) {

        int bookingId = 0;
        //String pnr = "RBM" + System.currentTimeMillis();
        String pnr = null;

        try (Connection con = DBConnection.getConnection()) {

            String sql = "INSERT INTO bookings (trip_id, user_id, seat_number, pnr, status) VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, tripId);
            ps.setInt(2, userId);  // ✅ Real user ID
            ps.setString(3, seatNumber);
            ps.setString(4, pnr);
            ps.setString(5, "PENDING");

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                bookingId = rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return bookingId;
    }

    public static void updateSeatStatus(int tripId, String seatNumber) {

        try (Connection con = DBConnection.getConnection()) {

            String sql = "UPDATE seats SET status='BOOKED' WHERE trip_id=? AND seat_number=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, tripId);
            ps.setString(2, seatNumber);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static List<Object[]> getUserBookings(int userId) {

        List<Object[]> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT b.booking_id, b.pnr, b.seat_number, b.status, " +
                         "t.departure_time, r.source, r.destination, p.payment_status " +
                         "FROM bookings b " +
                         "JOIN trips t ON b.trip_id = t.trip_id " +
                         "JOIN routes r ON t.route_id = r.route_id " +
                         "LEFT JOIN payments p ON b.booking_id = p.booking_id " +
                         "WHERE b.user_id = ? ORDER BY b.booking_date DESC";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Object[] row = new Object[8];
                row[0] = rs.getInt("booking_id");
                row[1] = rs.getString("pnr");
                row[2] = rs.getString("seat_number");
                row[3] = rs.getString("status");
                row[4] = rs.getString("departure_time");
                row[5] = rs.getString("source");
                row[6] = rs.getString("destination");
                row[7] = rs.getString("payment_status");

                list.add(row);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
    public static void cancelBooking(int bookingId) {

        try (Connection con = DBConnection.getConnection()) {

            // 1️⃣ Get tripId and seatNumber
            String getDetails = "SELECT trip_id, seat_number FROM bookings WHERE booking_id=?";
            PreparedStatement ps1 = con.prepareStatement(getDetails);
            ps1.setInt(1, bookingId);
            ResultSet rs = ps1.executeQuery();

            int tripId = 0;
            String seatNumber = "";

            if (rs.next()) {
                tripId = rs.getInt("trip_id");
                seatNumber = rs.getString("seat_number");
            }

            // 2️⃣ Update booking status
            String updateBooking = "UPDATE bookings SET status='CANCELLED' WHERE booking_id=?";
            PreparedStatement ps2 = con.prepareStatement(updateBooking);
            ps2.setInt(1, bookingId);
            ps2.executeUpdate();

            // 3️⃣ Update payment status
            String updatePayment = "UPDATE payments SET payment_status='REFUNDED' WHERE booking_id=?";
            PreparedStatement ps3 = con.prepareStatement(updatePayment);
            ps3.setInt(1, bookingId);
            ps3.executeUpdate();

            // 4️⃣ Make seat available again
            String updateSeat = "UPDATE seats SET status='AVAILABLE' WHERE trip_id=? AND seat_number=?";
            PreparedStatement ps4 = con.prepareStatement(updateSeat);
            ps4.setInt(1, tripId);
            ps4.setString(2, seatNumber);
            ps4.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void confirmBooking(int bookingId, String pnr) {

        try (Connection con = DBConnection.getConnection()) {

            String sql = "UPDATE bookings SET status='CONFIRMED', pnr=? WHERE booking_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, pnr);
            ps.setInt(2, bookingId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}