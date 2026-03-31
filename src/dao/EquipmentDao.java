package dao;

import entity.Equipment;
import utils.DataConnect;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EquipmentDao {
    //Check trùng tên
    public boolean checkNameEquipment(String name){
        String sql = """
                SELECT 1 FROM equipment WHERE name = ?
                """;
        try(Connection con = DataConnect.openConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();
            return  rs.next();

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return false;
    }

    //CREATE
    public boolean addEquipment(Equipment equipment) {
        String sql = """
                INSERT INTO equipment(name, total_quantity, available_quantity) VALUES (?, ?, ?)
                """;
        try(Connection con = DataConnect.openConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, equipment.getName());
            ps.setInt(2, equipment.getTotalQuantity());
            ps.setInt(3, equipment.getAvailableQuantity());

            return ps.executeUpdate() > 0;

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return false;
    }

    //READ
    public List<Equipment> getAllEquipment() {
        List<Equipment> equipmentList = new ArrayList<>();
        String sql = """
                SELECT * FROM equipment
                """;
        try(Connection con = DataConnect.openConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                equipmentList.add(new Equipment(
                        rs.getInt("equipment_id"),
                        rs.getString("name"),
                        rs.getInt("total_quantity"),
                        rs.getInt("available_quantity")
                ));
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return equipmentList;
    }

    //UPDATE
    public boolean updateEquipment(Equipment equipment) {
        String sql = """
                UPDATE equipment SET name=?, total_quantity=?, available_quantity=? WHERE equipment_id=?
                """;
        try(Connection con = DataConnect.openConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, equipment.getName());
            ps.setInt(2, equipment.getTotalQuantity());
            ps.setInt(3, equipment.getAvailableQuantity());
            ps.setInt(4, equipment.getEquipmentId());

            return ps.executeUpdate() > 0;
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return false;
    }

    //DELETE
    public boolean deleteEquipment(int id) {
        String sql = """
                DELETE FROM equipment WHERE equipment_id=?
                """;
        try(Connection con = DataConnect.openConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return false;
    }

    //Tìm thiết bị theo id để cập nhật
    public Equipment findEquipmentById(int id) {
        String sql = """
                SELECT * FROM equipment WHERE equipment_id=?
                """;
        try(Connection con = DataConnect.openConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Equipment(
                        rs.getInt("equipment_id"),
                        rs.getString("name"),
                        rs.getInt("total_quantity"),
                        rs.getInt("available_quantity")
                );
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return null;
    }

    //Trừ thiết bị khi booking
    public boolean decreaseEquipment(Connection con, int id, int qty) throws SQLException {
        String sql = """
                UPDATE equipment
                SET available_quantity = available_quantity - ?
                WHERE equipment_id = ? AND available_quantity >= ?
                """;

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, qty);
        ps.setInt(2, id);
        ps.setInt(3, qty);

        return ps.executeUpdate() > 0;
    }
}
