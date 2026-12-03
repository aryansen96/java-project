package dao;

import model.Tanker;
import util.DBConnection;
import java.sql.*;
import java.util.ArrayList;

public class TankerDAO {

    public boolean add(Tanker t) {
        String sql = "INSERT INTO Tanker(tanker_number,capacity,tanker_type,price,status) VALUES(?,?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, t.getTankerNumber());
            ps.setDouble(2, t.getCapacity());
            ps.setString(3, t.getTankerType());
            ps.setDouble(4, t.getPrice());
            ps.setString(5, t.getStatus());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Add tanker error: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<Tanker> getAll() {
        ArrayList<Tanker> list = new ArrayList<>();
        String sql = "SELECT * FROM Tanker ORDER BY tanker_id";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Tanker(rs.getInt("tanker_id"), rs.getString("tanker_number"),
                        rs.getDouble("capacity"), rs.getString("tanker_type"),
                        rs.getDouble("price"), rs.getString("status")));
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return list;
    }

    public ArrayList<Tanker> getAvailable() {
        ArrayList<Tanker> list = new ArrayList<>();
        String sql = "SELECT * FROM Tanker WHERE status='Available' ORDER BY tanker_id";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Tanker(rs.getInt("tanker_id"), rs.getString("tanker_number"),
                        rs.getDouble("capacity"), rs.getString("tanker_type"),
                        rs.getDouble("price"), rs.getString("status")));
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return list;
    }

    public Tanker getById(int id) {
        String sql = "SELECT * FROM Tanker WHERE tanker_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Tanker(rs.getInt("tanker_id"), rs.getString("tanker_number"),
                        rs.getDouble("capacity"), rs.getString("tanker_type"),
                        rs.getDouble("price"), rs.getString("status"));
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return null;
    }

    public boolean update(Tanker t) {
        String sql = "UPDATE Tanker SET tanker_number=?, capacity=?, tanker_type=?, price=?, status=? WHERE tanker_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, t.getTankerNumber());
            ps.setDouble(2, t.getCapacity());
            ps.setString(3, t.getTankerType());
            ps.setDouble(4, t.getPrice());
            ps.setString(5, t.getStatus());
            ps.setInt(6, t.getTankerId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Update tanker error: " + e.getMessage());
            return false;
        }
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM Tanker WHERE tanker_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Delete tanker error: " + e.getMessage());
            return false;
        }
    }

    public boolean updateStatus(int id, String status) {
        String sql = "UPDATE Tanker SET status=? WHERE tanker_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Status update error: " + e.getMessage());
            return false;
        }
    }
}
