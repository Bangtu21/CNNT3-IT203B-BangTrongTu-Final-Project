package entity;

public class Service {
    private int serviceId;
    private String name;
    private double price;

    public Service() {}

    public Service(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public Service(int serviceId, String name, double price) {
        this.serviceId = serviceId;
        this.name = name;
        this.price = price;
    }

    @Override
    public String toString() {
        return String.format(
                "║ID: %-5d | Tên: %-20s | Giá: %,12.0f VND║",
                serviceId, name, price
        );
    }

    public int getServiceId() {
        return serviceId;
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
