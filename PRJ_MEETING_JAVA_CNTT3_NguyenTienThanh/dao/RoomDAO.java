package PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.dao;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.entity.Room;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.utils.DBConnection;
import java.sql.*; import java.util.ArrayList; import java.util.List;

public class RoomDAO {
    public List<Room> getAllRooms() {
        List<Room> list = new ArrayList<>(); String sql = "SELECT * FROM rooms";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(new Room(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getDouble(4), rs.getInt(5), rs.getString(6), rs.getString(7)));
        } catch (SQLException e) { e.printStackTrace(); } return list;
    }
    public boolean addRoom(Room r) {
        String sql = "INSERT INTO rooms (room_name, room_type, price_per_hour, capacity, location, description) VALUES (?,?,?,?,?,?)";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, r.getRoomName()); ps.setString(2, r.getRoomType()); ps.setDouble(3, r.getPricePerHour()); ps.setInt(4, r.getCapacity()); ps.setString(5, r.getLocation()); ps.setString(6, r.getDescription()); return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }
    public Room getRoomById(int id) {
        String sql = "SELECT * FROM rooms WHERE room_id = ?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id); ResultSet rs = ps.executeQuery();
            if (rs.next()) return new Room(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getDouble(4), rs.getInt(5), rs.getString(6), rs.getString(7));
        } catch (SQLException e) { e.printStackTrace(); } return null;
    }
    public boolean updateRoom(Room r) {
        String sql = "UPDATE rooms SET room_name=?, room_type=?, price_per_hour=?, capacity=?, location=?, description=? WHERE room_id=?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, r.getRoomName()); ps.setString(2, r.getRoomType()); ps.setDouble(3, r.getPricePerHour()); ps.setInt(4, r.getCapacity()); ps.setString(5, r.getLocation()); ps.setString(6, r.getDescription()); ps.setInt(7, r.getRoomId()); return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }
    public boolean deleteRoom(int id) {
        String sql = "DELETE FROM rooms WHERE room_id=?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) { ps.setInt(1, id); return ps.executeUpdate() > 0; } catch (SQLException e) { return false; }
    }
    public List<Room> searchByName(String keyword) {
        List<Room> list = new ArrayList<>(); String sql = "SELECT * FROM rooms WHERE room_name LIKE ?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%"); ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(new Room(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getDouble(4), rs.getInt(5), rs.getString(6), rs.getString(7)));
        } catch (SQLException e) { e.printStackTrace(); } return list;
    }

    // --- LỆNH SQL PHÂN TRANG (LIMIT, OFFSET) ---
    public List<Room> getPaginatedRooms(int limit, int offset) {
        List<Room> list = new ArrayList<>(); String sql = "SELECT * FROM rooms LIMIT ? OFFSET ?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, limit); ps.setInt(2, offset); ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(new Room(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getDouble(4), rs.getInt(5), rs.getString(6), rs.getString(7)));
        } catch (SQLException e) { e.printStackTrace(); } return list;
    }
    public int getTotalRooms() {
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement("SELECT COUNT(*) FROM rooms"); ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) { e.printStackTrace(); } return 0;
    }
}