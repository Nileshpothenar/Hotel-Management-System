package dao;

import java.sql.*;
import java.util.*;
import Model.Room;

public class RoomDAO {

    public boolean insertRoom(Room room) {
        boolean result = false;
        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO room (room_id, room_type, room_price, room_status) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, room.getRoomId());
            ps.setString(2, room.getRoomType());
            ps.setDouble(3, room.getRoomPrice());
            ps.setString(4, room.getRoomStatus());
            int rows = ps.executeUpdate();
            if (rows > 0) result = true;
        } catch (Exception e) {
        	 System.out.println("Error occured "+e.getMessage());
        }
        return result;
    }

    public List<Room> getRooms() {
        List<Room> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT * FROM room";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Room room = new Room();
                room.setRoomId(rs.getInt("room_id"));
                room.setRoomType(rs.getString("room_type"));
                room.setRoomPrice(rs.getDouble("room_price"));
                room.setRoomStatus(rs.getString("room_status"));
                list.add(room);
            }
        } catch (Exception e) {
        	 System.out.println("Error occured "+e.getMessage());
        }
        return list;
    }

    public boolean deleteRoom(int roomId) {
        boolean result = false;
        try (Connection con = DBConnection.getConnection()) {
            String sql = "DELETE FROM room WHERE room_id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, roomId);
            int rows = ps.executeUpdate();
            if (rows > 0) result = true;
        } catch (Exception e) {
        	 System.out.println("Error occured "+e.getMessage());
        }
        return result;
    }
}
