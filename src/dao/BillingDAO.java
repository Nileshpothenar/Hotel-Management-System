package dao;

import java.sql.*;
import java.util.*;
import Model.Billing;

public class BillingDAO {

    public boolean addBill(Billing bill) {
        boolean result = false;
        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO bill (bill_id, booking_id, room_charge, tax, total_amount) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, bill.getBillId());
            ps.setInt(2, bill.getBookingId());
            ps.setDouble(3, bill.getRoomCharge());
            ps.setDouble(4, bill.getTax());
            ps.setDouble(5, bill.getTotalAmount());
            int rows = ps.executeUpdate();
            if (rows > 0) result = true;
        } catch (Exception e) {
        	 System.out.println("Error occured "+e.getMessage());
        }
        return result;
    }

    public List<Billing> getBills() {
        List<Billing> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT * FROM bill";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Billing b = new Billing();
                b.setBillId(rs.getInt("bill_id"));
                b.setBookingId(rs.getInt("booking_id"));
                b.setRoomCharge(rs.getDouble("room_charge"));
                b.setTax(rs.getDouble("tax"));
                b.setTotalAmount(rs.getDouble("total_amount"));
                list.add(b);
            }
        } catch (Exception e) {
        	 System.out.println("Error occured "+e.getMessage());
        }
        return list;
    }

    public boolean deleteBill(int billId) {
        boolean result = false;
        try (Connection con = DBConnection.getConnection()) {
            String sql = "DELETE FROM bill WHERE bill_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, billId);
            int rows = ps.executeUpdate();
            if (rows > 0) result = true;
        } catch (Exception e) {
        	 System.out.println("Error occured "+e.getMessage());
        }
        return result;
    }
}
