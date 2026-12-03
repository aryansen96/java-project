package dao;

import model.Admin;
import util.DBConnection;
import java.sql.*;

public class AdminDAO {
    public Admin login(String email, String password) {
        String sql = "SELECT * FROM Admin WHERE email=? AND password=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Admin(rs.getInt("admin_id"), rs.getString("name"),
                        rs.getString("email"), rs.getString("password"));
            }
        } catch (SQLException e) {
            System.out.println("Admin login error: " + e.getMessage());
        }
        return null;
    }
}
