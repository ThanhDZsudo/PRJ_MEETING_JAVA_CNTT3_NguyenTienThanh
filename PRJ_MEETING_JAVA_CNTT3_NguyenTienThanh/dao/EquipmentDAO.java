package PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.dao;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.entity.Equipment;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.utils.DBConnection;
import java.sql.*; import java.util.ArrayList; import java.util.List;

public class EquipmentDAO {
    public List<Equipment> getAllEquipments() {
        List<Equipment> list = new ArrayList<>(); String sql = "SELECT * FROM equipments";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(new Equipment(rs.getInt(1), rs.getString(2), rs.getInt(3), rs.getInt(4)));
        } catch (SQLException ex) { ex.printStackTrace(); } return list;
    }
    public boolean addEquipment(Equipment e) {
        String sql = "INSERT INTO equipments (equipment_name, total_qty, available_qty) VALUES (?,?,?)";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, e.getEquipmentName()); ps.setInt(2, e.getTotalQty()); ps.setInt(3, e.getAvailableQty()); return ps.executeUpdate() > 0;
        } catch (SQLException ex) { return false; }
    }
    public Equipment getEquipmentById(int id) {
        String sql = "SELECT * FROM equipments WHERE equipment_id = ?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id); ResultSet rs = ps.executeQuery();
            if (rs.next()) return new Equipment(rs.getInt(1), rs.getString(2), rs.getInt(3), rs.getInt(4));
        } catch (SQLException ex) { ex.printStackTrace(); } return null;
    }
    public boolean updateEquipment(Equipment e) {
        String sql = "UPDATE equipments SET equipment_name=?, total_qty=?, available_qty=? WHERE equipment_id=?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, e.getEquipmentName()); ps.setInt(2, e.getTotalQty()); ps.setInt(3, e.getAvailableQty()); ps.setInt(4, e.getEquipmentId()); return ps.executeUpdate() > 0;
        } catch (SQLException ex) { return false; }
    }
    public boolean deleteEquipment(int id) {
        String sql = "DELETE FROM equipments WHERE equipment_id=?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) { ps.setInt(1, id); return ps.executeUpdate() > 0; } catch (SQLException ex) { return false; }
    }

    // --- LỆNH SQL PHÂN TRANG (LIMIT, OFFSET) ---
    public List<Equipment> getPaginatedEquips(int limit, int offset) {
        List<Equipment> list = new ArrayList<>(); String sql = "SELECT * FROM equipments LIMIT ? OFFSET ?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, limit); ps.setInt(2, offset); ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(new Equipment(rs.getInt(1), rs.getString(2), rs.getInt(3), rs.getInt(4)));
        } catch (SQLException ex) { ex.printStackTrace(); } return list;
    }
    public int getTotalEquips() {
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement("SELECT COUNT(*) FROM equipments"); ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) { e.printStackTrace(); } return 0;
    }
}