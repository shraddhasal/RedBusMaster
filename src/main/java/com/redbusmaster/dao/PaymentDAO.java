package com.redbusmaster.dao;

import java.sql.*;
import com.redbusmaster.util.DBConnection;

public class PaymentDAO {

    public static void savePayment(int bookingId, double amount, String paymentMode) {

        try (Connection con = DBConnection.getConnection()) {

            String transactionId = "TXN" + System.currentTimeMillis();

            // 1️⃣ Insert payment
            String sql = "INSERT INTO payments (booking_id, amount, payment_mode, payment_status, transaction_id) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, bookingId);
            ps.setDouble(2, amount);
            ps.setString(3, paymentMode);
            ps.setString(4, "SUCCESS");
            ps.setString(5, transactionId);
            ps.executeUpdate();

            // 2️⃣ Update booking status
            String updateBooking = "UPDATE bookings SET status='CONFIRMED' WHERE booking_id=?";
            PreparedStatement ps2 = con.prepareStatement(updateBooking);
            ps2.setInt(1, bookingId);
            ps2.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}