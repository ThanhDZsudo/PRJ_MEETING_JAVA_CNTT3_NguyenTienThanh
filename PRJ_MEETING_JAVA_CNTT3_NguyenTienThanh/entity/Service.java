package PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.entity;

public class Service {
    private int serviceId;
    private String serviceName;
    private double unitPrice;

    // Hàm tạo 1: Dùng khi lấy từ CSDL hoặc khi SỬA (Có đầy đủ ID, Tên, Giá)
    public Service(int serviceId, String serviceName, double unitPrice) {
        this.serviceId = serviceId;
        this.serviceName = serviceName;
        this.unitPrice = unitPrice;
    }

    // Hàm tạo 2: Dùng khi THÊM MỚI (Chưa có ID, chỉ có Tên, Giá)
    public Service(String serviceName, double unitPrice) {
        this.serviceName = serviceName;
        this.unitPrice = unitPrice;
    }

    // Các hàm Getters
    public int getServiceId() { return serviceId; }
    public String getServiceName() { return serviceName; }
    public double getUnitPrice() { return unitPrice; }
}