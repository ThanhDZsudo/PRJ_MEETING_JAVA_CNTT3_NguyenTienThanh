package PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.business;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.dao.BookingDAO;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.dao.RoomDAO;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.entity.Booking;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.entity.Room;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.utils.Color;
import java.time.LocalDateTime; import java.time.format.DateTimeFormatter; import java.time.format.DateTimeParseException; import java.util.List;

public class BookingBusiness {
    private BookingDAO dao = new BookingDAO();
    private RoomDAO roomDao = new RoomDAO();

    public String getRoomStatus(int roomId) {
        List<Booking> approvedList = dao.getApprovedBookings();
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        String currentStatus = "Trống";
        for (Booking b : approvedList) {
            if (b.getRoomId() == roomId) {
                try {
                    LocalDateTime start = LocalDateTime.parse(b.getStartTime(), formatter);
                    LocalDateTime end = LocalDateTime.parse(b.getEndTime(), formatter);
                    if (now.isAfter(start) && now.isBefore(end)) return "Đang sử dụng";
                    else if (now.isBefore(start)) currentStatus = "Đã được đặt";
                } catch (DateTimeParseException ignored) {}
            }
        }
        return currentStatus;
    }

    public String createBooking(int empId, int roomId, String start, String end, int count) {
        if (count <= 0) return Color.RED + ">>> Lỗi: Số người tham gia phải > 0!" + Color.RESET;
        if (start.trim().isEmpty() || end.trim().isEmpty()) return Color.RED + ">>> Lỗi: Không để trống thời gian!" + Color.RESET;

        Room room = roomDao.getRoomById(roomId);
        if (room == null) return Color.RED + ">>> Lỗi: Phòng họp không tồn tại!" + Color.RESET;
        if (count > room.getCapacity()) return Color.RED + ">>> Lỗi: Vượt quá sức chứa " + room.getCapacity() + " người!" + Color.RESET;

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        try {
            LocalDateTime startTime = LocalDateTime.parse(start, formatter);
            LocalDateTime endTime = LocalDateTime.parse(end, formatter);
            if (startTime.isBefore(LocalDateTime.now())) return Color.RED + ">>> Lỗi: Không được đặt trong quá khứ!" + Color.RESET;
            if (!endTime.isAfter(startTime)) return Color.RED + ">>> Lỗi: Kết thúc phải SAU bắt đầu!" + Color.RESET;
        } catch (DateTimeParseException ex) { return Color.RED + ">>> Sai định dạng thời gian!" + Color.RESET; }

        if (dao.createBooking(empId, roomId, start, end, count)) return Color.GREEN + ">>> Gửi yêu cầu thành công (PENDING)!" + Color.RESET;
        return Color.RED + ">>> Lỗi CSDL!" + Color.RESET;
    }

    public String approveBooking(int bookingId) {
        Booking b = dao.getBookingById(bookingId);
        if (b == null) return Color.RED + ">>> Lỗi: Không tìm thấy ID!" + Color.RESET;
        if (!b.getStatus().equals("pending")) return Color.RED + ">>> Lỗi: Chỉ duyệt đơn PENDING!" + Color.RESET;
        if (dao.checkConflict(b.getRoomId(), b.getStartTime(), b.getEndTime())) {
            dao.updateStatus(bookingId, "rejected"); return Color.RED + ">>> TỪ CHỐI TỰ ĐỘNG do trùng lịch!" + Color.RESET;
        }
        if (dao.updateStatus(bookingId, "approved")) return Color.GREEN + ">>> DUYỆT THÀNH CÔNG!" + Color.RESET;
        return Color.RED + ">>> Lỗi hệ thống!" + Color.RESET;
    }

    public String rejectBooking(int bookingId) {
        if (dao.updateStatus(bookingId, "rejected")) return Color.GREEN + ">>> Đã TỪ CHỐI!" + Color.RESET;
        return Color.RED + ">>> Lỗi hệ thống!" + Color.RESET;
    }
    public String completeBooking(int bookingId) {
        Booking b = dao.getBookingById(bookingId);
        if (b == null || !b.getStatus().equals("approved")) return Color.RED + ">>> Lỗi: Chỉ hoàn thành đơn APPROVED!" + Color.RESET;
        if (dao.updateStatus(bookingId, "completed")) return Color.GREEN + ">>> Đã cập nhật HOÀN THÀNH!" + Color.RESET;
        return Color.RED + ">>> Lỗi hệ thống!" + Color.RESET;
    }
    public String assignStaff(int bookingId, int staffId) {
        Booking b = dao.getBookingById(bookingId);
        if (b == null || !b.getStatus().equals("approved")) return Color.RED + ">>> Lỗi: Phải DUYỆT trước khi phân công!" + Color.RESET;
        if (dao.assignStaff(bookingId, staffId)) return Color.GREEN + ">>> Phân công thành công!" + Color.RESET;
        return Color.RED + ">>> Lỗi hệ thống!" + Color.RESET;
    }

    // --- TÍNH TOÁN PHÂN TRANG PENDING VÀ TẤT CẢ LỊCH SỬ ---
    public List<Booking> getPaginatedPending(int page, int size) { return dao.getPaginatedPending(size, (page-1)*size); }
    public int getTotalPending() { return dao.getTotalPending(); }

    public List<Booking> getHistory(int page, int size) { return dao.getAllHistory(size, (page-1)*size); }
    public int getTotalHistory() { return dao.getTotalHistory(); }
}