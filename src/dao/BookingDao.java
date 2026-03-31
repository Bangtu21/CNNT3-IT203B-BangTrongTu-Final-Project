package dao;

import entity.Booking;
import utils.DataConnect;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BookingDao {
    //check trùng lịch
    public boolean checkRoomBooked(int roomId, LocalDateTime start, LocalDateTime end){
        String sql = """
                SELECT 1 FROM bookings
                WHERE room_id = ?
                AND status = 'APPROVED'
                AND (
                    (start_time < ? AND end_time > ?)
                )
                """;
        try(Connection con = DataConnect.openConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, roomId);
            ps.setTimestamp(2, Timestamp.valueOf(end));
            ps.setTimestamp(3, Timestamp.valueOf(start));
            ResultSet rs = ps.executeQuery();
            return rs.next();
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return false;
    }

    //Thêm booking
    public int addBookingReturnId(Booking booking){
        String sql = """
                INSERT INTO bookings(user_id, room_id, start_time, end_time, status)
                VALUES (?, ?, ?, ?, ?)
                """;
        try(Connection con = DataConnect.openConnection()){
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setInt(1, booking.getUserId());
            ps.setInt(2, booking.getRoomId());
            ps.setTimestamp(3, Timestamp.valueOf(booking.getStartTime()));
            ps.setTimestamp(4, Timestamp.valueOf(booking.getEndTime()));
            ps.setString(5, booking.getStatus());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if(rs.next()){
                return rs.getInt(1);
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return -1;
    }

    //Thêm thiết bị vào booking
    public void addBookingEquipment(int bookingId, int eqId, int qty) throws SQLException {
        String sql = """
                INSERT INTO booking_equipment(booking_id, equipment_id, quantity) VALUES (?, ?, ?)
                """;
        try (Connection con = DataConnect.openConnection()) {
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, bookingId);
            ps.setInt(2, eqId);
            ps.setInt(3, qty);

            ps.executeUpdate();
        };
    }

    //Thêm dịch vụ vào booking
    public void addBookingService(int bookingId, int svId, int qty) throws SQLException{
        String sql = """
                INSERT INTO booking_services(booking_id, service_id, quantity) VALUES (?, ?, ?)
                """;
        try (Connection con = DataConnect.openConnection()) {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, bookingId);
            ps.setInt(2, svId);
            ps.setInt(3, qty);
            ps.executeUpdate();
        }
    }

    //
    public Map<Integer, Integer> getEquipmentByBooking(int bookingId){
        Map<Integer, Integer> map = new HashMap<>();
        String sql = """
                SELECT equipment_id, quantity FROM booking_equipment WHERE booking_id = ?
                """;
        try(Connection con = DataConnect.openConnection()) {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, bookingId);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                map.put(rs.getInt("equipment_id"), rs.getInt("quantity"));
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return map;
    }

    public boolean updateStatusWithConnection(Connection con, int id, String status) throws SQLException {
        String sql = "UPDATE bookings SET status = ? WHERE booking_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, status);
        ps.setInt(2, id);

        return ps.executeUpdate() > 0;
    }

    //Lấy danh sách booking
    public List<Booking> getAllBookings(){
        List<Booking> list = new ArrayList<>();
        String sql = """
                SELECT b.*, u.full_name, r.room_name
                FROM bookings b
                JOIN users u ON b.user_id = u.user_id
                JOIN rooms r ON b.room_id = r.room_id
                ORDER BY b.booking_id ASC
                """;
        try(Connection con = DataConnect.openConnection()) {
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                list.add(new Booking(
                        rs.getInt("booking_id"),
                        rs.getInt("user_id"),
                        rs.getInt("room_id"),
                        rs.getTimestamp("start_time").toLocalDateTime(),
                        rs.getTimestamp("end_time").toLocalDateTime(),
                        rs.getString("status"),
                        rs.getString("full_name"),
                        rs.getString("room_name")
                ));
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return list;
    }

    public boolean updateStatus(int id, String status) {
        String sql = """
                UPDATE bookings 
                SET status = ? 
                WHERE booking_id = ? AND status = 'PENDING'
                """;

        try (Connection con = DataConnect.openConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    //Kiểm tra phòng đã book
    public boolean isRoomBooked(int roomId, LocalDateTime start, LocalDateTime end) {

        String sql = """
                SELECT 1 FROM bookings
                WHERE room_id = ?
                AND status = 'APPROVED'
                AND NOT (
                    end_time <= ? 
                    OR start_time >= ?
                )
            """;

        try (Connection con = DataConnect.openConnection()){
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, roomId);
            ps.setTimestamp(2, Timestamp.valueOf(start));
            ps.setTimestamp(3, Timestamp.valueOf(end));

            return ps.executeQuery().next(); // có record = bị trùng

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    //Lấy danh sách booking của từng User
    public List<Booking> getListBookingByUserId(int userId){
        List<Booking> list = new ArrayList<>();
        String sql = """
                SELECT b.*, u.full_name, r.room_name
                FROM bookings b
                JOIN users u ON b.user_id = u.user_id
                JOIN rooms r ON b.room_id = r.room_id
                WHERE b.user_id = ?
                ORDER BY b.booking_id ASC
                """;
        try(Connection con = DataConnect.openConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                list.add(new Booking(
                        rs.getInt("booking_id"),
                        rs.getInt("user_id"),
                        rs.getInt("room_id"),
                        rs.getTimestamp("start_time").toLocalDateTime(),
                        rs.getTimestamp("end_time").toLocalDateTime(),
                        rs.getString("status"),
                        rs.getString("full_name"),
                        rs.getString("room_name")
                ));
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return list;
    }
}
