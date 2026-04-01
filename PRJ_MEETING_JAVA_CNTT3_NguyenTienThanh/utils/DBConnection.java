package PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Mở "đường ống" kết nối từ Java xuống MySQL
public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/meeting_db";
    private static final String USER = "root";
    private static final String PASS = "thanh123";

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Nạp thư viện Driver
            return DriverManager.getConnection(URL, USER, PASS); // Trả về kết nối
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(">>> Lỗi kết nối CSDL: " + e.getMessage(), e);
        }
    }
}