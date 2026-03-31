package entity;

public class Equipment {
    private int equipmentId;
    private String name;
    private int totalQuantity;
    private int availableQuantity;

    public Equipment() {}

    public Equipment(String name, int totalQuantity, int availableQuantity) {
        this.name = name;
        this.totalQuantity = totalQuantity;
        this.availableQuantity = availableQuantity;
    }

    public Equipment(int id, String name, int totalQuantity, int availableQuantity) {
        this.equipmentId = id;
        this.name = name;
        this.totalQuantity = totalQuantity;
        this.availableQuantity = availableQuantity;
    }

    @Override
    public String toString() {
        return String.format(
                "║ID: %-2d | Tên: %-15s | Tổng số: %-4d | Có sẵn: %-4d║",
                equipmentId, name, totalQuantity, availableQuantity
        );
    }

    public int getEquipmentId() {
        return equipmentId;
    }

    public void setEquipmentId(int equipmentId) {
        this.equipmentId = equipmentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getTotalQuantity() {
        return totalQuantity;
    }

    public void setTotalQuantity(int totalQuantity) {
        this.totalQuantity = totalQuantity;
    }

    public int getAvailableQuantity() {
        return availableQuantity;
    }

    public void setAvailableQuantity(int availableQuantity) {
        this.availableQuantity = availableQuantity;
    }
}
