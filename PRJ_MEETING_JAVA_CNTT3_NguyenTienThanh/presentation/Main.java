package PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.presentation;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.business.*;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.dao.UserDAO;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.entity.*;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.utils.Color;
import java.util.List; import java.util.Scanner;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static UserBusiness userBiz = new UserBusiness();
    private static RoomBusiness roomBiz = new RoomBusiness();
    private static EquipmentBusiness equipBiz = new EquipmentBusiness();
    private static ServiceBusiness serviceBiz = new ServiceBusiness();
    private static BookingBusiness bookingBiz = new BookingBusiness();
    private static User currentUser = null;

    private static int getIntInput(String prompt) {
        while (true) { System.out.print(prompt); try { return Integer.parseInt(sc.nextLine()); } catch (Exception ex) { System.out.println(Color.RED + ">>> Chỉ nhập số nguyên!" + Color.RESET); } }
    }
    private static double getDoubleInput(String prompt) {
        while (true) { System.out.print(prompt); try { return Double.parseDouble(sc.nextLine()); } catch (Exception ex) { System.out.println(Color.RED + ">>> Chỉ nhập số hợp lệ!" + Color.RESET); } }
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
            System.out.print(Color.YELLOW + "▶ Chọn: " + Color.RESET);

            String c = sc.nextLine();
            if (c.equals("1")) handleLogin(); else if (c.equals("2")) handleRegister(); else if (c.equals("3")) handleForgot();
            else if (c.equals("0")) { System.out.println(Color.GREEN + ">>> Tạm biệt!" + Color.RESET); System.exit(0); }
        }
    }

    private static void handleLogin() {
        System.out.print("User: "); String un = sc.nextLine(); System.out.print("Pass: "); String pw = sc.nextLine();
        currentUser = userBiz.login(un, pw);
        if (currentUser != null) {
            System.out.println(Color.GREEN + ">>> Đăng nhập thành công! Xin chào " + currentUser.getFullName() + Color.RESET);
            if (currentUser.getRole().equals("admin")) showAdminMenu(); else showUserMenu();
        } else System.out.println(Color.RED + ">>> Sai thông tin!" + Color.RESET);
    }

    private static void handleRegister() {
        System.out.println(Color.CYAN + "\n--- ĐĂNG KÝ TÀI KHOẢN ---" + Color.RESET);
        System.out.print("User: "); String un = sc.nextLine(); System.out.print("Pass: "); String pw = sc.nextLine();
        System.out.print("Tên: "); String fn = sc.nextLine(); System.out.print("Email: "); String em = sc.nextLine();
        System.out.print(Color.YELLOW + "Quyền (1. Nhân viên | 2. Khách): " + Color.RESET); String r = sc.nextLine().equals("2") ? "customer" : "employee";
        if (userBiz.register(new User(un, pw, fn, r, em))) System.out.println(Color.GREEN + ">>> Đăng ký thành công!" + Color.RESET);
    }

    private static void handleForgot() {
        System.out.print("Nhập Username: "); String un = sc.nextLine(); String otp = userBiz.generateOTP(un);
        if (otp == null) { System.out.println(Color.RED + ">>> User không tồn tại!" + Color.RESET); return; }
        System.out.println(Color.BLUE + "[HỆ THỐNG EMAIL] OTP là: " + otp + Color.RESET);
        System.out.print(Color.YELLOW + "▶ Nhập OTP: " + Color.RESET);
        if (!sc.nextLine().equals(otp)) { System.out.println(Color.RED + ">>> Sai OTP!" + Color.RESET); return; }
        System.out.print("Pass MỚI (>= 6 ký tự): "); String np = sc.nextLine();
        System.out.print("Xác nhận: ");
        if (!sc.nextLine().equals(np)) { System.out.println(Color.RED + ">>> Không khớp!" + Color.RESET); return; }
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
            System.out.print(Color.YELLOW + "▶ Chọn: " + Color.RESET);
            String c = sc.nextLine();
            if (c.equals("1")) manageUsers(); else if (c.equals("2")) manageRooms(); else if (c.equals("3")) manageEquips();
            else if (c.equals("4")) manageServices(); else if (c.equals("5")) manageBookings();
            else if (c.equals("0")) currentUser = null;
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
            System.out.print(Color.YELLOW + "▶ Chọn: " + Color.RESET); String c = sc.nextLine();

            if (c.equals("0")) break;
            else if (c.equals("1")) {
                int page = 1, size = 5;
                while(true) {
                    int max = (int) Math.ceil((double)userBiz.getTotal()/size); if(max==0) max=1;
                    System.out.println(Color.BLUE + "\n┌────────────┬───────────────────────────┬────────────────────────────────┬────────────────────────────────┐");
                    System.out.printf ("│ %-10s │ %-25s │ %-30s │ %-30s │\n", "VAI TRÒ", "TÊN ĐĂNG NHẬP", "HỌ VÀ TÊN", "EMAIL");
                    System.out.println("├────────────┼───────────────────────────┼────────────────────────────────┼────────────────────────────────┤");
                    for (User u : userBiz.getPaginatedList(page, size)) System.out.printf ("│ %-10s │ %-25s │ %-30s │ %-30s │\n", u.getRole().toUpperCase(), u.getUsername(), u.getFullName(), u.getEmail());
                    System.out.println("└────────────┴───────────────────────────┴────────────────────────────────┴────────────────────────────────┘" + Color.RESET);

                    // [SỬA]: Dùng phím 1, 2, 0
                    System.out.print(Color.YELLOW + "Trang " + page + "/" + max + " | [1] Trang sau | [2] Trang trước | [0] Quay lại: " + Color.RESET);
                    String cmd = sc.nextLine();
                    if(cmd.equals("1") && page < max) page++; else if(cmd.equals("2") && page > 1) page--; else if(cmd.equals("0")) break;
                }
            } else if (c.equals("2")) {
                System.out.print("User: "); String un = sc.nextLine(); System.out.print("Pass: "); String pw = sc.nextLine();
                System.out.print("Tên: "); String fn = sc.nextLine(); System.out.print("Email: "); String em = sc.nextLine();
                System.out.print("Phone (10 số): "); String ph = sc.nextLine(); System.out.print("Phòng ban: "); String de = sc.nextLine();
                System.out.println(userBiz.registerByAdmin(new User(un, pw, fn, "support", em), ph, de));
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
            System.out.println("║  5. Xem lịch sử tất cả đặt phòng                ║");
            System.out.println("║  0. Quay lại                                    ║");
            System.out.println("╚═════════════════════════════════════════════════╝" + Color.RESET);
            System.out.print(Color.YELLOW + "▶ Chọn: " + Color.RESET); String c = sc.nextLine();

            if (c.equals("0")) break;
            else if (c.equals("1")) {
                int page = 1, size = 5;
                while(true) {
                    int max = (int) Math.ceil((double)roomBiz.getTotal()/size); if(max==0) max=1;
                    printRoomTable(roomBiz.getPaginatedList(page, size));
                    // [SỬA]: Dùng phím 1, 2, 0
                    System.out.print(Color.YELLOW + "Trang " + page + "/" + max + " | [1] Trang sau | [2] Trang trước | [0] Quay lại: " + Color.RESET);
                    String cmd = sc.nextLine(); if(cmd.equals("1") && page<max) page++; else if(cmd.equals("2") && page>1) page--; else if(cmd.equals("0")) break;
                }
            }
            else if (c.equals("2")) {
                System.out.print("Tên: "); String n = sc.nextLine(); System.out.print("Loại: "); String t = sc.nextLine();
                System.out.println(roomBiz.create(new Room(n, t, getDoubleInput("Giá/h: "), getIntInput("Sức chứa: "), sc.nextLine(), sc.nextLine())));
            }
            else if (c.equals("3")) {
                int id = getIntInput("ID phòng sửa: "); Room old = roomBiz.getRoom(id);
                if (old!=null) { System.out.print("Tên mới: "); System.out.println(roomBiz.update(new Room(id, sc.nextLine(), sc.nextLine(), getDoubleInput("Giá/h: "), getIntInput("Sức chứa: "), sc.nextLine(), sc.nextLine()))); }
            }
            else if (c.equals("4")) { if(sc.nextLine().equalsIgnoreCase("y")) System.out.println(roomBiz.delete(getIntInput("ID cần XÓA: "))); }
            else if (c.equals("5")) {
                int page = 1, size = 5;
                while(true) {
                    int max = (int) Math.ceil((double)bookingBiz.getTotalHistory()/size); if(max==0) max=1;
                    System.out.println(Color.BLUE + "\n--- LỊCH SỬ TẤT CẢ ĐẶT PHÒNG ---" + Color.RESET);
                    printBookingTable(bookingBiz.getHistory(page, size));
                    // [SỬA]: Dùng phím 1, 2, 0
                    System.out.print(Color.YELLOW + "Trang " + page + "/" + max + " | [1] Trang sau | [2] Trang trước | [0] Quay lại: " + Color.RESET);
                    String cmd = sc.nextLine(); if(cmd.equals("1") && page<max) page++; else if(cmd.equals("2") && page>1) page--; else if(cmd.equals("0")) break;
                }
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
            System.out.print(Color.YELLOW + "▶ Chọn: " + Color.RESET); String c = sc.nextLine();
            if (c.equals("0")) break;
            else if (c.equals("1")) {
                int page = 1, size = 5;
                while(true) {
                    int max = (int) Math.ceil((double)equipBiz.getTotal()/size); if(max==0) max=1;
                    System.out.println(Color.BLUE + "\n┌────┬──────────────────────────────────────┬──────────┬──────────┐");
                    System.out.printf ("│ %-2s │ %-36s │ %-8s │ %-8s │\n", "ID", "TÊN THIẾT BỊ", "TỔNG SỐ", "SẴN SÀNG");
                    System.out.println("├────┼──────────────────────────────────────┼──────────┼──────────┤");
                    for(Equipment e: equipBiz.getPaginatedList(page, size)) System.out.printf ("│ %-2d │ %-36s │ %-8d │ %-8d │\n", e.getEquipmentId(), e.getEquipmentName(), e.getTotalQty(), e.getAvailableQty());
                    System.out.println("└────┴──────────────────────────────────────┴──────────┴──────────┘" + Color.RESET);
                    // [SỬA]: Dùng phím 1, 2, 0
                    System.out.print(Color.YELLOW + "Trang " + page + "/" + max + " | [1] Trang sau | [2] Trang trước | [0] Quay lại: " + Color.RESET);
                    String cmd = sc.nextLine(); if(cmd.equals("1") && page<max) page++; else if(cmd.equals("2") && page>1) page--; else if(cmd.equals("0")) break;
                }
            }
            else if (c.equals("2")) {
                System.out.print("Tên TB: "); String n = sc.nextLine();
                System.out.println(equipBiz.create(new Equipment(n, getIntInput("Số lượng: "), getIntInput("Số lượng: "))));
            }
            // Các chức năng Sửa / Xóa giữ nguyên (đã rút gọn hiển thị)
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
            System.out.print(Color.YELLOW + "▶ Chọn: " + Color.RESET); String c = sc.nextLine();
            if (c.equals("0")) break;
            else if (c.equals("1")) {
                int page = 1, size = 5;
                while(true) {
                    int max = (int) Math.ceil((double)serviceBiz.getTotal()/size); if(max==0) max=1;
                    System.out.println(Color.BLUE + "\n┌────┬────────────────────────────────────────────┬────────────────┐");
                    System.out.printf ("│ %-2s │ %-42s │ %-14s │\n", "ID", "TÊN DỊCH VỤ", "ĐƠN GIÁ (VNĐ)");
                    System.out.println("├────┼────────────────────────────────────────────┼────────────────┤");
                    for(Service s: serviceBiz.getPaginatedList(page, size)) System.out.printf ("│ %-2d │ %-42s │ %-14.0f │\n", s.getServiceId(), s.getServiceName(), s.getUnitPrice());
                    System.out.println("└────┴────────────────────────────────────────────┴────────────────┘" + Color.RESET);
                    // [SỬA]: Dùng phím 1, 2, 0
                    System.out.print(Color.YELLOW + "Trang " + page + "/" + max + " | [1] Trang sau | [2] Trang trước | [0] Quay lại: " + Color.RESET);
                    String cmd = sc.nextLine(); if(cmd.equals("1") && page<max) page++; else if(cmd.equals("2") && page>1) page--; else if(cmd.equals("0")) break;
                }
            }
        }
    }

    private static void manageBookings() {
        while (true) {
            System.out.println(Color.CYAN + "\n╔═════════════════════════════════════════════════╗");
            System.out.println("║           DUYỆT & PHÂN CÔNG ĐẶT PHÒNG           ║");
            System.out.println("╠═════════════════════════════════════════════════╣");
            System.out.println("║  1. Xem danh sách yêu cầu đang chờ              ║");
            System.out.println("║  2. Duyệt / Từ chối yêu cầu                     ║");
            System.out.println("║  3. Phân công Support Staff                     ║");
            System.out.println("║  4. Đánh dấu phòng đã dùng xong                 ║");
            System.out.println("║  0. Quay lại                                    ║");
            System.out.println("╚═════════════════════════════════════════════════╝" + Color.RESET);
            System.out.print(Color.YELLOW + "▶ Chọn: " + Color.RESET); String c = sc.nextLine();

            if (c.equals("0")) break;
            else if (c.equals("1")) {
                int page = 1, size = 5;
                while(true) {
                    int max = (int) Math.ceil((double)bookingBiz.getTotalPending()/size); if(max==0) max=1;
                    System.out.println(Color.BLUE + "\n--- YÊU CẦU ĐANG CHỜ DUYỆT ---" + Color.RESET);
                    printBookingTable(bookingBiz.getPaginatedPending(page, size));
                    // [SỬA]: Dùng phím 1, 2, 0
                    System.out.print(Color.YELLOW + "Trang " + page + "/" + max + " | [1] Trang sau | [2] Trang trước | [0] Quay lại: " + Color.RESET);
                    String cmd = sc.nextLine(); if(cmd.equals("1") && page<max) page++; else if(cmd.equals("2") && page>1) page--; else if(cmd.equals("0")) break;
                }
            }
            else if (c.equals("2")) {
                int bid = getIntInput("Mã Đơn cần xử lý: "); System.out.print("Duyệt (A) hay Từ chối (R)?: ");
                String a = sc.nextLine(); if (a.equalsIgnoreCase("A")) System.out.println(bookingBiz.approveBooking(bid)); else if (a.equalsIgnoreCase("R")) System.out.println(bookingBiz.rejectBooking(bid));
            }
            else if (c.equals("3")) { System.out.println(bookingBiz.assignStaff(getIntInput("Mã Đơn ĐÃ DUYỆT: "), getIntInput("ID Nhân viên: "))); }
            else if (c.equals("4")) { System.out.println(bookingBiz.completeBooking(getIntInput("Mã Đơn đã họp xong: "))); }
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
            System.out.print(Color.YELLOW + "▶ Chọn: " + Color.RESET); String c = sc.nextLine();
            if (c.equals("1")) handleProfile(); else if (c.equals("2")) handleBooking(); else if (c.equals("0")) currentUser = null;
        }
    }

    private static void handleProfile() {
        System.out.println(Color.BLUE + "\n--- THÔNG TIN CÁ NHÂN ---" + Color.RESET);
        System.out.println("Vai trò: " + currentUser.getRole().toUpperCase());
        System.out.println("Họ tên: " + currentUser.getFullName());
        System.out.println("Email: " + currentUser.getEmail());
    }

    private static void handleBooking() {
        System.out.println(Color.CYAN + "\n╔═════════════════════════════════════════════════╗");
        System.out.println("║             TẠO ĐƠN ĐẶT PHÒNG MỚI               ║");
        System.out.println("╚═════════════════════════════════════════════════╝" + Color.RESET);

        int page = 1, size = 5, rid = -1;
        while (true) {
            int max = (int) Math.ceil((double) roomBiz.getTotal() / size); if (max == 0) max = 1;
            printRoomTable(roomBiz.getPaginatedList(page, size));

            // [SỬA]: Dùng phím 1, 2, 0 cho cả giao diện Đặt phòng
            System.out.print(Color.YELLOW + "▶ Nhập ID phòng muốn đặt (Hoặc gõ [1] Trang sau, [2] Trang trước, [0] Hủy): " + Color.RESET);
            String cmd = sc.nextLine();
            if (cmd.equals("1") && page < max) page++;
            else if (cmd.equals("2") && page > 1) page--;
            else if (cmd.equals("0")) return;
            else {
                try {
                    rid = Integer.parseInt(cmd);
                    break; // Đã nhận ID phòng hợp lệ, thoát vòng lặp phân trang
                } catch (Exception e) {
                    System.out.println(Color.RED + ">>> Lỗi: Nhập sai cú pháp!" + Color.RESET);
                }
            }
        }

        int count = getIntInput("▶ Số người tham gia: ");
        System.out.print("▶ Thời gian bắt đầu (YYYY-MM-DD HH:mm): "); String start = sc.nextLine();
        System.out.print("▶ Thời gian kết thúc (YYYY-MM-DD HH:mm): "); String end = sc.nextLine();
        System.out.println(bookingBiz.createBooking(currentUser.getUserId(), rid, start, end, count));
    }

    private static void printRoomTable(List<Room> rooms) {
        System.out.println(Color.BLUE + "┌────┬────────────────────────────┬──────────┬──────────┬────────────────┬──────────────┐");
        System.out.printf ("│ %-2s │ %-26s │ %-8s │ %-8s │ %-14s │ %-12s │\n", "ID", "TÊN PHÒNG", "LOẠI", "SỨC CHỨA", "GIÁ/GIỜ(VNĐ)", "TRẠNG THÁI");
        System.out.println("├────┼────────────────────────────┼──────────┼──────────┼────────────────┼──────────────┤");
        for (Room r : rooms) System.out.printf ("│ %-2d │ %-26s │ %-8s │ %-8d │ %-14.0f │ %-12s │\n", r.getRoomId(), r.getRoomName(), r.getRoomType(), r.getCapacity(), r.getPricePerHour(), bookingBiz.getRoomStatus(r.getRoomId()));
        System.out.println("└────┴────────────────────────────┴──────────┴──────────┴────────────────┴──────────────┘" + Color.RESET);
    }

    private static void printBookingTable(List<Booking> list) {
        if(list.isEmpty()) { System.out.println(Color.RED + "Không có dữ liệu." + Color.RESET); return; }
        System.out.println(Color.BLUE + "┌────────┬────────┬────────┬─────────────────────┬─────────────────────┬────────────┐");
        System.out.printf ("│ %-6s │ %-6s │ %-6s │ %-19s │ %-19s │ %-10s │\n", "MÃ ĐƠN", "MÃ NV", "PHÒNG", "BẮT ĐẦU", "KẾT THÚC", "TRẠNG THÁI");
        System.out.println("├────────┼────────┼────────┼─────────────────────┼─────────────────────┼────────────┤");
        for (Booking b : list) System.out.printf ("│ %-6d │ %-6d │ %-6d │ %-19s │ %-19s │ %-10s │\n", b.getBookingId(), b.getEmployeeId(), b.getRoomId(), b.getStartTime(), b.getEndTime(), b.getStatus().toUpperCase());
        System.out.println("└────────┴────────┴────────┴─────────────────────┴─────────────────────┴────────────┘" + Color.RESET);
    }
}