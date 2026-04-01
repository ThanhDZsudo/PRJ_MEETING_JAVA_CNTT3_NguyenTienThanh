package PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.dao;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.entity.Service;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.utils.DBConnection;
import java.sql.*; import java.util.ArrayList; import java.util.List;

public class ServiceDAO {
    public List<Service> getAllServices() {
        List<Service> list = new ArrayList<>(); String sql = "SELECT service_id, service_name, unit_price FROM services";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(new Service(rs.getInt("service_id"), rs.getString("service_name"), rs.getDouble("unit_price")));
        } catch (SQLException ex) { ex.printStackTrace(); } return list;
    }
    public boolean addService(Service s) {
        String sql = "INSERT INTO services (service_name, unit_price) VALUES (?,?)";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.getServiceName()); ps.setDouble(2, s.getUnitPrice()); return ps.executeUpdate() > 0;
        } catch (SQLException ex) { return false; }
    }
    public Service getServiceById(int id) {
        String sql = "SELECT service_id, service_name, unit_price FROM services WHERE service_id = ?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id); ResultSet rs = ps.executeQuery();
            if (rs.next()) return new Service(rs.getInt("service_id"), rs.getString("service_name"), rs.getDouble("unit_price"));
        } catch (SQLException ex) { ex.printStackTrace(); } return null;
    }
    public boolean updateService(Service s) {
        String sql = "UPDATE services SET service_name=?, unit_price=? WHERE service_id=?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.getServiceName()); ps.setDouble(2, s.getUnitPrice()); ps.setInt(3, s.getServiceId()); return ps.executeUpdate() > 0;
        } catch (SQLException ex) { return false; }
    }
    public boolean deleteService(int id) {
        String sql = "DELETE FROM services WHERE service_id=?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) { ps.setInt(1, id); return ps.executeUpdate() > 0; } catch (SQLException ex) { return false; }
    }

    // --- LỆNH SQL PHÂN TRANG (LIMIT, OFFSET) ---
    public List<Service> getPaginatedServices(int limit, int offset) {
        List<Service> list = new ArrayList<>(); String sql = "SELECT service_id, service_name, unit_price FROM services LIMIT ? OFFSET ?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, limit); ps.setInt(2, offset); ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(new Service(rs.getInt("service_id"), rs.getString("service_name"), rs.getDouble("unit_price")));
        } catch (SQLException ex) { ex.printStackTrace(); } return list;
    }
    public int getTotalServices() {
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement("SELECT COUNT(*) FROM services"); ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) { e.printStackTrace(); } return 0;
    }
}