package PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.dao;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.entity.Booking;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.utils.DBConnection;
import java.sql.*; import java.util.ArrayList; import java.util.List;

public class BookingDAO {
    public boolean createBooking(int empId, int roomId, String start, String end, int count) {
        String sql = "INSERT INTO bookings (employee_id, room_id, start_time, end_time, participant_count, booking_status) VALUES (?, ?, ?, ?, ?, 'pending')";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, empId); ps.setInt(2, roomId); ps.setString(3, start); ps.setString(4, end); ps.setInt(5, count); return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }
    public List<Booking> getApprovedBookings() {
        List<Booking> list = new ArrayList<>(); String sql = "SELECT * FROM bookings WHERE booking_status = 'approved'";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(new Booking(rs.getInt("booking_id"), rs.getInt("employee_id"), rs.getInt("room_id"), rs.getString("start_time"), rs.getString("end_time"), rs.getInt("participant_count"), rs.getString("booking_status"), (Integer) rs.getObject("support_staff_id")));
        } catch (SQLException e) { e.printStackTrace(); } return list;
    }
    public Booking getBookingById(int id) {
        String sql = "SELECT * FROM bookings WHERE booking_id = ?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id); ResultSet rs = ps.executeQuery();
            if (rs.next()) return new Booking(rs.getInt("booking_id"), rs.getInt("employee_id"), rs.getInt("room_id"), rs.getString("start_time"), rs.getString("end_time"), rs.getInt("participant_count"), rs.getString("booking_status"), (Integer) rs.getObject("support_staff_id"));
        } catch (SQLException e) { e.printStackTrace(); } return null;
    }
    public boolean checkConflict(int roomId, String start, String end) {
        String sql = "SELECT COUNT(*) FROM bookings WHERE room_id = ? AND booking_status = 'approved' AND (start_time < ? AND end_time > ?)";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, roomId); ps.setString(2, end); ps.setString(3, start); ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1) > 0;
        } catch (SQLException e) { e.printStackTrace(); } return false;
    }
    public boolean updateStatus(int bookingId, String status) {
        String sql = "UPDATE bookings SET booking_status = ? WHERE booking_id = ?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, status); ps.setInt(2, bookingId); return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }
    public boolean assignStaff(int bookingId, int staffId) {
        String sql = "UPDATE bookings SET support_staff_id = ? WHERE booking_id = ?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, staffId); ps.setInt(2, bookingId); return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }

    // --- LỆNH SQL PHÂN TRANG CHO DANH SÁCH PENDING ---
    public List<Booking> getPaginatedPending(int limit, int offset) {
        List<Booking> list = new ArrayList<>(); String sql = "SELECT * FROM bookings WHERE booking_status = 'pending' LIMIT ? OFFSET ?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, limit); ps.setInt(2, offset); ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(new Booking(rs.getInt("booking_id"), rs.getInt("employee_id"), rs.getInt("room_id"), rs.getString("start_time"), rs.getString("end_time"), rs.getInt("participant_count"), rs.getString("booking_status"), (Integer) rs.getObject("support_staff_id")));
        } catch (SQLException e) { e.printStackTrace(); } return list;
    }
    public int getTotalPending() {
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement("SELECT COUNT(*) FROM bookings WHERE booking_status = 'pending'"); ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) { e.printStackTrace(); } return 0;
    }

    // --- LỆNH SQL PHÂN TRANG CHO TẤT CẢ LỊCH SỬ ĐẶT PHÒNG ---
    public List<Booking> getAllHistory(int limit, int offset) {
        List<Booking> list = new ArrayList<>(); String sql = "SELECT * FROM bookings ORDER BY start_time DESC LIMIT ? OFFSET ?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, limit); ps.setInt(2, offset); ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(new Booking(rs.getInt("booking_id"), rs.getInt("employee_id"), rs.getInt("room_id"), rs.getString("start_time"), rs.getString("end_time"), rs.getInt("participant_count"), rs.getString("booking_status"), (Integer) rs.getObject("support_staff_id")));
        } catch (SQLException e) { e.printStackTrace(); } return list;
    }
    public int getTotalHistory() {
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement("SELECT COUNT(*) FROM bookings"); ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) { e.printStackTrace(); } return 0;
    }
}