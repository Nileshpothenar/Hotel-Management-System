package Service;

import java.util.List;
import dao.RoomDAO;
import Model.Room;

public class RoomServiceImpl implements IRoomService {

    private RoomDAO roomDAO = new RoomDAO();

    @Override
    public boolean addRoom(Room room) {
        return roomDAO.insertRoom(room);
    }

    @Override
    public List<Room> getAllRooms() {
        return roomDAO.getRooms();
    }

    @Override
    public boolean deleteRoom(int roomId) {
        return roomDAO.deleteRoom(roomId);
    }
}
