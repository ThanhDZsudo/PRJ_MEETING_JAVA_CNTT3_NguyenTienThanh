package PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.utils;

// Chứa các mã màu ANSI để làm đẹp giao diện Console
public class Color {
    public static final String RESET = "\033[0m";      // Xóa màu, trở về mặc định
    public static final String RED = "\033[0;31m";     // Màu đỏ cho lỗi/cảnh báo
    public static final String GREEN = "\033[0;32m";   // Màu xanh lá cho thành công
    public static final String YELLOW = "\033[0;33m";  // Màu vàng cho nhập liệu/câu hỏi
    public static final String BLUE = "\033[0;34m";    // Màu xanh dương cho tiêu đề
    public static final String CYAN = "\033[0;36m";    // Màu xanh lơ cho viền/menu
}