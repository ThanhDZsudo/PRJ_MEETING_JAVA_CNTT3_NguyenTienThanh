package PRJ_MEETING_JAVA_CNTT3_NguyenTienThanh.entity;

// Đại diện cho 1 Phòng họp
public class Room {
    private int roomId;
    private String roomName;
    private String roomType;
    private double pricePerHour;
    private int capacity;
    private String location;
    private String description;

    public Room(int roomId, String roomName, String roomType, double pricePerHour, int capacity, String location, String description) {
        this.roomId = roomId; this.roomName = roomName; this.roomType = roomType;
        this.pricePerHour = pricePerHour; this.capacity = capacity;
        this.location = location; this.description = description;
    }

    public Room(String roomName, String roomType, double pricePerHour, int capacity, String location, String description) {
        this.roomName = roomName; this.roomType = roomType; this.pricePerHour = pricePerHour;
        this.capacity = capacity; this.location = location; this.description = description;
    }

    public int getRoomId() { return roomId; }
    public String getRoomName() { return roomName; }
    public String getRoomType() { return roomType; }
    public double getPricePerHour() { return pricePerHour; }
    public int getCapacity() { return capacity; }
    public String getLocation() { return location; }
    public String getDescription() { return description; }
}