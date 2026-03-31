package dao;

import entity.Service;
import utils.DataConnect;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ServiceDao {
    //Check trùng tên
    public boolean isServiceNameExist(String name) {
        String sql = """
                    SELECT 1 FROM services WHERE name = ?
                """;

        try (Connection con = DataConnect.openConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }

    //Tạo
    public boolean addService(Service service){
        String sql = """
                INSERT INTO services(name, price) VALUES (?, ?)
                """;
        try(Connection con = DataConnect.openConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, service.getName());
            ps.setDouble(2, service.getPrice());
            return  ps.executeUpdate() > 0;
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return false;
    }

    //Đọc
    public List<Service> getAllServices(){
        List<Service> services = new ArrayList<>();
        String sql = """
                SELECT * FROM services
                """;
        try(Connection con = DataConnect.openConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Service s = new Service(
                        rs.getInt("service_id"),
                        rs.getString("name"),
                        rs.getDouble("price")
                );
                services.add(s);
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return  services;
    }

    // Cập nhật
    public boolean updateService(Service service){
        String sql = """
                UPDATE services SET name = ?, price = ? WHERE service_id = ?
                """;
        try(Connection con = DataConnect.openConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, service.getName());
            ps.setDouble(2, service.getPrice());
            ps.setInt(3, service.getServiceId());

            return  ps.executeUpdate() > 0;
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return false;
    }

    // Xóa
    public boolean deleteService(int serviceId){
        String sql = """
                DELETE FROM services WHERE service_id = ?
                """;
        try(Connection con = DataConnect.openConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, serviceId);
            return  ps.executeUpdate() > 0;
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return false;
    }

    //Tìm dịch vụ theo id để cập nhật
    public Service findServiceById(int id){
        String sql = """
                SELECT * FROM services WHERE service_id = ?
                """;
        try(Connection con = DataConnect.openConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                return new Service(
                        rs.getInt("service_id"),
                        rs.getString("name"),
                        rs.getDouble("price")
                );
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return null;
    }
}
