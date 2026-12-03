package dao;

import model.Payment;
import util.DBConnection;
import java.sql.*;
import java.util.ArrayList;

public class PaymentDAO {

    public boolean add(Payment p) {
        String sql = "INSERT INTO Payment(booking_id,amount,payment_date,payment_method,payment_status) VALUES(?,?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, p.getBookingId());
            ps.setDouble(2, p.getAmount());
            ps.setString(3, p.getPaymentDate());
            ps.setString(4, p.getPaymentMethod());
            ps.setString(5, p.getPaymentStatus());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Payment error: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<Payment> getAll() {
        ArrayList<Payment> list = new ArrayList<>();
        String sql = "SELECT * FROM Payment ORDER BY payment_id DESC";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(read(rs));
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return list;
    }

    public ArrayList<Payment> getByCustomer(int customerId) {
        ArrayList<Payment> list = new ArrayList<>();
        String sql = "SELECT p.* FROM Payment p JOIN Booking b ON p.booking_id=b.booking_id WHERE b.customer_id=? ORDER BY p.payment_id DESC";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, customerId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(read(rs));
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return list;
    }

    public Payment getByBooking(int bookingId) {
        String sql = "SELECT * FROM Payment WHERE booking_id=? ORDER BY payment_id DESC LIMIT 1";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, bookingId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return read(rs);
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return null;
    }

    public boolean updateStatus(int id, String status) {
        String sql = "UPDATE Payment SET payment_status=? WHERE payment_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Payment status error: " + e.getMessage());
            return false;
        }
    }

    private Payment read(ResultSet rs) throws SQLException {
        Payment p = new Payment(rs.getInt("booking_id"), rs.getDouble("amount"),
                rs.getString("payment_date"), rs.getString("payment_method"),
                rs.getString("payment_status"));
        p.setPaymentId(rs.getInt("payment_id"));
        return p;
    }
}
