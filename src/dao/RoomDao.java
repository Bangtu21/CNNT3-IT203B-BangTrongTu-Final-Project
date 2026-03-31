package dao;

import entity.Room;
import utils.DataConnect;

import javax.xml.crypto.Data;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RoomDao {
    //Check Trùng tên
    public boolean isRoomNameExist(String roomName) {
        String sql = """
                    SELECT 1 FROM rooms WHERE room_name = ?
                """;

        try (Connection con = DataConnect.openConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, roomName);
            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }

    //CREATE
    public boolean addRoom(Room room) {
        String sql = """
                INSERT INTO rooms(room_name, capacity, location, type) VALUES (?, ?, ?, ?)
                """;
        try(Connection con = DataConnect.openConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, room.getRoomName());
            ps.setInt(2, room.getCapacity());
            ps.setString(3, room.getLocation());
            ps.setString(4, room.getType());

            return ps.executeUpdate() > 0;
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return false;
    }

    //READ
    public List<Room> getAllRooms() {
        List<Room> listRooms = new ArrayList<>();
        String sql = """
                SELECT * FROM rooms;
                """;
        try(Connection con = DataConnect.openConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Room room = new Room(
                        rs.getInt("room_id"),
                        rs.getString("room_name"),
                        rs.getInt("capacity"),
                        rs.getString("location"),
                        rs.getString("type")
                );
                listRooms.add(room);
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return listRooms;
    }

    //UPDATE
    public boolean updateRoom(Room room) {
        String sql = """
                UPDATE rooms SET room_name=?, capacity=?, location=?, type=? WHERE room_id=?
                """;
        try(Connection con = DataConnect.openConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, room.getRoomName());
            ps.setInt(2, room.getCapacity());
            ps.setString(3, room.getLocation());
            ps.setString(4, room.getType());
            ps.setInt(5, room.getRoomId());

            return ps.executeUpdate() > 0;
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return false;
    }

    //DELETE
    public boolean deleteRoom(int roomId) {
        String sql = """
                DELETE FROM rooms WHERE room_id=?
                """;
        try(Connection con = DataConnect.openConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, roomId);
            return ps.executeUpdate() > 0;
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return false;
    }

    //Tìm room theo id để cập nhật
    public Room findRoomById(int roomId) {
        String sql = """
                SELECT * FROM rooms WHERE room_id=?;
                """;
        try(Connection con = DataConnect.openConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, roomId);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                return new Room(
                        rs.getInt("room_id"),
                        rs.getString("room_name"),
                        rs.getInt("capacity"),
                        rs.getString("location"),
                        rs.getString("type")
                );
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return null;
    }

    //check id room tồn tại
    public boolean isRoomExist(int roomId) {
        String sql = "SELECT 1 FROM rooms WHERE room_id = ?";

        try (Connection con = DataConnect.openConnection()){
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, roomId);
            return ps.executeQuery().next();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
