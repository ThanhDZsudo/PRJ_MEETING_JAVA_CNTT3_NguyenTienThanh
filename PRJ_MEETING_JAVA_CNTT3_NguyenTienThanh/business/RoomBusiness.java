package PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.business;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.dao.RoomDAO;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.entity.Room;
import PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.utils.Color;
import java.util.List;

public class RoomBusiness {
    private RoomDAO dao = new RoomDAO();

    public List<Room> getList() { return dao.getAllRooms(); }
    public Room getRoom(int id) { return dao.getRoomById(id); }
    public List<Room> search(String keyword) { return dao.searchByName(keyword.trim()); }

    public String create(Room r) {
        if (r.getRoomName().trim().isEmpty() || r.getPricePerHour() < 0 || r.getCapacity() <= 0) return Color.RED + ">>> Dữ liệu sai!" + Color.RESET;
        if (dao.addRoom(r)) return Color.GREEN + ">>> Thêm phòng thành công!" + Color.RESET;
        return Color.RED + ">>> Lỗi: Trùng tên phòng!" + Color.RESET;
    }
    public String update(Room r) {
        if (r.getRoomName().trim().isEmpty()) return Color.RED + ">>> Lỗi: Tên phòng trống!" + Color.RESET;
        if (dao.updateRoom(r)) return Color.GREEN + ">>> Cập nhật thành công!" + Color.RESET;
        return Color.RED + ">>> Lỗi trùng tên!" + Color.RESET;
    }
    public String delete(int id) {
        if (dao.deleteRoom(id)) return Color.GREEN + ">>> Xóa thành công!" + Color.RESET;
        return Color.RED + ">>> Lỗi: Phòng đang có lịch!" + Color.RESET;
    }

    // --- TÍNH TOÁN PHÂN TRANG ---
    public List<Room> getPaginatedList(int page, int size) { return dao.getPaginatedRooms(size, (page - 1) * size); }
    public int getTotal() { return dao.getTotalRooms(); }
}