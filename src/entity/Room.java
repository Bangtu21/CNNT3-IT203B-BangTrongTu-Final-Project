package entity;

public class Room {
    private int roomId;
    private String roomName;
    private int capacity;
    private String location;
    private String type;

    public Room() {
    }

    public Room(String roomName, int capacity, String location, String type) {
        this.roomName = roomName;
        this.capacity = capacity;
        this.location = location;
        this.type = type;
    }

    public Room(int roomId, String roomName, int capacity, String location, String type) {
        this.roomId = roomId;
        this.roomName = roomName;
        this.capacity = capacity;
        this.location = location;
        this.type = type;
    }

    @Override
    public String toString() {
        return String.format(
                "║ID: %-3d | Tên: %-20s | Số lượng: %-5d | Vị trí: %-10s | Hạng: %-6s║",
                roomId, roomName, capacity, location, type
        );
    }

    public int getRoomId() {
        return roomId;
    }

    public void setRoomId(int roomId) {
        this.roomId = roomId;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
