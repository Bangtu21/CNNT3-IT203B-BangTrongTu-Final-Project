package entity;

public class User {
    private int userId;
    private String username;
    private String password;
    private String fullName;
    private String phone;
    private String role;
    private String department;
    private String status;

    public User() {
    }

    // Constructor KHÔNG có id dùng khi đăng ký
    public User(String username, String password, String fullName, String phone, String role, String department, String status) {
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.phone = phone;
        this.role = role;
        this.department = department;
        this.status = status;
    }

    // Constructor full
    public User(int userId, String username, String password, String fullName, String phone, String role, String department,  String status) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.phone = phone;
        this.role = role;
        this.department = department;
        this.status = status;
    }

    @Override
    public String toString() {
        return String.format(
                "║ID: %-3d | Họ và Tên: %-20s | SĐT: %-10s | Vai trò: %-10s | Phòng ban: %-10s | Trạng thái: %-7s║",
                userId, fullName, phone, role, department, status
        );
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
