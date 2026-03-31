package entity;

import java.time.LocalDateTime;

public class Booking {
    private int bookingId;
    private int userId;
    private int roomId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String status;
    private String fullName;
    private String roomName;

    public Booking() {
    }

    public Booking(int userId, int roomId, LocalDateTime startTime, LocalDateTime endTime, String status) {
        this.userId = userId;
        this.roomId = roomId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = status;
    }

    public Booking(int bookingId, int userId, int roomId, LocalDateTime startTime, LocalDateTime endTime, String status, String fullName, String roomName) {
        this.bookingId = bookingId;
        this.userId = userId;
        this.roomId = roomId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = status;
        this.fullName = fullName;
        this.roomName = roomName;
    }

    @Override
    public String toString() {
        return String.format(
                "║ID: %-3d | Tên: %-15s | Phòng đặt: %-15s | Bắt đầu: %-15s | Kết thúc: %-15s | Trạng thái: %-9s║",
                bookingId, fullName, roomName, startTime.toString().replace("T", " "), endTime.toString().replace("T", " "), status
        );
    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getRoomId() {
        return roomId;
    }

    public void setRoomId(int roomId) {
        this.roomId = roomId;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }
}
