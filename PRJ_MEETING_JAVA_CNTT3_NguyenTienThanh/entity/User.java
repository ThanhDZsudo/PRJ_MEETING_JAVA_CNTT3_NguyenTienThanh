package PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.entity;

// Đại diện cho 1 người dùng trong hệ thống
public class User {
    private int userId;
    private String username;
    private String passwordHash;
    private String role;
    private String fullName;
    private String email;

    // Dùng khi lấy từ CSDL (đã có ID)
    public User(int userId, String username, String role, String fullName, String email) {
        this.userId = userId; this.username = username; this.role = role;
        this.fullName = fullName; this.email = email;
    }

    // Dùng khi Đăng ký mới (chưa có ID)
    public User(String username, String passwordHash, String fullName, String role, String email) {
        this.username = username; this.passwordHash = passwordHash;
        this.fullName = fullName; this.role = role; this.email = email;
    }

    // Getters & Setters
    public int getUserId() { return userId; }
    public String getUsername() { return username; }
    public String getPasswordHash() { return passwordHash; }
    public String getRole() { return role; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }

    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }
}