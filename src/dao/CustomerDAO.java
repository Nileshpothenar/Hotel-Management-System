package dao;

import java.sql.*;
import java.util.*;
import Model.Customer;

public class CustomerDAO {

    public boolean insertCustomer(Customer customer) {
        boolean result = false;
        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO customer (customer_id, customer_name, customer_email, customer_phone) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, customer.getCustomerId());
            ps.setString(2, customer.getCustomerName());
            ps.setString(3, customer.getCustomerEmail());
            ps.setString(4, customer.getCustomerPhone());
            int rows = ps.executeUpdate();
            if (rows > 0) result = true;
        } catch (Exception e) {
        	 System.out.println("Error occured "+e.getMessage());
        }
        return result;
    }

    public List<Customer> getCustomers() {
        List<Customer> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT * FROM customer";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Customer c = new Customer();
                c.setCustomerId(rs.getInt("customer_id"));
                c.setCustomerName(rs.getString("customer_name"));
                c.setCustomerEmail(rs.getString("customer_email"));
                c.setCustomerPhone(rs.getString("customer_phone"));
                list.add(c);
            }
        } catch (Exception e) {
        	 System.out.println("Error occured "+e.getMessage());
        }
        return list;
    }

    public boolean deleteCustomer(int customerId) {
        boolean result = false;
        try (Connection con = DBConnection.getConnection()) {
            String sql = "DELETE FROM customer WHERE customer_id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, customerId);
            int rows = ps.executeUpdate();
            if (rows > 0) result = true;
        } catch (Exception e) {
        	 System.out.println("Error occured "+e.getMessage());
        }
        return result;
    }
}
