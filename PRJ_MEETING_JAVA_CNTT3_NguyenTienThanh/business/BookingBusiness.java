package PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.business;

import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.dao.BookingDAO;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.dao.RoomDAO;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.entity.Booking;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.entity.Room;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.utils.Color;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

public class BookingBusiness {
    private BookingDAO dao = new BookingDAO();
    private RoomDAO roomDao = new RoomDAO();

    // [MỚI] - Kiểm tra xem lúc này phòng có đang được dùng không
    public String getRoomStatus(int roomId) {
        List<Booking> approvedList = dao.getApprovedBookings();
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        for (Booking b : approvedList) {
            if (b.getRoomId() == roomId) {
                try {
                    LocalDateTime start = LocalDateTime.parse(b.getStartTime(), formatter);
                    LocalDateTime end = LocalDateTime.parse(b.getEndTime(), formatter);
                    // Nếu giờ hiện tại nằm giữa khoảng thời gian bắt đầu và kết thúc của lịch đã duyệt
                    if (now.isAfter(start) && now.isBefore(end)) {
                        return "Đang họp";
                    }
                } catch (DateTimeParseException ignored) {}
            }
        }
        return "Trống"; // Nếu không có lịch nào khớp thì tức là phòng trống
    }

    public String createBooking(int empId, int roomId, String start, String end, int count) {
        if (count <= 0) return Color.RED + ">>> Lỗi: Số người tham gia phải > 0!" + Color.RESET;
        if (start.trim().isEmpty() || end.trim().isEmpty()) return Color.RED + ">>> Lỗi: Không để trống thời gian!" + Color.RESET;

        Room room = roomDao.getRoomById(roomId);
        if (room == null) return Color.RED + ">>> Lỗi: Phòng họp không tồn tại!" + Color.RESET;
        if (count > room.getCapacity()) return Color.RED + ">>> Lỗi: Vượt quá sức chứa tối đa " + room.getCapacity() + " người!" + Color.RESET;

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        try {
            LocalDateTime startTime = LocalDateTime.parse(start, formatter);
            LocalDateTime endTime = LocalDateTime.parse(end, formatter);
            LocalDateTime now = LocalDateTime.now();

            if (startTime.isBefore(now)) return Color.RED + ">>> Lỗi: Thời gian bắt đầu không được ở trong quá khứ!" + Color.RESET;
            if (!endTime.isAfter(startTime)) return Color.RED + ">>> Lỗi: Thời gian kết thúc phải diễn ra SAU thời gian bắt đầu!" + Color.RESET;
        } catch (DateTimeParseException ex) {
            return Color.RED + ">>> Lỗi: Sai định dạng thời gian! Vui lòng nhập chuẩn YYYY-MM-DD HH:mm" + Color.RESET;
        }

        if (dao.createBooking(empId, roomId, start, end, count)) {
            return Color.GREEN + ">>> Đã gửi yêu cầu đặt phòng thành công! Trạng thái: PENDING" + Color.RESET;
        }
        return Color.RED + ">>> Lỗi hệ thống, không thể lưu CSDL!" + Color.RESET;
    }

    public List<Booking> getPendingList() { return dao.getPendingBookings(); }

    public String approveBooking(int bookingId) {
        Booking b = dao.getBookingById(bookingId);
        if (b == null) return Color.RED + ">>> Lỗi: Không tìm thấy ID đặt phòng!" + Color.RESET;
        if (!b.getStatus().equals("pending")) return Color.RED + ">>> Lỗi: Chỉ có thể duyệt đơn PENDING!" + Color.RESET;

        if (dao.checkConflict(b.getRoomId(), b.getStartTime(), b.getEndTime())) {
            dao.updateStatus(bookingId, "rejected");
            return Color.RED + ">>> TỪ CHỐI TỰ ĐỘNG: Phòng này đã được đặt trong khung giờ này!" + Color.RESET;
        }

        if (dao.updateStatus(bookingId, "approved")) return Color.GREEN + ">>> DUYỆT THÀNH CÔNG! Trạng thái: APPROVED" + Color.RESET;
        return Color.RED + ">>> Lỗi hệ thống!" + Color.RESET;
    }

    public String rejectBooking(int bookingId) {
        if (dao.updateStatus(bookingId, "rejected")) return Color.GREEN + ">>> Đã TỪ CHỐI đơn đặt phòng!" + Color.RESET;
        return Color.RED + ">>> Lỗi hệ thống!" + Color.RESET;
    }

    public String assignStaff(int bookingId, int staffId) {
        Booking b = dao.getBookingById(bookingId);
        if (b == null || !b.getStatus().equals("approved")) return Color.RED + ">>> Lỗi: Phải DUYỆT phòng trước khi phân công!" + Color.RESET;

        if (dao.assignStaff(bookingId, staffId)) return Color.GREEN + ">>> Phân công nhân viên hỗ trợ thành công!" + Color.RESET;
        return Color.RED + ">>> Lỗi hệ thống!" + Color.RESET;
    }
}