package Model;

public class Room {
    private int roomId;
    private String roomType;
    private double roomPrice;
    private String roomStatus; 

    public Room() {}

    public Room(int roomId, String roomType, double roomPrice, String roomStatus) {
        this.roomId = roomId;
        this.roomType = roomType;
        this.roomPrice = roomPrice;
        this.roomStatus = roomStatus;
    }

    public int getRoomId() {
        return roomId;
    }

    public void setRoomId(int roomId) {
        this.roomId = roomId;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public double getRoomPrice() {
        return roomPrice;
    }

    public void setRoomPrice(double roomPrice) {
        this.roomPrice = roomPrice;
    }

    public String getRoomStatus() {
        return roomStatus;
    }

    public void setRoomStatus(String roomStatus) {
        this.roomStatus = roomStatus;
    }

    @Override
    public String toString() {
        return "ID:" + roomId + ", Type:" + roomType + ", Price:" + roomPrice + ", Status:" + roomStatus;
    }
}
