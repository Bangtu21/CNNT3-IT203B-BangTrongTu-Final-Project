package presentation;

import Service.AuthService;
import Service.EquipmentService;
import Service.RoomService;
import Service.ServiceService;
import entity.*;
import utils.Color;
import utils.ValidationUtil;
import Service.BookingService;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static AuthService auth = new AuthService();
    private static ServiceService serviceService = new ServiceService();
    private static RoomService roomService = new RoomService();
    private static EquipmentService equipmentService = new EquipmentService();
    private static BookingService bookingService = new BookingService();

    public static void main(String[] args) {
        while (true) {
            System.out.println(Color.BLUE+"\n====HỆ THỐNG QUẢN LÝ ĐẶT PHÒNG & DỊCH VỤ VĂN PHÒNG====");
            System.out.println("║   1. ĐĂNG KÝ   |  2. ĐĂNG NHẬP     |  0. THOÁT     ║");
            System.out.println("======================================================"+Color.RESET);
            System.out.printf("Nhập lựa chọn của bạn: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    registerMenu();
                    break;
                case 2:
                    loginMenu();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ. Hãy chọn lại");
                    break;
            }
        }
    }

    //========ĐĂNG KÝ==============
    private static void registerMenu() {
        String username;
        do {
            System.out.print("Tên đăng ký: ");
            username = sc.nextLine();
            if (ValidationUtil.isEmpty(username)) {
                System.out.println("Không được để trống!");
            }
        } while (ValidationUtil.isEmpty(username));

        String password;
        do {
            System.out.print("Mật khẩu: ");
            password = sc.nextLine();
            if (ValidationUtil.isEmpty(password)) {
                System.out.println("Không được để trống!");
            }
        } while (ValidationUtil.isEmpty(password));

        String fullName;
        do {
            System.out.print("Tên đầy đủ: ");
            fullName = sc.nextLine();
            if (ValidationUtil.isEmpty(fullName)) {
                System.out.println("Không được để trống!");
            }
        } while (ValidationUtil.isEmpty(fullName));

        String phone;

        while (true) {
            System.out.print("Phone: ");
            phone = sc.nextLine();

            //rỗng
            if (ValidationUtil.isEmpty(phone)) {
                System.out.println("Không được để trống!");
                continue;
            }

            //sai format
            if (!phone.matches("^0\\d{9}$")) {
                System.out.println("Số điện thoại phải 10 số và bắt đầu bằng 0!");
                continue;
            }

            //trùng
            if (auth.checkPhone(phone)) {
                System.out.println("Số điện thoại đã tồn tại!");
                continue;
            }
            break;
        }

        String department;
        do {
            System.out.print("Phòng ban: ");
            department = sc.nextLine();
            if (ValidationUtil.isEmpty(department)) {
                System.out.println("Không được để trống!");
            }
        } while (ValidationUtil.isEmpty(department));

        if (auth.register(username, password, fullName, phone, department)) {
            System.out.println("Đăng ký thành công!");
        }
    }

    //===========ĐĂNG NHẬP===============
    private static void loginMenu() {
        String username;
        do {
            System.out.print("Username: ");
            username = sc.nextLine();

            if (ValidationUtil.isEmpty(username)) {
                System.out.println("Không được để trống!");
            }
        } while (ValidationUtil.isEmpty(username));

        String password;
        do {
            System.out.print("Password: ");
            password = sc.nextLine();

            if (ValidationUtil.isEmpty(password)) {
                System.out.println("Không được để trống!");
            }
        } while (ValidationUtil.isEmpty(password));

        User user = auth.login(username, password);

        if (user == null) {
            System.out.println("Sai tài khoản hoặc mật khẩu!");
            return;
        }

        //Bị khóa
        if (user.getStatus().equalsIgnoreCase("BLOCK")) {
            System.out.println("Tài khoản đã bị khóa!");
            return;
        }

        System.out.println("Đăng nhập thành công!");
        switch (user.getRole()) {
            case "ADMIN":
                adminMenu(user);
                break;
            case "EMPLOYEE":
                employeeMenu(user);
                break;
            case "SUPPORT":
                supportMenu(user);
                break;
        }
    }

    //=========ADMIN MENU================
    private static void adminMenu(User user) {
        System.out.println("\n========================================");
        System.out.printf("║ Người dùng: %s            ║\n", user.getFullName());
        while (true) {
            System.out.println("============== ADMIN MENU ==============");
            System.out.println("║ 1. Quản lý phòng                     ║");
            System.out.println("║ 2. Quản lý booking                   ║");
            System.out.println("║ 3. Quản lý dịch vụ                   ║");
            System.out.println("║ 4. Quản lý nhân viên                 ║");
            System.out.println("║ 5. Quản lý thiết bị                  ║");
            System.out.println("║ 0. Đăng xuất                         ║");
            System.out.println("========================================");
            System.out.print("Chọn chức năng: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    manageRoomMenu(user);
                    break;
                case 2:
                    bookingApprovalMenu();
                    break;
                case 3:
                    manageServiceMenu();
                    break;
                case 4:
                    managerUserMenu(user);
                    break;
                case 5:
                    manageEquipment();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ. Hãy chọn lại");
                    break;
            }
        }
    }

    //===========EMPLOYEE MENU===================
    private static void employeeMenu(User  user) {
        System.out.println("\n=======================================");
        System.out.printf("║ Người dùng: %-23s ║\n", user.getFullName());
        while (true) {
            System.out.println("============ EMPLOYEE MENU ============");
            System.out.println("║ 1. Quản lý phòng                    ║");
            System.out.println("║ 2. Đặt booking                      ║");
            System.out.println("║ 3. Quản lý thông tin cá nhân        ║");
            System.out.println("║ 4. Danh sách đặt phòng              ║");
            System.out.println("║ 0. Đăng xuất                        ║");
            System.out.println("=======================================");
            System.out.print("Chọn chức năng: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    manageRoomMenu(user);
                    break;
                case 2:
                    createBookingMenu(user);
                    break;
                case 3:
                    managerProfile(user);
                    break;
                case 4:
                    List<Booking> list = bookingService.getBookingByUser(user.getUserId());
                    if (list.isEmpty()) {
                        System.out.println("Bạn chưa có booking nào!");
                    } else {
                        System.out.println("============================================================Danh Sách Phòng Đã Đặt============================================================");
                        list.forEach(System.out::println);
                        System.out.println("==============================================================================================================================================");
                    }
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ. Hãy chọn lại");
                    break;
            }
        }
    }

    //==========SUPORT MENU==================
    private static void supportMenu(User user) {
        System.out.println("\n===== SUPPORT MENU =====");
        System.out.println("1. Xem công việc được giao");
        System.out.println("2. Cập nhật trạng thái");
        System.out.println("0. Đăng xuất");
        System.out.print("Chọn: ");

        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {
            case 1:
                System.out.println("Đang pha triển chức năng.....");
                break;
            case 2:
                System.out.println("Đang pha triển chức năng.....");
                break;
            case 0:
                return;
        }
    }

    //============Quản lý dịch vụ =================
    public static void manageServiceMenu(){
        while (true) {
            System.out.println("=========== Quản Lý Dịch Vụ ===========");
            System.out.println("║ 1. Thêm dịch vụ                     ║");
            System.out.println("║ 2. Xem danh sách dịch vụ            ║");
            System.out.println("║ 3. Sửa dịch vụ                      ║");
            System.out.println("║ 4. Xóa dịch vụ                      ║");
            System.out.println("║ 0. Quay lại                         ║");
            System.out.println("=======================================");
            System.out.print("Chọn: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Tên: ");
                    String name = sc.nextLine();

                    System.out.print("Giá: ");
                    double price = sc.nextDouble();
                    sc.nextLine();

                    if (serviceService.addService(name, price)) {
                        System.out.println("Thêm thành công!");
                    }
                    break;

                case 2:
                    System.out.println("=======================Danh Sách Dịch Vụ=======================");
                    serviceService.getAll().forEach(System.out::println);
                    System.out.println("===============================================================");
                    break;

                case 3:
                    System.out.print("ID: ");
                    int idUpdate = sc.nextInt();
                    sc.nextLine();

                    Service s = serviceService.findById(idUpdate);

                    if (s == null) {
                        System.out.println("ID không tồn tại!");
                        break;
                    }

                    int choiceUpdate;

                    do {
                        System.out.println("=========================== Dịch Vụ============================");
                        System.out.println(s);
                        System.out.println("===============================================================");
                        System.out.println("1. Sửa tên");
                        System.out.println("2. Sửa giá");
                        System.out.println("0. Lưu");
                        System.out.print("Chọn: ");

                        choiceUpdate = sc.nextInt();
                        sc.nextLine();

                        switch (choiceUpdate) {
                            case 1:
                                System.out.print("Tên: ");
                                s.setName(sc.nextLine());
                                break;

                            case 2:
                                System.out.print("Giá: ");
                                s.setPrice(sc.nextDouble());
                                sc.nextLine();
                                break;

                            case 0:
                                if (serviceService.update(s)) {
                                    System.out.println("Cập nhật thành công!");
                                } else {
                                    System.out.println("Thất bại!");
                                }
                                break;

                            default:
                                System.out.println("Không hợp lệ!");
                        }

                    } while (choiceUpdate != 0);

                    break;

                case 4:
                    System.out.print("ID: ");
                    int idDelete = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Bạn có chắc muốn xóa không? (y/n): ");
                    String confirm = sc.nextLine();

                    if (confirm.equalsIgnoreCase("y")) {
                        if (serviceService.delete(idDelete)) {
                            System.out.println("Xóa thành công!");
                        } else {
                            System.out.println("Xóa thất bại. Không tìm thấy id!");
                        }
                    } else {
                        System.out.println("Đã hủy thao tác!");
                    }
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ. Hãy chọn lại");
                    break;
            }
        }
    }

    //=================Quản lý Phòng========================
    private static void manageRoomMenu(User user) {
        while (true) {
            System.out.println("========= Quản Lý Phòng =========");
            if (user.getRole().equals("ADMIN")) {
                System.out.println("║ 1. Thêm phòng                 ║");
                System.out.println("║ 2. Xem danh sách              ║");
                System.out.println("║ 3. Sửa phòng                  ║");
                System.out.println("║ 4. Xóa phòng                  ║");
                System.out.println("║ 0. Quay lại                   ║");
                System.out.println("=================================");
                System.out.print("Chọn: ");
            }else{
                System.out.println("║ 2. Xem danh sách              ║");
                System.out.println("║ 0. Quay lại                   ║");
                System.out.println("=================================");
                System.out.print("Chọn: ");
            }
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    if (!user.getRole().equals("ADMIN")) {
                        System.out.println("Lựa chọn không hợp lệ. Hãy chọn lại!");
                        break;
                    }

                    String name;
                    do {
                        System.out.print("Tên phòng: ");
                        name = sc.nextLine();

                        if (ValidationUtil.isEmpty(name)) {
                            System.out.println("Không được để trống!");
                        }
                    } while (ValidationUtil.isEmpty(name));

                    System.out.print("Sức chứa: ");
                    int capacity = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Vị trí: ");
                    String location = sc.nextLine();

                    String type;
                    while (true) {
                        System.out.print("Loại (NORMAL/VIP): ");
                        type = sc.nextLine();

                        if (ValidationUtil.isValidType(type)) {
                            break;
                        }
                    }

                    if (roomService.addRoom(name, capacity, location, type)) {
                        System.out.println("Thêm thành công!");
                    }
                    break;
                case 2:
                    System.out.println("======================================Danh Sách Phòng======================================");
                    roomService.getAll().forEach(System.out::println);
                    System.out.println("===========================================================================================");
                    break;
                case 3:
                    if (!user.getRole().equals("ADMIN")) {
                        System.out.println("Lựa chọn không hợp lệ. Hãy chọn lại!");
                        break;
                    }
                    System.out.println("======================================Danh Sách Phòng======================================");
                    roomService.getAll().forEach(System.out::println);
                    System.out.println("===========================================================================================");
                    System.out.print("ID: ");
                    int idUpdate = sc.nextInt();
                    sc.nextLine();

                    Room room = roomService.findById(idUpdate);

                    if (room == null) {
                        System.out.println("ID không tồn tại!");
                        continue;
                    }

                    int choiceUpdate;

                    do {
                        System.out.println("======================================Chi Tiết Phòng=======================================");
                        System.out.println(room);
                        System.out.println("===========================================================================================");
                        System.out.println("1. Sửa tên");
                        System.out.println("2. Sửa sức chứa");
                        System.out.println("3. Sửa vị trí");
                        System.out.println("4. Sửa type");
                        System.out.println("0. Lưu");
                        System.out.print("Chọn: ");

                        choiceUpdate = sc.nextInt();
                        sc.nextLine();

                        switch (choiceUpdate) {
                            case 1:
                                System.out.print("Tên: ");
                                room.setRoomName(sc.nextLine());
                                break;
                            case 2:
                                System.out.print("Sức chứa: ");
                                room.setCapacity(sc.nextInt());
                                sc.nextLine();
                                break;
                            case 3:
                                System.out.print("Vị trí: ");
                                room.setLocation(sc.nextLine());
                                break;
                            case 4:
                                System.out.print("Loại: ");
                                room.setType(sc.nextLine());
                                break;
                            case 0:
                                if (roomService.update(room)) {
                                    System.out.println("Cập nhật thành công!");
                                } else {
                                    System.out.println("Thất bại!");
                                }
                                break;
                            default:
                                System.out.println("Lựa chọn không hợp lệ!");
                        }
                    } while (choiceUpdate != 0);
                    break;
                case 4:
                    if (!user.getRole().equals("ADMIN")) {
                        System.out.println("Lựa chọn không hợp lệ. Hãy chọn lại!");
                        break;
                    }
                    System.out.print("ID: ");
                    int idDelete = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Bạn có chắc muốn xóa không? (y/n): ");
                    String confirm = sc.nextLine();

                    if (confirm.equalsIgnoreCase("y")) {
                        if (roomService.delete(idDelete)) {
                            System.out.println("Xóa thành công!");
                        } else {
                            System.out.println("Xóa thất bại. Không tìm thấy id!");
                        }
                    } else {
                        System.out.println("Đã hủy thao tác!");
                    }
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ. Hãy chọn lại");
                    break;
            }
        }
    }

    //=================Quản lý thiết bị====================
    private static void manageEquipment() {
        while (true) {
            System.out.println("========= Quản Lý Thiết Bị =========");
            System.out.println("║ 1. Thêm thiết bị                 ║");
            System.out.println("║ 2. Xem danh sách thiết bị        ║");
            System.out.println("║ 3. Sửa thiết bị                  ║");
            System.out.println("║ 4. Xóa thiết bị                  ║");
            System.out.println("║ 0. Quay lại                      ║");
            System.out.println("====================================");
            System.out.print("Chọn: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Tên thiết bị: ");
                    String name = sc.nextLine();

                    System.out.print("Tổng số: ");
                    int total = sc.nextInt();

                    System.out.print("Có sẵn: ");
                    int available = sc.nextInt();
                    sc.nextLine();

                    if (equipmentService.add(name, total, available)) {
                        System.out.println("Thêm thành công!");
                    }
                    break;
                case 2:
                    System.out.println("======================Danh Sách Thiết Bị======================");
                    equipmentService.getAll().forEach(System.out::println);
                    System.out.println("==============================================================");
                    break;
                case 3:
                    System.out.print("ID: ");
                    int idUpdate = sc.nextInt();
                    sc.nextLine();

                    Equipment e = equipmentService.findById(idUpdate);

                    if (e == null) {
                        System.out.println("ID không tồn tại!");
                        break;
                    }

                    int choiceUpdate;

                    do {
                        System.out.println("===========================Thiết Bị===========================");
                        System.out.println(e);
                        System.out.println("==============================================================");

                        System.out.println("1. Sửa tên");
                        System.out.println("2. Sửa tổng số");
                        System.out.println("3. Sửa số lượng có sẵn");
                        System.out.println("0. Lưu");
                        System.out.print("Chọn: ");

                        choiceUpdate = sc.nextInt();
                        sc.nextLine();

                        switch (choiceUpdate) {
                            case 1:
                                System.out.print("Tên: ");
                                e.setName(sc.nextLine());
                                break;

                            case 2:
                                System.out.print("Tổng số: ");
                                e.setTotalQuantity(sc.nextInt());
                                sc.nextLine();
                                break;
                            case 3:
                                System.out.print("Có sẵn: ");
                                e.setAvailableQuantity(sc.nextInt());
                                sc.nextLine();
                                break;
                            case 0:
                                if (equipmentService.update(e)) {
                                    System.out.println("Cập nhật thành công!");
                                } else {
                                    System.out.println("Thất bại!");
                                }
                                break;
                            default:
                                System.out.println("Không hợp lệ!");
                        }

                    } while (choiceUpdate != 0);
                    break;
                case 4:
                    System.out.print("ID: ");
                    int delId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Bạn có chắc muốn xóa không? (y/n): ");
                    String confirm = sc.nextLine();

                    if (confirm.equalsIgnoreCase("y")) {
                        if (equipmentService.delete(delId)) {
                            System.out.println("Xóa thành công!");
                        } else {
                            System.out.println("Xóa thất bại. Không tìm thấy id!");
                        }
                    } else {
                        System.out.println("Đã hủy thao tác!");
                    }
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ. Hãy chọn lại");
                    break;
            }
        }
    }

    //=====================Quản lý nhân viên==================
    public static void managerUserMenu(User user) {
        while (true) {
            System.out.println("=======================================================DANH SÁCH NHÂN VIÊN=======================================================");
            List<User> users = auth.getAllUsersExceptAdmin();
            for (User u : users) {
                System.out.println(u);
            }
            System.out.println("=================================================================================================================================");
            System.out.println("║   1. Cập nhật trạng thái  ║");
            System.out.println("║   0. Quay lại             ║");
            System.out.println("=============================");
            System.out.print("Chọn: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    int id;
                    while (true) {
                        System.out.print("Nhập ID cần cập nhật: ");
                        id = sc.nextInt();
                        sc.nextLine();

                        if (!auth.checkUserById(id)) {
                            System.out.println("ID không hợp lệ!");
                        } else if (id == 1) {
                            System.out.println("ID không hợp lệ!");
                        } else {
                            break;
                        }
                    }

                    System.out.print("Nhập trạng thái (ACTIVE/BLOCK): ");
                    String status = sc.nextLine();

                    if (auth.updateStatus(id, status, user)) {
                        System.out.println("Cập nhật thành công!");
                    }
                    break;

                case 0:
                    return;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
                    break;
            }
        }
    }

    //===================Quản lý thông tin cá nhân====================
    public static void managerProfile(User user) {
        int choice;

        do {
            System.out.println("======================================================= THÔNG TIN CÁ NHÂN =======================================================");
            System.out.println(user);
            System.out.println("=================================================================================================================================");
            System.out.println("║   1. Sửa số điện thoại    ║");
            System.out.println("║   2. Sửa phòng ban        ║");
            System.out.println("║   0. Quay lại             ║");
            System.out.println("=============================");
            System.out.print("Chọn: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    String phone;
                    do {
                        System.out.print("Nhập SĐT mới: ");
                        phone = sc.nextLine();

                        if (!phone.matches("^0\\d{9}$")) {
                            System.out.println("SĐT phải 10 số và bắt đầu bằng 0!");
                        }

                    } while (!phone.matches("^0\\d{9}$"));

                    if (auth.updateProfile(user, phone, user.getDepartment())) {
                        System.out.println("Cập nhật thành công!");
                    }
                    break;

                case 2:
                    String department;
                    do {
                        System.out.print("Nhập phòng ban mới: ");
                        department = sc.nextLine();

                        if (ValidationUtil.isEmpty(department)) {
                            System.out.println("Không được để trống!");
                        }

                    } while (ValidationUtil.isEmpty(department));

                    if (auth.updateProfile(user, user.getPhone(), department)) {
                        System.out.println("Cập nhật thành công!");
                    }
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
                    break;
            }
        }while (choice != 0);
    }

    //===============MENU ĐẶT BOOKING CỦA EMPLOYEE=======================
    private static void createBookingMenu(User user) {
        System.out.println("====================================Danh Sách Các Phòng====================================");
        roomService.getAll().forEach(System.out::println);
        System.out.println("===========================================================================================");
        int roomId;
        while (true) {
            System.out.print("Chọn ID phòng muốn đặt: ");
            roomId = sc.nextInt();

            if (!roomService.isRoomExist(roomId)) {
                System.out.println("ID phòng không tồn tại! Nhập lại.");
            } else {
                break;
            }
        }
        sc.nextLine();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        LocalDateTime start;
        LocalDateTime end;

        while (true) {
            System.out.print("Bắt đầu (yyyy-MM-dd HH:mm): ");
            start = LocalDateTime.parse(sc.nextLine(),  formatter);

            System.out.print("Kết thúc (yyyy-MM-dd HH:mm): ");
            end = LocalDateTime.parse(sc.nextLine(),  formatter);

            if (!bookingService.isValidTime(start, end)) {
                System.out.println("Lỗi. Nhập lại thời gian!");
                continue;
            }
            if (!bookingService.isRoomAvailable(roomId, start, end)) {
                System.out.println("Phòng đã bị đặt trong thời gian này!");
                continue;
            }

            break;
        }

        Map<Integer, Integer> equipments = new HashMap<>();

        equipmentService.getAll().forEach(System.out::println);

        while (true) {
            System.out.print("Chọn ID thiết bị (0 để dừng): ");
            int id = sc.nextInt();
            if (id == 0) break;

            System.out.print("Số lượng thiết bị: ");
            int qty = sc.nextInt();

            if (equipmentService.checkEquipmentAvailable(id, qty)) {
                equipments.put(id, qty);
            }
        }
        sc.nextLine();

        Map<Integer, Integer> services = new HashMap<>();

        serviceService.getAll().forEach(System.out::println);

        while (true) {
            System.out.print("Chọn ID dịch vụ (0 để dừng): ");
            int id = sc.nextInt();
            if (id == 0) break;

            System.out.print("Số lượng dịch vụ: ");
            int qty = sc.nextInt();

            services.put(id, qty);
        }
        sc.nextLine();

        if (bookingService.createFullBooking(user, roomId, start, end, equipments, services)) {
            System.out.println("Thành công!");
        } else {
            System.out.println("Thất bại!");
        }
    }

    //==============MENU DUYỆT==================================
    private static void bookingApprovalMenu() {
        while (true) {

            List<Booking> list = bookingService.getAllBookings();

            if (list.isEmpty()) {
                System.out.println("Không có booking!");
                return;
            }

            list.forEach(System.out::println);

            System.out.println("\n===== DUYỆT BOOKING =====");
            System.out.println("1. Duyệt");
            System.out.println("2. Từ chối");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");

            int choose = sc.nextInt();

            if (choose == 0) return;

            System.out.print("Nhập bookingId: ");
            int id = sc.nextInt();

            boolean result = false;

            switch (choose) {
                case 1:
                    result = bookingService.approveBooking(id);
                    System.out.println(result ? "Duyệt thành công!" : "Duyệt thất bại!");
                    break;

                case 2:
                    result = bookingService.rejectBooking(id);
                    System.out.println(result ? "Đã từ chối!" : "Thất bại!");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
                    break;
            }
        }
    }
}
