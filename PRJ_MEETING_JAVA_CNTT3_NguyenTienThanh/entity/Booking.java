package PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.entity;

public class Booking {
    private int bookingId;
    private int employeeId;
    private int roomId;
    private String startTime;
    private String endTime;
    private int participantCount;
    private String status;
    private Integer supportStaffId; // Dùng Integer thay vì int để có thể chứa giá trị null (chưa phân công)

    public Booking(int bookingId, int employeeId, int roomId, String startTime, String endTime, int participantCount, String status, Integer supportStaffId) {
        this.bookingId = bookingId; this.employeeId = employeeId; this.roomId = roomId;
        this.startTime = startTime; this.endTime = endTime;
        this.participantCount = participantCount; this.status = status;
        this.supportStaffId = supportStaffId;
    }

    public int getBookingId() { return bookingId; }
    public int getEmployeeId() { return employeeId; }
    public int getRoomId() { return roomId; }
    public String getStartTime() { return startTime; }
    public String getEndTime() { return endTime; }
    public int getParticipantCount() { return participantCount; }
    public String getStatus() { return status; }
    public Integer getSupportStaffId() { return supportStaffId; }

    public void setStatus(String status) { this.status = status; }
    public void setSupportStaffId(Integer supportStaffId) { this.supportStaffId = supportStaffId; }
}