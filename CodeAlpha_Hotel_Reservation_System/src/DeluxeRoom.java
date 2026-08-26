public class DeluxeRoom extends Room {
    public DeluxeRoom(int roomNumber) { super(roomNumber); }
    public RoomType getRoomType() { return RoomType.DELUXE; }
    public double getPricePerNight() { return 2500.00; }
}