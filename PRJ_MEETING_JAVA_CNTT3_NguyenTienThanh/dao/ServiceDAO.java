package PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.dao;

import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.entity.Service;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.utils.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ServiceDAO {
    // Các lệnh CRUD cho Dịch vụ đi kèm
    public List<Service> getAllServices() {
        List<Service> list = new ArrayList<>();
        String sql = "SELECT * FROM services";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(new Service(rs.getInt(1), rs.getString(2), rs.getDouble(3), rs.getString(4)));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public boolean addService(Service s) {
        String sql = "INSERT INTO services (service_name, unit_price, unit) VALUES (?,?,?)";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.getServiceName()); ps.setDouble(2, s.getUnitPrice()); ps.setString(3, s.getUnit());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }

    public Service getServiceById(int id) {
        String sql = "SELECT * FROM services WHERE service_id = ?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id); ResultSet rs = ps.executeQuery();
            if (rs.next()) return new Service(rs.getInt(1), rs.getString(2), rs.getDouble(3), rs.getString(4));
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    public boolean updateService(Service s) {
        String sql = "UPDATE services SET service_name=?, unit_price=?, unit=? WHERE service_id=?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.getServiceName()); ps.setDouble(2, s.getUnitPrice());
            ps.setString(3, s.getUnit()); ps.setInt(4, s.getServiceId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }

    public boolean deleteService(int id) {
        String sql = "DELETE FROM services WHERE service_id=?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id); return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }
}