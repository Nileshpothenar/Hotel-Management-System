package Service;

import java.util.List;
import Model.Room;

public interface IRoomService {
    boolean addRoom(Room room);
    List<Room> getAllRooms();
    boolean deleteRoom(int roomId);
}
