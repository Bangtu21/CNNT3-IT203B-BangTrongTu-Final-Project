package Service;

import dao.BookingDao;
import dao.EquipmentDao;
import entity.Booking;
import entity.User;
import utils.DataConnect;

import java.sql.Connection;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public class BookingService {
    private BookingDao bookingDao = new BookingDao();
    private EquipmentDao equipmentDao = new EquipmentDao();

    public boolean createFullBooking(User user,
                                     int roomId,
                                     LocalDateTime start,
                                     LocalDateTime end,
                                     Map<Integer, Integer> equipments,
                                     Map<Integer, Integer> services){

        if (bookingDao.checkRoomBooked(roomId, start, end)) {
            System.out.println("Phòng đã có người đặt!");
            return false;
        }

        Booking booking = new Booking(user.getUserId(), roomId, start, end, "PENDING");

        int bookingId = bookingDao.addBookingReturnId(booking);

        if (bookingId == -1) return false;

        try {
            for (Map.Entry<Integer, Integer> e : equipments.entrySet()) {
                bookingDao.addBookingEquipment(bookingId, e.getKey(), e.getValue());
            }

            for (Map.Entry<Integer, Integer> s : services.entrySet()) {
                bookingDao.addBookingService(bookingId, s.getKey(), s.getValue());
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }

        return true;
    }

    //Xác nhận booking
    public boolean approveBooking(int bookingId) {
        try (Connection con = DataConnect.openConnection()) {

            con.setAutoCommit(false);

            var equipments = bookingDao.getEquipmentByBooking(bookingId);

            for (var e : equipments.entrySet()) {
                boolean ok = equipmentDao.decreaseEquipment(con, e.getKey(), e.getValue());

                if (!ok) {
                    con.rollback();
                    System.out.println("Không đủ thiết bị!");
                    return false;
                }
            }

            boolean updated = bookingDao.updateStatusWithConnection(con, bookingId, "APPROVED");

            if (!updated) {
                con.rollback();
                return false;
            }

            con.commit();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    //lấy danh sách booking
    public List<Booking> getAllBookings() {
        return bookingDao.getAllBookings();
    }

    //cập nhật status booking
    public boolean rejectBooking(int bookingId) {
        return bookingDao.updateStatus(bookingId, "REJECTED");
    }

    //Check thời gian booking
    public boolean isValidTime(LocalDateTime start, LocalDateTime end) {

        if (start.isBefore(LocalDateTime.now())) {
            System.out.println("Thời gian bắt đầu phải lớn hơn hiện tại!");
            return false;
        }

        if (end.isBefore(start) || end.isEqual(start)) {
            System.out.println("Thời gian kết thúc phải lớn hơn thời gian bắt đầu!");
            return false;
        }

        return true;
    }

    //check trùng booking
    public boolean isRoomAvailable(int roomId, LocalDateTime start, LocalDateTime end) {
        return !bookingDao.isRoomBooked(roomId, start, end);
    }

    //Lấy danh sách booking của từng user
    public List<Booking> getBookingByUser(int userId) {
        return bookingDao.getListBookingByUserId(userId);
    }
}
