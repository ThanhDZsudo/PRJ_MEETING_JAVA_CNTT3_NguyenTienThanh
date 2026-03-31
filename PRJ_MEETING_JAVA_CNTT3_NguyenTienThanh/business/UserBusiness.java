package PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.business;

import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.dao.UserDAO;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.entity.User;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.utils.Color;
import java.util.Random;
import java.util.regex.Pattern;

public class UserBusiness {
    private UserDAO userDAO = new UserDAO();

    // Regex Validate định dạng
    private static final String EMAIL_PATTERN = "^[A-Za-z0-9+_.-]+@(.+)$";
    private static final String PHONE_PATTERN = "^[0-9]{10}$";

    public User login(String username, String password) {
        if (username.equals("admin") && password.equals("123456")) {
            return new User(0, "admin", "admin", "Admin System", "admin@hethong.com");
        }
        return userDAO.checkLogin(username, password);
    }

    public String updateProfile(User user, String newName, String newPass) {
        if (newName.trim().isEmpty()) return Color.RED + ">>> Lỗi: Tên không được để trống!" + Color.RESET;
        if (newPass.trim().length() < 6) return Color.RED + ">>> Lỗi: Pass >= 6 ký tự!" + Color.RESET;

        user.setFullName(newName); user.setPasswordHash(newPass);
        if (userDAO.updateProfile(user, newPass)) return Color.GREEN + ">>> Cập nhật thành công!" + Color.RESET;
        return Color.RED + ">>> Lỗi cập nhật!" + Color.RESET;
    }

    // OTP Logic
    public String generateOTP(String username) {
        if (userDAO.findByUsername(username) == null) return null;
        return String.valueOf(100000 + new Random().nextInt(900000));
    }

    public String changePasswordAfterOTP(String username, String newPass) {
        if (newPass.trim().length() < 6) return Color.RED + ">>> Lỗi: Pass >= 6 ký tự!" + Color.RESET;
        User u = userDAO.findByUsername(username);
        if (u != null && userDAO.updateProfile(u, newPass)) return Color.GREEN + ">>> Đổi pass thành công!" + Color.RESET;
        return Color.RED + ">>> Lỗi hệ thống!" + Color.RESET;
    }

    // Đăng ký thường
    public boolean register(User newUser) {
        if (newUser.getRole().equalsIgnoreCase("admin")) return false;
        return userDAO.register(newUser);
    }

    // Admin Đăng ký (Có Validate)
    public String registerByAdmin(User newUser, String phone, String dept) {
        if (!Pattern.matches(EMAIL_PATTERN, newUser.getEmail())) return Color.RED + ">>> Lỗi: Sai định dạng Email!" + Color.RESET;
        if (!Pattern.matches(PHONE_PATTERN, phone)) return Color.RED + ">>> Lỗi: SĐT phải đúng 10 số!" + Color.RESET;
        if (newUser.getUsername().isEmpty()) return Color.RED + ">>> Lỗi: Username trống!" + Color.RESET;

        if (userDAO.addUserByAdmin(newUser, phone, dept)) return Color.GREEN + ">>> Tạo tài khoản thành công!" + Color.RESET;
        return Color.RED + ">>> Lỗi: Tài khoản/Email đã tồn tại!" + Color.RESET;
    }

    // Lấy danh sách nhân viên Support
    public java.util.List<User> getSupportStaffList() {
        return userDAO.getSupportStaffs();
    }
}