package Service;

import dao.EquipmentDao;
import entity.Equipment;
import utils.ValidationUtil;

import java.util.List;

public class EquipmentService {
    private EquipmentDao equipmentDao = new EquipmentDao();

    public Equipment findById(int equipmentId) {
        return equipmentDao.findEquipmentById(equipmentId);
    }

    public boolean add(String name, int total, int available) {
        if (ValidationUtil.isEmpty(name)) {
            System.out.println("Không được để trống!");
            return false;
        }

        if (equipmentDao.checkNameEquipment(name)) {
            System.out.println("Tên thiết bị đã tồn tại!");
            return false;
        }

        if (total <= 0 || available < 0 || available > total) {
            System.out.println("Số lượng không hợp lệ!");
            return false;
        }

        return equipmentDao.addEquipment(new Equipment(name, total, available));
    }

    public List<Equipment> getAll() {
        return equipmentDao.getAllEquipment();
    }

    public boolean update(Equipment equipment) {
        if (ValidationUtil.isEmpty(equipment.getName())) {
            System.out.println("Không được để trống!");
            return false;
        }

        if (equipment.getTotalQuantity() <= 0 || equipment.getAvailableQuantity() < 0 || equipment.getAvailableQuantity() > equipment.getTotalQuantity()) {
            System.out.println("Số lượng không hợp lệ!");
            return false;
        }

        return equipmentDao.updateEquipment(equipment);
    }

    public boolean delete(int id) {
        return equipmentDao.deleteEquipment(id);
    }

    //
    public boolean checkEquipmentAvailable(int equipmentId, int quantity) {
        Equipment eq = equipmentDao.findEquipmentById(equipmentId);

        if (eq == null) {
            System.out.println("Thiết bị không tồn tại!");
            return false;
        }

        if (quantity <= 0) {
            System.out.println("Số lượng phải > 0!");
            return false;
        }

        if (quantity > eq.getAvailableQuantity()) {
            System.out.println("Không đủ thiết bị! Còn: " + eq.getAvailableQuantity());
            return false;
        }

        return true;
    }
}
