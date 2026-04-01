package PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.entity;

// Đại diện cho 1 Thiết bị (Máy chiếu, Bút chỉ...)
public class Equipment {
    private int equipmentId;
    private String equipmentName;
    private int totalQty;
    private int availableQty;

    public Equipment(int equipmentId, String equipmentName, int totalQty, int availableQty) {
        this.equipmentId = equipmentId; this.equipmentName = equipmentName;
        this.totalQty = totalQty; this.availableQty = availableQty;
    }

    public Equipment(String equipmentName, int totalQty, int availableQty) {
        this.equipmentName = equipmentName; this.totalQty = totalQty; this.availableQty = availableQty;
    }

    public int getEquipmentId() { return equipmentId; }
    public String getEquipmentName() { return equipmentName; }
    public int getTotalQty() { return totalQty; }
    public int getAvailableQty() { return availableQty; }
}