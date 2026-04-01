package PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.business;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.dao.EquipmentDAO;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.entity.Equipment;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.utils.Color;
import java.util.List;

public class EquipmentBusiness {
    private EquipmentDAO dao = new EquipmentDAO();
    public Equipment getEquipment(int id) { return dao.getEquipmentById(id); }

    public String create(Equipment e) {
        if (e.getEquipmentName().trim().isEmpty() || e.getTotalQty() <= 0) return Color.RED + ">>> Lỗi dữ liệu!" + Color.RESET;
        if (dao.addEquipment(e)) return Color.GREEN + ">>> Thêm thiết bị thành công!" + Color.RESET;
        return Color.RED + ">>> Trùng tên!" + Color.RESET;
    }
    public String update(Equipment e) {
        if (e.getEquipmentName().trim().isEmpty()) return Color.RED + ">>> Lỗi rỗng!" + Color.RESET;
        if (dao.updateEquipment(e)) return Color.GREEN + ">>> Cập nhật thành công!" + Color.RESET;
        return Color.RED + ">>> Lỗi trùng tên!" + Color.RESET;
    }
    public String delete(int id) {
        if (dao.deleteEquipment(id)) return Color.GREEN + ">>> Xóa thành công!" + Color.RESET;
        return Color.RED + ">>> Lỗi: Đang có người mượn!" + Color.RESET;
    }

    // --- TÍNH TOÁN PHÂN TRANG ---
    public List<Equipment> getPaginatedList(int page, int size) { return dao.getPaginatedEquips(size, (page - 1) * size); }
    public int getTotal() { return dao.getTotalEquips(); }
}