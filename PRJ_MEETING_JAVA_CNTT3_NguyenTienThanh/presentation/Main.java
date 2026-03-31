package PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.presentation;

import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.business.*;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.dao.UserDAO;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.entity.*;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.utils.Color;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static UserBusiness userBiz = new UserBusiness();
    private static RoomBusiness roomBiz = new RoomBusiness();
    private static EquipmentBusiness equipBiz = new EquipmentBusiness();
    private static ServiceBusiness serviceBiz = new ServiceBusiness();
    private static BookingBusiness bookingBiz = new BookingBusiness();

    private static User currentUser = null;

    private static int getIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Integer.parseInt(sc.nextLine()); }
            catch (NumberFormatException ex) { System.out.println(Color.RED + ">>> Lỗi: Vui lòng chỉ nhập số nguyên!" + Color.RESET); }
        }
    }

    private static double getDoubleInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Double.parseDouble(sc.nextLine()); }
            catch (NumberFormatException ex) { System.out.println(Color.RED + ">>> Lỗi: Vui lòng chỉ nhập số hợp lệ!" + Color.RESET); }
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println(Color.BLUE + "\n╔═════════════════════════════════════════════════╗");
            System.out.println("║              HỆ THỐNG PTIT MEETING              ║");
            System.out.println("╠═════════════════════════════════════════════════╣");
            System.out.println("║  1. Đăng nhập                                   ║");
            System.out.println("║  2. Đăng ký tài khoản                           ║");
            System.out.println("║  3. Quên mật khẩu                               ║");
            System.out.println("║  0. Thoát chương trình                          ║");
            System.out.println("╚═════════════════════════════════════════════════╝" + Color.RESET);
            System.out.print(Color.YELLOW + "▶ Chọn chức năng: " + Color.RESET);

            String c = sc.nextLine();
            if (c.equals("1")) handleLogin();
            else if (c.equals("2")) handleRegister();
            else if (c.equals("3")) handleForgot();
            else if (c.equals("0")) { System.out.println(Color.GREEN + ">>> Cảm ơn bạn đã sử dụng hệ thống. Tạm biệt!" + Color.RESET); System.exit(0); }
            else System.out.println(Color.RED + ">>> Lựa chọn sai, vui lòng nhập lại!" + Color.RESET);
        }
    }

    private static void handleLogin() {
        System.out.print("User: "); String un = sc.nextLine();
        System.out.print("Pass: "); String pw = sc.nextLine();
        currentUser = userBiz.login(un, pw);
        if (currentUser != null) {
            System.out.println(Color.GREEN + ">>> Đăng nhập thành công! Xin chào " + currentUser.getFullName() + Color.RESET);
            if (currentUser.getRole().equals("admin")) showAdminMenu();
            else showUserMenu();
        } else System.out.println(Color.RED + ">>> Sai tài khoản hoặc mật khẩu!" + Color.RESET);
    }

    private static void handleRegister() {
        System.out.println(Color.CYAN + "\n--- ĐĂNG KÝ TÀI KHOẢN ---" + Color.RESET);
        System.out.print("User: "); String un = sc.nextLine();
        System.out.print("Pass: "); String pw = sc.nextLine();
        System.out.print("Tên: "); String fn = sc.nextLine();
        System.out.print("Email: "); String em = sc.nextLine();
        System.out.print(Color.YELLOW + "Quyền (1. Nhân viên | 2. Khách): " + Color.RESET);
        String r = sc.nextLine().equals("2") ? "customer" : "employee";
        if (userBiz.register(new User(un, pw, fn, r, em))) System.out.println(Color.GREEN + ">>> Đăng ký thành công!" + Color.RESET);
    }

    private static void handleForgot() {
        System.out.println(Color.CYAN + "\n--- QUÊN MẬT KHẨU ---" + Color.RESET);
        System.out.print("Nhập Username: "); String un = sc.nextLine();
        String otp = userBiz.generateOTP(un);
        if (otp == null) { System.out.println(Color.RED + ">>> Tài khoản không tồn tại!" + Color.RESET); return; }

        System.out.println(Color.BLUE + "[HỆ THỐNG EMAIL] Mã OTP của bạn là: " + otp + Color.RESET);
        System.out.print(Color.YELLOW + "▶ Nhập OTP để xác nhận: " + Color.RESET);
        if (!sc.nextLine().equals(otp)) { System.out.println(Color.RED + ">>> OTP sai! Đã hủy thao tác." + Color.RESET); return; }

        System.out.print("Nhập Pass MỚI (>= 6 ký tự): "); String np = sc.nextLine();
        System.out.print("Xác nhận Pass MỚI: ");
        if (!sc.nextLine().equals(np)) { System.out.println(Color.RED + ">>> Mật khẩu không khớp!" + Color.RESET); return; }
        System.out.println(userBiz.changePasswordAfterOTP(un, np));
    }

    private static void showAdminMenu() {
        while (currentUser != null) {
            System.out.println(Color.CYAN + "\n╔═════════════════════════════════════════════════╗");
            System.out.println("║             BẢNG ĐIỀU KHIỂN ADMIN               ║");
            System.out.println("╠═════════════════════════════════════════════════╣");
            System.out.println("║  1. Quản lý Người dùng                          ║");
            System.out.println("║  2. Quản lý Phòng họp                           ║");
            System.out.println("║  3. Quản lý Thiết bị                            ║");
            System.out.println("║  4. Quản lý Dịch vụ                             ║");
            System.out.println("║  5. DUYỆT & PHÂN CÔNG ĐẶT PHÒNG                 ║");
            System.out.println("║  0. Đăng xuất                                   ║");
            System.out.println("╚═════════════════════════════════════════════════╝" + Color.RESET);
            System.out.print(Color.YELLOW + "▶ Chọn chức năng: " + Color.RESET);

            String c = sc.nextLine();
            if (c.equals("1")) manageUsers();
            else if (c.equals("2")) manageRooms();
            else if (c.equals("3")) manageEquips();
            else if (c.equals("4")) manageServices();
            else if (c.equals("5")) manageBookings();
            else if (c.equals("0")) { currentUser = null; System.out.println(Color.GREEN + ">>> Đã đăng xuất!" + Color.RESET); }
            else System.out.println(Color.RED + ">>> Lựa chọn sai!" + Color.RESET);
        }
    }

    private static void manageUsers() {
        while (true) {
            System.out.println(Color.CYAN + "\n╔═════════════════════════════════════════════════╗");
            System.out.println("║               QUẢN LÝ NGƯỜI DÙNG                ║");
            System.out.println("╠═════════════════════════════════════════════════╣");
            System.out.println("║  1. Xem danh sách                               ║");
            System.out.println("║  2. Cấp tài khoản Support Staff                 ║");
            System.out.println("║  0. Quay lại                                    ║");
            System.out.println("╚═════════════════════════════════════════════════╝" + Color.RESET);
            System.out.print(Color.YELLOW + "▶ Chọn: " + Color.RESET);
            String c = sc.nextLine();

            if (c.equals("0")) break;
            else if (c.equals("1")) {
                // ĐÃ TĂNG ĐỘ RỘNG CÁC CỘT ĐỂ KHÔNG BỊ VỠ KHUNG (Tên ĐN: 25, Họ tên: 30, Email: 30)
                System.out.println(Color.BLUE + "\n┌────────────┬───────────────────────────┬────────────────────────────────┬────────────────────────────────┐");
                System.out.printf ("│ %-10s │ %-25s │ %-30s │ %-30s │\n", "VAI TRÒ", "TÊN ĐĂNG NHẬP", "HỌ VÀ TÊN", "EMAIL");
                System.out.println("├────────────┼───────────────────────────┼────────────────────────────────┼────────────────────────────────┤");
                for (User u : new UserDAO().getAllUsers()) {
                    System.out.printf ("│ %-10s │ %-25s │ %-30s │ %-30s │\n", u.getRole().toUpperCase(), u.getUsername(), u.getFullName(), u.getEmail());
                }
                System.out.println("└────────────┴───────────────────────────┴────────────────────────────────┴────────────────────────────────┘" + Color.RESET);
            } else if (c.equals("2")) {
                System.out.print("User: "); String un = sc.nextLine();
                System.out.print("Pass: "); String pw = sc.nextLine();
                System.out.print("Tên: "); String fn = sc.nextLine();
                System.out.print("Email (Validate): "); String em = sc.nextLine();
                System.out.print("Phone (10 số): "); String ph = sc.nextLine();
                System.out.print("Phòng ban: "); String de = sc.nextLine();

                System.out.println(Color.YELLOW + "▶ Vai trò được cấp: SUPPORT STAFF (Mặc định)" + Color.RESET);
                String role = "support";
                System.out.println(userBiz.registerByAdmin(new User(un, pw, fn, role, em), ph, de));
            }
        }
    }

    private static void manageRooms() {
        while (true) {
            System.out.println(Color.CYAN + "\n╔═════════════════════════════════════════════════╗");
            System.out.println("║                QUẢN LÝ PHÒNG HỌP                ║");
            System.out.println("╠═════════════════════════════════════════════════╣");
            System.out.println("║  1. Danh sách phòng                             ║");
            System.out.println("║  2. Thêm phòng mới                              ║");
            System.out.println("║  3. Sửa thông tin phòng                         ║");
            System.out.println("║  4. Xóa phòng                                   ║");
            System.out.println("║  5. Tìm kiếm phòng theo tên                     ║");
            System.out.println("║  0. Quay lại                                    ║");
            System.out.println("╚═════════════════════════════════════════════════╝" + Color.RESET);
            System.out.print(Color.YELLOW + "▶ Chọn: " + Color.RESET);
            String c = sc.nextLine();

            if (c.equals("0")) break;
            else if (c.equals("1")) {
                printRoomTable(roomBiz.getList());
            }
            else if (c.equals("2")) {
                System.out.print("Tên: "); String n = sc.nextLine();
                System.out.print("Loại: "); String t = sc.nextLine();
                double p = getDoubleInput("Giá/h: ");
                int cap = getIntInput("Sức chứa: ");
                System.out.print("Vị trí: "); String loc = sc.nextLine();
                System.out.print("Mô tả: "); String d = sc.nextLine();
                System.out.println(roomBiz.create(new Room(n, t, p, cap, loc, d)));
            }
            else if (c.equals("3")) {
                int id = getIntInput("ID phòng sửa: ");
                Room old = roomBiz.getRoom(id);
                if (old==null) { System.out.println(Color.RED + ">>> Không thấy!" + Color.RESET); continue;}
                System.out.println(Color.BLUE + "Cũ: " + old.getRoomName() + " | Sức chứa: " + old.getCapacity() + Color.RESET);

                System.out.print("Tên mới: "); String n = sc.nextLine();
                System.out.print("Loại: "); String t = sc.nextLine();
                double p = getDoubleInput("Giá/h mới: ");
                int cap = getIntInput("Sức chứa mới: ");
                System.out.print("Vị trí: "); String loc = sc.nextLine();
                System.out.print("Mô tả: "); String d = sc.nextLine();
                System.out.println(roomBiz.update(new Room(id, n, t, p, cap, loc, d)));
            }
            else if (c.equals("4")) {
                int id = getIntInput("ID cần XÓA: ");
                System.out.print(Color.YELLOW + "Xác nhận xóa (y/n)? " + Color.RESET);
                if(sc.nextLine().equalsIgnoreCase("y")) System.out.println(roomBiz.delete(id));
            }
            else if (c.equals("5")) {
                System.out.print("Nhập tên tìm kiếm: "); String kw = sc.nextLine();
                List<Room> rs = roomBiz.search(kw);
                if(rs.isEmpty()) System.out.println(Color.RED+ ">>> Không thấy!" + Color.RESET);
                else printRoomTable(rs);
            }
        }
    }

    private static void manageEquips() {
        while (true) {
            System.out.println(Color.CYAN + "\n╔═════════════════════════════════════════════════╗");
            System.out.println("║                QUẢN LÝ THIẾT BỊ                 ║");
            System.out.println("╠═════════════════════════════════════════════════╣");
            System.out.println("║  1. Danh sách thiết bị                          ║");
            System.out.println("║  2. Thêm thiết bị mới                           ║");
            System.out.println("║  3. Sửa thiết bị                                ║");
            System.out.println("║  4. Xóa thiết bị                                ║");
            System.out.println("║  0. Quay lại                                    ║");
            System.out.println("╚═════════════════════════════════════════════════╝" + Color.RESET);
            System.out.print(Color.YELLOW + "▶ Chọn: " + Color.RESET);
            String c = sc.nextLine();

            if (c.equals("0")) break;
            else if (c.equals("1")) {
                System.out.println(Color.BLUE + "\n┌────┬──────────────────────────────────────┬──────────┬──────────┐");
                System.out.printf ("│ %-2s │ %-36s │ %-8s │ %-8s │\n", "ID", "TÊN THIẾT BỊ", "TỔNG SỐ", "SẴN SÀNG");
                System.out.println("├────┼──────────────────────────────────────┼──────────┼──────────┤");
                for(Equipment e: equipBiz.getList()) {
                    System.out.printf ("│ %-2d │ %-36s │ %-8d │ %-8d │\n", e.getEquipmentId(), e.getEquipmentName(), e.getTotalQty(), e.getAvailableQty());
                }
                System.out.println("└────┴──────────────────────────────────────┴──────────┴──────────┘" + Color.RESET);
            }
            else if (c.equals("2")) {
                System.out.print("Tên TB: "); String n = sc.nextLine();
                int q = getIntInput("Số lượng: ");
                System.out.println(equipBiz.create(new Equipment(n, q, q)));
            }
            else if (c.equals("3")) {
                int id = getIntInput("ID thiết bị sửa: ");
                Equipment oldE = equipBiz.getEquipment(id);
                if (oldE == null) { System.out.println(Color.RED + ">>> Không tìm thấy!" + Color.RESET); continue; }

                System.out.print("Tên mới: "); String n = sc.nextLine();
                int q = getIntInput("Tổng số lượng mới: ");
                int a = getIntInput("Số lượng sẵn có: ");
                System.out.println(equipBiz.update(new Equipment(id, n, q, a)));
            }
            else if (c.equals("4")) {
                int id = getIntInput("ID cần XÓA: ");
                System.out.print(Color.YELLOW + "Xác nhận xóa (y/n)? " + Color.RESET);
                if(sc.nextLine().equalsIgnoreCase("y")) System.out.println(equipBiz.delete(id));
            }
        }
    }

    private static void manageServices() {
        while (true) {
            System.out.println(Color.CYAN + "\n╔═════════════════════════════════════════════════╗");
            System.out.println("║                 QUẢN LÝ DỊCH VỤ                 ║");
            System.out.println("╠═════════════════════════════════════════════════╣");
            System.out.println("║  1. Danh sách dịch vụ                           ║");
            System.out.println("║  2. Thêm dịch vụ mới                            ║");
            System.out.println("║  3. Sửa dịch vụ                                 ║");
            System.out.println("║  4. Xóa dịch vụ                                 ║");
            System.out.println("║  0. Quay lại                                    ║");
            System.out.println("╚═════════════════════════════════════════════════╝" + Color.RESET);
            System.out.print(Color.YELLOW + "▶ Chọn: " + Color.RESET);
            String c = sc.nextLine();

            if (c.equals("0")) break;
            else if (c.equals("1")) {
                System.out.println(Color.BLUE + "\n┌────┬──────────────────────────────────────┬────────────────┬──────────┐");
                System.out.printf ("│ %-2s │ %-36s │ %-14s │ %-8s │\n", "ID", "TÊN DỊCH VỤ", "ĐƠN GIÁ (VNĐ)", "ĐƠN VỊ");
                System.out.println("├────┼──────────────────────────────────────┼────────────────┼──────────┤");
                for(Service s: serviceBiz.getList()) {
                    System.out.printf ("│ %-2d │ %-36s │ %-14.0f │ %-20s │\n", s.getServiceId(), s.getServiceName(), s.getUnitPrice(), s.getUnit());
                }
                System.out.println("└────┴──────────────────────────────────────┴────────────────┴──────────┘" + Color.RESET);
            }
            else if (c.equals("2")) {
                System.out.print("Tên DV: "); String n = sc.nextLine();
                double p = getDoubleInput("Giá: ");
                System.out.print("Đơn vị: "); String u = sc.nextLine();
                System.out.println(serviceBiz.create(new Service(n, p, u)));
            }
            else if (c.equals("3")) {
                int id = getIntInput("ID dịch vụ sửa: ");
                Service oldS = serviceBiz.getService(id);
                if (oldS == null) { System.out.println(Color.RED + ">>> Không tìm thấy!" + Color.RESET); continue; }

                System.out.print("Tên mới: "); String n = sc.nextLine();
                double p = getDoubleInput("Giá mới: ");
                System.out.print("Đơn vị mới: "); String u = sc.nextLine();
                System.out.println(serviceBiz.update(new Service(id, n, p, u)));
            }
            else if (c.equals("4")) {
                int id = getIntInput("ID cần XÓA: ");
                System.out.print(Color.YELLOW + "Xác nhận xóa (y/n)? " + Color.RESET);
                if(sc.nextLine().equalsIgnoreCase("y")) System.out.println(serviceBiz.delete(id));
            }
        }
    }

    private static void manageBookings() {
        while (true) {
            System.out.println(Color.CYAN + "\n╔═════════════════════════════════════════════════╗");
            System.out.println("║           DUYỆT & PHÂN CÔNG ĐẶT PHÒNG           ║");
            System.out.println("╠═════════════════════════════════════════════════╣");
            System.out.println("║  1. Xem danh sách yêu cầu đang chờ (PENDING)    ║");
            System.out.println("║  2. Duyệt / Từ chối yêu cầu                     ║");
            System.out.println("║  3. Phân công Support Staff (cho đơn Approved)  ║");
            System.out.println("║  0. Quay lại                                    ║");
            System.out.println("╚═════════════════════════════════════════════════╝" + Color.RESET);
            System.out.print(Color.YELLOW + "▶ Chọn: " + Color.RESET);
            String c = sc.nextLine();

            if (c.equals("0")) break;
            else if (c.equals("1")) {
                List<Booking> list = bookingBiz.getPendingList();
                if (list.isEmpty()) {
                    System.out.println(Color.GREEN + ">>> Không có đơn đặt phòng nào đang chờ." + Color.RESET);
                } else {
                    System.out.println(Color.BLUE + "\n┌────────┬────────┬────────┬─────────────────────┬─────────────────────┬────────────┐");
                    System.out.printf ("│ %-6s │ %-6s │ %-6s │ %-19s │ %-19s │ %-10s │\n", "MÃ ĐƠN", "MÃ NV", "PHÒNG", "BẮT ĐẦU", "KẾT THÚC", "TRẠNG THÁI");
                    System.out.println("├────────┼────────┼────────┼─────────────────────┼─────────────────────┼────────────┤");
                    for (Booking b : list) {
                        System.out.printf ("│ %-6d │ %-6d │ %-6d │ %-19s │ %-19s │ %-10s │\n", b.getBookingId(), b.getEmployeeId(), b.getRoomId(), b.getStartTime(), b.getEndTime(), b.getStatus().toUpperCase());
                    }
                    System.out.println("└────────┴────────┴────────┴─────────────────────┴─────────────────────┴────────────┘" + Color.RESET);
                }
            }
            else if (c.equals("2")) {
                int bid = getIntInput("Nhập Mã Đơn (Booking ID) cần xử lý: ");
                System.out.print(Color.YELLOW + "Bạn muốn Duyệt (A) hay Từ chối (R)? (A/R): " + Color.RESET);
                String action = sc.nextLine();
                if (action.equalsIgnoreCase("A")) System.out.println(bookingBiz.approveBooking(bid));
                else if (action.equalsIgnoreCase("R")) System.out.println(bookingBiz.rejectBooking(bid));
                else System.out.println(Color.RED + ">>> Nhập sai thao tác!" + Color.RESET);
            }
            else if (c.equals("3")) {
                int bid = getIntInput("Nhập Mã Đơn (Booking ID) ĐÃ DUYỆT cần phân công: ");
                System.out.println(Color.BLUE + "\n--- DANH SÁCH NHÂN VIÊN SUPPORT ---" + Color.RESET);
                List<User> staffs = userBiz.getSupportStaffList();
                if (staffs.isEmpty()) { System.out.println(Color.RED + ">>> Chưa có nhân viên Support nào!" + Color.RESET); continue; }
                for (User s : staffs) System.out.println("- [" + s.getUserId() + "] " + s.getFullName());

                int sid = getIntInput("Nhập ID Nhân viên để gán: ");
                System.out.println(bookingBiz.assignStaff(bid, sid));
            }
        }
    }

    private static void showUserMenu() {
        while (currentUser != null) {
            System.out.println(Color.CYAN + "\n╔═════════════════════════════════════════════════╗");
            System.out.println("║               MENU NGƯỜI DÙNG                   ║");
            System.out.println("╠═════════════════════════════════════════════════╣");
            System.out.println("║  1. Xem & Sửa hồ sơ cá nhân                     ║");
            System.out.println("║  2. Yêu cầu Đặt phòng họp                       ║");
            System.out.println("║  0. Đăng xuất                                   ║");
            System.out.println("╚═════════════════════════════════════════════════╝" + Color.RESET);
            System.out.print(Color.YELLOW + "▶ Chọn: " + Color.RESET);

            String c = sc.nextLine();
            if (c.equals("1")) handleProfile();
            else if (c.equals("2")) handleBooking();
            else if (c.equals("0")) { currentUser = null; System.out.println(Color.GREEN + ">>> Đã đăng xuất!" + Color.RESET); }
            else System.out.println(Color.RED + ">>> Lựa chọn sai!" + Color.RESET);
        }
    }

    private static void handleProfile() {
        System.out.println(Color.BLUE + "\n--- THÔNG TIN CÁ NHÂN ---" + Color.RESET);
        System.out.println("Vai trò: " + currentUser.getRole().toUpperCase());
        System.out.println("Họ tên: " + currentUser.getFullName());
        System.out.println("Email: " + currentUser.getEmail());

        System.out.print(Color.YELLOW + "Bạn có muốn đổi Tên và Mật khẩu? (y/n): " + Color.RESET);
        if (sc.nextLine().equalsIgnoreCase("y")) {
            System.out.print("Tên mới: "); String n = sc.nextLine();
            System.out.print("Pass mới (>= 6 ký tự): "); String p = sc.nextLine();
            System.out.println(userBiz.updateProfile(currentUser, n, p));
        }
    }

    private static void handleBooking() {
        System.out.println(Color.CYAN + "\n╔═════════════════════════════════════════════════╗");
        System.out.println("║             TẠO ĐƠN ĐẶT PHÒNG MỚI               ║");
        System.out.println("╚═════════════════════════════════════════════════╝" + Color.RESET);

        System.out.println(Color.BLUE + "DANH SÁCH PHÒNG" + Color.RESET);
        printRoomTable(roomBiz.getList());

        int rid = getIntInput(Color.YELLOW + "▶ Nhập ID phòng muốn đặt: " + Color.RESET);
        int count = getIntInput("▶ Số người tham gia: ");
        System.out.print("▶ Thời gian bắt đầu (YYYY-MM-DD HH:mm): "); String start = sc.nextLine();
        System.out.print("▶ Thời gian kết thúc (YYYY-MM-DD HH:mm): "); String end = sc.nextLine();

        System.out.println(bookingBiz.createBooking(currentUser.getUserId(), rid, start, end, count));
    }

    // =========================================================================
    // =               HÀM TIỆN ÍCH DÙNG CHUNG ĐỂ VẼ BẢNG                      =
    // =========================================================================

    private static void printRoomTable(List<Room> rooms) {
        // [MỚI] - Đã thêm cột TRẠNG THÁI để check xem phòng có đang được dùng không
        System.out.println(Color.BLUE + "┌────┬────────────────────────────┬──────────┬──────────┬────────────────┬────────────┐");
        System.out.printf ("│ %-2s │ %-26s │ %-8s │ %-8s │ %-14s │ %-10s │\n", "ID", "TÊN PHÒNG", "LOẠI", "SỨC CHỨA", "GIÁ/GIỜ(VNĐ)", "TRẠNG THÁI");
        System.out.println("├────┼────────────────────────────┼──────────┼──────────┼────────────────┼────────────┤");
        for (Room r : rooms) {
            String status = bookingBiz.getRoomStatus(r.getRoomId()); // Gọi thuật toán check giờ
            System.out.printf ("│ %-2d │ %-26s │ %-8s │ %-8d │ %-14.0f │ %-10s │\n", r.getRoomId(), r.getRoomName(), r.getRoomType(), r.getCapacity(), r.getPricePerHour(), status);
        }
        System.out.println("└────┴────────────────────────────┴──────────┴──────────┴────────────────┴────────────┘" + Color.RESET);
    }
}