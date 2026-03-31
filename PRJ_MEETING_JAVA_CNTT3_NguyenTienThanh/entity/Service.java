package PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.entity;

// Đại diện cho 1 Dịch vụ đi kèm (Teabreak, Nước...)
public class Service {
    private int serviceId;
    private String serviceName;
    private double unitPrice;
    private String unit;

    public Service(int serviceId, String serviceName, double unitPrice, String unit) {
        this.serviceId = serviceId; this.serviceName = serviceName;
        this.unitPrice = unitPrice; this.unit = unit;
    }

    public Service(String serviceName, double unitPrice, String unit) {
        this.serviceName = serviceName; this.unitPrice = unitPrice; this.unit = unit;
    }

    public int getServiceId() { return serviceId; }
    public String getServiceName() { return serviceName; }
    public double getUnitPrice() { return unitPrice; }
    public String getUnit() { return unit; }
}