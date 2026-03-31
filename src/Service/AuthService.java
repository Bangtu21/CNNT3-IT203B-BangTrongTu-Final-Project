package Service;

import dao.UserDao;
import entity.User;
import utils.ValidationUtil;

import java.util.List;

public class AuthService {
    private UserDao userDao = new UserDao();

    //Đăng ký
    public boolean register(String username, String password, String fullName, String phone, String department) {
        if (userDao.checkUsername(username)) {
            System.out.println("Username đã tồn tại");
            return false;
        }

        User user = new User(username, password, fullName, phone, "EMPLOYEE", department, "ACTIVE");

        return userDao.register(user);
    }

    //Đăng nhập
    public User login(String username, String password) {
        return userDao.login(username, password);
    }

    //Check trùng số điện thoại
    public boolean checkPhone(String phone) {
        return userDao.checkPhone(phone);
    }

    //Update status (ADMIN only)
    public boolean updateStatus(int userId, String status, User currentUser) {

        if (!status.equalsIgnoreCase("ACTIVE") && !status.equalsIgnoreCase("BLOCK")) {
            System.out.println("Trạng thái không hợp lệ!");
            return false;
        }

        return userDao.updateStatus(userId, status.toUpperCase());
    }

    //Lấy danh sách người dùng
    public List<User> getAllUsersExceptAdmin() {
        return userDao.getAllUsersExceptAdmin();
    }

    //Cập nhật profile
    public boolean updateProfile(User currentUser, String phone, String department){
        if (!phone.matches("^0\\d{9}$")) {
            System.out.println("SĐT không hợp lệ!");
            return false;
        }

        if (ValidationUtil.isEmpty(department)) {
            System.out.println("Phòng ban không được để trống!");
            return false;
        }

        boolean result = userDao.updateProfile(currentUser.getUserId(), phone, department);

        if (result) {
            currentUser.setPhone(phone);
            currentUser.setDepartment(department);
        }

        return result;
    }

    //Kiểm tra id tồn tại
    public boolean checkUserById(int id) {
        return userDao.checkUserById(id);
    }
}
