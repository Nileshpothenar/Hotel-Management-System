package dao;

import java.sql.*;
import java.sql.Date;
import java.util.*;
import Model.Booking;

public class BookingDAO {

    public boolean insertBooking(Booking booking) {
        boolean result = false;
        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO booking (booking_id, customer_id, room_id, check_in, check_out) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, booking.getBookingId());
            ps.setInt(2, booking.getCustomerId());
            ps.setInt(3, booking.getRoomId());
            ps.setDate(4, Date.valueOf(booking.getCheckInDate()));
            ps.setDate(5, Date.valueOf(booking.getCheckOutDate()));
            int rows = ps.executeUpdate();
            if (rows > 0) result = true;

            // update room status to 'Booked'
            PreparedStatement ps2 = con.prepareStatement("UPDATE room SET room_status='Booked' WHERE room_id=?");
            ps2.setInt(1, booking.getRoomId());
            ps2.executeUpdate();

        } catch (Exception e) {
        	 System.out.println("Error occured "+e.getMessage());
        }
        return result;
    }

    public List<Booking> getBookings() {
        List<Booking> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT * FROM booking";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Booking b = new Booking();
                b.setBookingId(rs.getInt("booking_id"));
                b.setCustomerId(rs.getInt("customer_id"));
                b.setRoomId(rs.getInt("room_id"));
                b.setCheckInDate(rs.getDate("check_in").toLocalDate());
                b.setCheckOutDate(rs.getDate("check_out").toLocalDate());
                list.add(b);
            }
        } catch (Exception e) {
        	 System.out.println("Error occured "+e.getMessage());
        }
        return list;
    }

    public boolean deleteBooking(int bookingId) {
        boolean result = false;
        try (Connection con = DBConnection.getConnection()) {
            // get room_id before deleting
            PreparedStatement ps1 = con.prepareStatement("SELECT room_id FROM booking WHERE booking_id=?");
            ps1.setInt(1, bookingId);
            ResultSet rs = ps1.executeQuery();
            int roomId = -1;
            if (rs.next()) roomId = rs.getInt("room_id");

            String sql = "DELETE FROM booking WHERE booking_id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, bookingId);
            int rows = ps.executeUpdate();
            if (rows > 0) result = true;

            // update room back to 'Available'
            if (roomId != -1) {
                PreparedStatement ps2 = con.prepareStatement("UPDATE room SET room_status='Available' WHERE room_id=?");
                ps2.setInt(1, roomId);
                ps2.executeUpdate();
            }
        } catch (Exception e) {
        	 System.out.println("Error occured "+e.getMessage());
        }
        return result;
    }
}
