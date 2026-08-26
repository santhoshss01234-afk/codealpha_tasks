public class StandardRoom extends Room {
    public StandardRoom(int roomNumber) { super(roomNumber); }
    public RoomType getRoomType() { return RoomType.STANDARD; }
    public double getPricePerNight() { return 1500.00; }
}