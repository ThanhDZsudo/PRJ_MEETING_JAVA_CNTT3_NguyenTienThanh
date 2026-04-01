package PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.business;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.dao.ServiceDAO;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.entity.Service;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.utils.Color;
import java.util.List;

public class ServiceBusiness {
    private ServiceDAO dao = new ServiceDAO();
    public Service getService(int id) { return dao.getServiceById(id); }

    public String create(Service s) {
        if (s.getServiceName().trim().isEmpty() || s.getUnitPrice() < 0) return Color.RED + ">>> Dữ liệu sai!" + Color.RESET;
        if (dao.addService(s)) return Color.GREEN + ">>> Thêm thành công!" + Color.RESET;
        return Color.RED + ">>> Trùng tên!" + Color.RESET;
    }
    public String update(Service s) {
        if (dao.updateService(s)) return Color.GREEN + ">>> Cập nhật thành công!" + Color.RESET;
        return Color.RED + ">>> Lỗi!" + Color.RESET;
    }
    public String delete(int id) {
        if (dao.deleteService(id)) return Color.GREEN + ">>> Xóa thành công!" + Color.RESET;
        return Color.RED + ">>> Lỗi ràng buộc!" + Color.RESET;
    }

    // --- TÍNH TOÁN PHÂN TRANG ---
    public List<Service> getPaginatedList(int page, int size) { return dao.getPaginatedServices(size, (page - 1) * size); }
    public int getTotal() { return dao.getTotalServices(); }
}