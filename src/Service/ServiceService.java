package Service;

import dao.ServiceDao;
import entity.Service;
import utils.ValidationUtil;

import java.util.List;

public class ServiceService {
    private ServiceDao serviceDAO = new ServiceDao();

    public Service findById(int id){
        return serviceDAO.findServiceById(id);
    }

    public boolean addService(String name, double price) {
        if (ValidationUtil.isEmpty(name)) {
            System.out.println("Tên không được để trống!");
            return false;
        }

        if (serviceDAO.isServiceNameExist(name)) {
            System.out.println("Tên dịch vụ đã tồn tại!");
            return false;
        }

        if (price <= 0) {
            System.out.println("Giá phải > 0!");
            return false;
        }

        Service service = new Service(name, price);
        return serviceDAO.addService(service);
    }

    public List<Service> getAll() {
        return serviceDAO.getAllServices();
    }

    public boolean update(Service service) {
        if (ValidationUtil.isEmpty(service.getName())){
            System.out.println("Không được để trống");
            return false;
        }

        if (service.getPrice() <= 0) {
            System.out.println("Giá phải > 0!");
            return false;
        }

        return serviceDAO.updateService(service);
    }

    public boolean delete(int id) {
        return serviceDAO.deleteService(id);
    }
}
