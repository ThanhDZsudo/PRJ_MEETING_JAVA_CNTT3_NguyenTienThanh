package PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.dao;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.entity.User;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.utils.DBConnection;
import java.sql.*; import java.util.ArrayList; import java.util.List;

public class UserDAO {
    public User checkLogin(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ? AND password_hash = ?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username); ps.setString(2, password); ResultSet rs = ps.executeQuery();
            if (rs.next()) return new User(rs.getInt("user_id"), rs.getString("username"), rs.getString("role"), rs.getString("full_name"), rs.getString("email"));
        } catch (SQLException e) { e.printStackTrace(); } return null;
    }
    public User findByUsername(String username) {
        String sql = "SELECT * FROM users WHERE username = ?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username); ResultSet rs = ps.executeQuery();
            if (rs.next()) return new User(rs.getInt("user_id"), rs.getString("username"), rs.getString("role"), rs.getString("full_name"), rs.getString("email"));
        } catch (SQLException e) { e.printStackTrace(); } return null;
    }
    public boolean updateProfile(User user, String newPass) {
        String sql = "UPDATE users SET full_name = ?, password_hash = ? WHERE user_id = ?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, user.getFullName()); ps.setString(2, newPass); ps.setInt(3, user.getUserId()); return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); } return false;
    }
    public boolean register(User u) {
        String sql = "INSERT INTO users (username, password_hash, full_name, role, email) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, u.getUsername()); ps.setString(2, u.getPasswordHash()); ps.setString(3, u.getFullName()); ps.setString(4, u.getRole()); ps.setString(5, u.getEmail()); return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }
    public boolean addUserByAdmin(User u, String phone, String dept) {
        String sql = "INSERT INTO users (username, password_hash, full_name, role, email, phone, department) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, u.getUsername()); ps.setString(2, u.getPasswordHash()); ps.setString(3, u.getFullName()); ps.setString(4, u.getRole()); ps.setString(5, u.getEmail()); ps.setString(6, phone); ps.setString(7, dept); return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }
    public List<User> getAllUsers() {
        List<User> list = new ArrayList<>(); String sql = "SELECT * FROM users";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(new User(rs.getInt("user_id"), rs.getString("username"), rs.getString("role"), rs.getString("full_name"), rs.getString("email")));
        } catch (SQLException e) { e.printStackTrace(); } return list;
    }
    public List<User> getSupportStaffs() {
        List<User> list = new ArrayList<>(); String sql = "SELECT * FROM users WHERE role = 'support'";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(new User(rs.getInt("user_id"), rs.getString("username"), rs.getString("role"), rs.getString("full_name"), rs.getString("email")));
        } catch (SQLException e) { e.printStackTrace(); } return list;
    }

    // --- LỆNH SQL PHÂN TRANG (LIMIT, OFFSET) ---
    public List<User> getPaginatedUsers(int limit, int offset) {
        List<User> list = new ArrayList<>(); String sql = "SELECT * FROM users LIMIT ? OFFSET ?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, limit); ps.setInt(2, offset); ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(new User(rs.getInt("user_id"), rs.getString("username"), rs.getString("role"), rs.getString("full_name"), rs.getString("email")));
        } catch (SQLException e) { e.printStackTrace(); } return list;
    }
    public int getTotalUsers() {
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement("SELECT COUNT(*) FROM users"); ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) { e.printStackTrace(); } return 0;
    }
}