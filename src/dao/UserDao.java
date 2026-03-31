package dao;

import entity.User;
import utils.DataConnect;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserDao {
    //Đăng ký
    public boolean register(User user) {
        String sql = """
                INSERT INTO users(username, password, full_name, phone, role, department, status) VALUES (?, ?, ?, ?, ?, ?, ?)
                """;
        try(Connection con = DataConnect.openConnection()) {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getFullName());
            ps.setString(4, user.getPhone());
            ps.setString(5, user.getRole());
            ps.setString(6, user.getDepartment());
            ps.setString(7, user.getStatus());

            return ps.executeUpdate() > 0;
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return false;
    }

    //Đăng nhập
    public User login(String username, String password) {
        String sql = """
                SELECT * FROM users WHERE username = ? AND password = ?
                """;
        try(Connection con = DataConnect.openConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new User(
                        rs.getInt("user_id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("full_name"),
                        rs.getString("phone"),
                        rs.getString("role"),
                        rs.getString("department"),
                        rs.getString("status")
                );
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return null;
    }

    //Update Status
    public boolean updateStatus(int user_id, String status) {
        String sql = """
                UPDATE users SET status = ? WHERE user_id = ?;
                """;
        try(Connection con = DataConnect.openConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, status);
            ps.setInt(2, user_id);
            return ps.executeUpdate() > 0;
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return false;
    }

    //Check trùng username
    public boolean checkUsername(String username) {
        String sql = """
                SELECT 1 FROM users WHERE username = ?
                """;
        try(Connection con = DataConnect.openConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();

            return rs.next();

        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return false;
    }

    //check trùng số điện thoại
    public boolean checkPhone(String phone) {
        String sql = """
                    SELECT 1 FROM users WHERE phone = ?
                """;

        try (Connection con = DataConnect.openConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, phone);
            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }

    //Lấy danh sách
    public List<User> getAllUsersExceptAdmin() {
        List<User> users = new ArrayList<>();
        String sql = """
                SELECT * FROM users WHERE user_id != 1
                """;
        try(Connection con = DataConnect.openConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                users.add(new User(
                        rs.getInt("user_id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("full_name"),
                        rs.getString("phone"),
                        rs.getString("role"),
                        rs.getString("department"),
                        rs.getString("status")
                ));
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return users;
    }

    //Cập nhật Profile
    public boolean updateProfile(int userId, String phone, String department) {
        String sql = """
                UPDATE users SET phone = ?, department = ? WHERE user_id = ?
                """;
        try(Connection con = DataConnect.openConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, phone);
            ps.setString(2, department);
            ps.setInt(3, userId);
            return ps.executeUpdate() > 0;
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return false;
    }

    //check trùng user đã tồn tại
    public boolean checkUserById(int userId) {
        String sql = """
                SELECT 1 FROM users WHERE user_id = ?;
                """;
        try(Connection con = DataConnect.openConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return false;
    }

}
