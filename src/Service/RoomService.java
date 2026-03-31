package Service;

import dao.RoomDao;
import entity.Room;
import utils.ValidationUtil;

import java.util.List;

public class RoomService {
    private RoomDao roomDao = new RoomDao();

    public Room findById(int id) {
        return roomDao.findRoomById(id);
    }

    public boolean addRoom(String name, int capacity, String location, String type) {
        if (ValidationUtil.isEmpty(name) || ValidationUtil.isEmpty(location) || ValidationUtil.isEmpty(type)) {
            System.out.println("Không được để trống!");
            return false;
        }

        if (roomDao.isRoomNameExist(name)) {
            System.out.println("Tên phòng đã tồn tại!");
            return false;
        }

        if (!ValidationUtil.isValidType(type)) {
            System.out.println("Type chỉ được NORMAL hoặc VIP!");
            return false;
        }

        if (capacity <= 0) {
            System.out.println("Sức chứa phải > 0!");
            return false;
        }

        Room room = new Room(name, capacity, location, type.toUpperCase());
        return roomDao.addRoom(room);
    }

    public List<Room> getAll() {
        return roomDao.getAllRooms();
    }

    public boolean update(Room room) {
        if (ValidationUtil.isEmpty(room.getRoomName())
                || ValidationUtil.isEmpty(room.getLocation())
                || ValidationUtil.isEmpty(room.getType())) {

            System.out.println("Không được để trống!");
            return false;
        }

        if (!ValidationUtil.isValidType(room.getType())) {
            System.out.println("Type chỉ NORMAL hoặc VIP!");
            return false;
        }

        if (room.getCapacity() <= 0) {
            System.out.println("Sức chứa phải > 0!");
            return false;
        }

        return roomDao.updateRoom(room);
    }

    public boolean delete(int id) {
        return roomDao.deleteRoom(id);
    }

    //check id room
    public boolean isRoomExist(int roomId) {
        return roomDao.isRoomExist(roomId);
    }
}
