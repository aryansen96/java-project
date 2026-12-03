package dao;

import model.Delivery;
import util.DBConnection;
import java.sql.*;
import java.util.ArrayList;

public class DeliveryDAO {

    public boolean saveOrUpdate(Delivery d) {
        String check = "SELECT delivery_id FROM Delivery WHERE booking_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement cp = con.prepareStatement(check)) {
            cp.setInt(1, d.getBookingId());
            ResultSet rs = cp.executeQuery();

            if (rs.next()) {
                String sql = "UPDATE Delivery SET driver_name=?, driver_mobile=?, delivery_status=? WHERE booking_id=?";
                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setString(1, d.getDriverName());
                    ps.setString(2, d.getDriverMobile());
                    ps.setString(3, d.getDeliveryStatus());
                    ps.setInt(4, d.getBookingId());
                    return ps.executeUpdate() > 0;
                }
            } else {
                String sql = "INSERT INTO Delivery(booking_id,driver_name,driver_mobile,delivery_status) VALUES(?,?,?,?)";
                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setInt(1, d.getBookingId());
                    ps.setString(2, d.getDriverName());
                    ps.setString(3, d.getDriverMobile());
                    ps.setString(4, d.getDeliveryStatus());
                    return ps.executeUpdate() > 0;
                }
            }
        } catch (SQLException e) {
            System.out.println("Delivery error: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<Delivery> getAll() {
        ArrayList<Delivery> list = new ArrayList<>();
        String sql = "SELECT * FROM Delivery ORDER BY delivery_id DESC";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Delivery d = new Delivery(rs.getInt("booking_id"), rs.getString("driver_name"),
                        rs.getString("driver_mobile"), rs.getString("delivery_status"));
                d.setDeliveryId(rs.getInt("delivery_id"));
                list.add(d);
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return list;
    }

    public Delivery getByBooking(int bookingId) {
        String sql = "SELECT * FROM Delivery WHERE booking_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, bookingId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Delivery d = new Delivery(rs.getInt("booking_id"), rs.getString("driver_name"),
                        rs.getString("driver_mobile"), rs.getString("delivery_status"));
                d.setDeliveryId(rs.getInt("delivery_id"));
                return d;
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return null;
    }

    public boolean updateStatus(int bookingId, String status) {
        String sql = "UPDATE Delivery SET delivery_status=? WHERE booking_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, bookingId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Delivery status error: " + e.getMessage());
            return false;
        }
    }
}
