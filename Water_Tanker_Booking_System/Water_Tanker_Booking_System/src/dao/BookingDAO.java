package dao;

import model.Booking;
import util.DBConnection;
import java.sql.*;
import java.util.ArrayList;

public class BookingDAO {

    public boolean add(Booking b) {
        String sql = "INSERT INTO Booking(customer_id,tanker_id,booking_date,delivery_address,amount,status) VALUES(?,?,?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, b.getCustomerId());
            ps.setInt(2, b.getTankerId());
            ps.setString(3, b.getBookingDate());
            ps.setString(4, b.getDeliveryAddress());
            ps.setDouble(5, b.getAmount());
            ps.setString(6, b.getStatus());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Booking error: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<Booking> getAll() {
        ArrayList<Booking> list = new ArrayList<>();
        String sql = "SELECT * FROM Booking ORDER BY booking_id DESC";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(read(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return list;
    }

    public ArrayList<Booking> getByCustomer(int customerId) {
        ArrayList<Booking> list = new ArrayList<>();
        String sql = "SELECT * FROM Booking WHERE customer_id=? ORDER BY booking_id DESC";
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

    public Booking getById(int id) {
        String sql = "SELECT * FROM Booking WHERE booking_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return read(rs);
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return null;
    }

    public boolean updateStatus(int id, String status) {
        String sql = "UPDATE Booking SET status=? WHERE booking_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Booking status error: " + e.getMessage());
            return false;
        }
    }

    public boolean updateAddress(int id, String address) {
        String sql = "UPDATE Booking SET delivery_address=? WHERE booking_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, address);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Address update error: " + e.getMessage());
            return false;
        }
    }

    private Booking read(ResultSet rs) throws SQLException {
        Booking b = new Booking(rs.getInt("customer_id"), rs.getInt("tanker_id"),
                rs.getString("booking_date"), rs.getString("delivery_address"),
                rs.getDouble("amount"), rs.getString("status"));
        b.setBookingId(rs.getInt("booking_id"));
        return b;
    }
}
