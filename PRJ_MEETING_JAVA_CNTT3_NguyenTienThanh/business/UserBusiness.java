package PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.business;

import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.dao.UserDAO;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.entity.User;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.utils.Color;
import java.util.List;
import java.util.Random;
import java.util.regex.Pattern;

public class UserBusiness {
    private UserDAO userDAO = new UserDAO();

    // Regex Validate định dạng
    private static final String EMAIL_PATTERN = "^[A-Za-z0-9+_.-]+@(.+)$";
    private static final String PHONE_PATTERN = "^[0-9]{10}$";

    // ====================================================================
    // LỚP KHÓA 1: FIX CỨNG TÀI KHOẢN ADMIN DUY NHẤT
    // ====================================================================
    public User login(String username, String password) {
        // Nếu là admin thì trả về luôn đối tượng giả lập, không chọc xuống CSDL
        if (username.equals("admin") && password.equals("123456")) {
            return new User(0, "admin", "admin", "Quản trị viên Hệ thống", "admin@hethong.com");
        }
        return userDAO.checkLogin(username, password);
    }

    // ====================================================================
    // LỚP KHÓA 2: CHẶN ADMIN ĐỔI THÔNG TIN VÀ OTP
    // ====================================================================
    public String updateProfile(User user, String newName, String newPass) {
        if (user.getRole().equals("admin")) return Color.RED + ">>> Lỗi: Tài khoản Admin fix cứng không được phép đổi thông tin!" + Color.RESET;

        if (newName.trim().isEmpty()) return Color.RED + ">>> Lỗi: Tên không được để trống!" + Color.RESET;
        if (newPass.trim().length() < 6) return Color.RED + ">>> Lỗi: Pass >= 6 ký tự!" + Color.RESET;

        user.setFullName(newName); user.setPasswordHash(newPass);
        if (userDAO.updateProfile(user, newPass)) return Color.GREEN + ">>> Cập nhật thành công!" + Color.RESET;
        return Color.RED + ">>> Lỗi cập nhật!" + Color.RESET;
    }

    public String generateOTP(String username) {
        if (username.equals("admin")) return null; // Không cấp OTP cho Admin
        if (userDAO.findByUsername(username) == null) return null;
        return String.valueOf(100000 + new Random().nextInt(900000));
    }

    public String changePasswordAfterOTP(String username, String newPass) {
        if (username.equals("admin")) return Color.RED + ">>> Lỗi: Không thể đổi mật khẩu Admin!" + Color.RESET;
        if (newPass.trim().length() < 6) return Color.RED + ">>> Lỗi: Pass >= 6 ký tự!" + Color.RESET;
        User u = userDAO.findByUsername(username);
        if (u != null && userDAO.updateProfile(u, newPass)) return Color.GREEN + ">>> Đổi pass thành công!" + Color.RESET;
        return Color.RED + ">>> Lỗi hệ thống!" + Color.RESET;
    }

    // ====================================================================
    // LỚP KHÓA 3: TUYỆT ĐỐI KHÔNG CHO TẠO ROLE "ADMIN"
    // ====================================================================
    public boolean register(User newUser) {
        if (newUser.getRole().equalsIgnoreCase("admin")) return false;
        return userDAO.register(newUser);
    }

    public String registerByAdmin(User newUser, String phone, String dept) {
        if (newUser.getRole().equalsIgnoreCase("admin")) {
            return Color.RED + ">>> Lỗi Bảo Mật: Chỉ có 1 Admin duy nhất (Fix cứng), không được cấp thêm tài khoản Admin!" + Color.RESET;
        }

        // Validate dữ liệu
        if (!Pattern.matches(EMAIL_PATTERN, newUser.getEmail())) return Color.RED + ">>> Lỗi: Sai định dạng Email!" + Color.RESET;
        if (!Pattern.matches(PHONE_PATTERN, phone)) return Color.RED + ">>> Lỗi: SĐT phải đúng 10 số!" + Color.RESET;
        if (newUser.getUsername().isEmpty()) return Color.RED + ">>> Lỗi: Username trống!" + Color.RESET;

        if (userDAO.addUserByAdmin(newUser, phone, dept)) return Color.GREEN + ">>> Tạo tài khoản Support Staff thành công!" + Color.RESET;
        return Color.RED + ">>> Lỗi: Tài khoản hoặc Email đã tồn tại!" + Color.RESET;
    }

    // ====================================================================
    // CÁC HÀM LẤY DANH SÁCH VÀ PHÂN TRANG
    // ====================================================================
    public List<User> getSupportStaffList() {
        return userDAO.getSupportStaffs();
    }

    public List<User> getPaginatedList(int page, int size) {
        return userDAO.getPaginatedUsers(size, (page - 1) * size);
    }

    public int getTotal() {
        return userDAO.getTotalUsers();
    }
}