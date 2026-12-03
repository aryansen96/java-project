package dao;

import model.CancellationRefund;
import util.DBConnection;
import java.sql.*;
import java.util.ArrayList;

public class CancellationDAO {

    public boolean add(CancellationRefund c) {
        String sql = "INSERT INTO Cancellation_Refund(booking_id,reason,cancellation_date,refund_amount,refund_status) VALUES(?,?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, c.getBookingId());
            ps.setString(2, c.getReason());
            ps.setString(3, c.getCancellationDate());
            ps.setDouble(4, c.getRefundAmount());
            ps.setString(5, c.getRefundStatus());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Cancellation error: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<CancellationRefund> getAll() {
        ArrayList<CancellationRefund> list = new ArrayList<>();
        String sql = "SELECT * FROM Cancellation_Refund ORDER BY cancellation_id DESC";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(read(rs));
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return list;
    }

    public ArrayList<CancellationRefund> getByCustomer(int customerId) {
        ArrayList<CancellationRefund> list = new ArrayList<>();
        String sql = "SELECT c.* FROM Cancellation_Refund c JOIN Booking b ON c.booking_id=b.booking_id WHERE b.customer_id=? ORDER BY c.cancellation_id DESC";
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

    public boolean updateRefundStatus(int id, String status) {
        String sql = "UPDATE Cancellation_Refund SET refund_status=? WHERE cancellation_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Refund status error: " + e.getMessage());
            return false;
        }
    }

    private CancellationRefund read(ResultSet rs) throws SQLException {
        CancellationRefund c = new CancellationRefund(rs.getInt("booking_id"),
                rs.getString("reason"), rs.getString("cancellation_date"),
                rs.getDouble("refund_amount"), rs.getString("refund_status"));
        c.setCancellationId(rs.getInt("cancellation_id"));
        return c;
    }
}
