package dao;

import java.sql.*;
import java.util.*;
import Model.Admin;

public class AdminDAO {

    public boolean addAdmin(Admin admin) {
        boolean result = false;
        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO admin (admin_id, admin_name, admin_email) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, admin.getAdminId());
            ps.setString(2, admin.getAdminName());
            ps.setString(3, admin.getAdminEmail());
            int rows = ps.executeUpdate();
            if (rows > 0) result = true;
        } catch (Exception e) {
            System.out.println("Error occured "+e.getMessage());
        }
        return result;
    }

    public List<Admin> getAdmins() {
        List<Admin> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT * FROM admin";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Admin admin = new Admin();
                admin.setAdminId(rs.getInt("admin_id"));
                admin.setAdminName(rs.getString("admin_name"));
                admin.setAdminEmail(rs.getString("admin_email"));
                list.add(admin);
            }
        } catch (Exception e) {
        	 System.out.println("Error occured "+e.getMessage());
        }
        return list;
    }

    public boolean deleteAdmin(int adminId) {
        boolean result = false;
        try (Connection con = DBConnection.getConnection()) {
            String sql = "DELETE FROM admin WHERE admin_id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, adminId);
            int rows = ps.executeUpdate();
            if (rows > 0) result = true;
        } catch (Exception e) {
        	 System.out.println("Error occured "+e.getMessage());        }
        return result;
    }
}
