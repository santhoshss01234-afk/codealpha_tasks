public class SuiteRoom extends Room {
    public SuiteRoom(int roomNumber) { super(roomNumber); }
    public RoomType getRoomType() { return RoomType.SUITE; }
    public double getPricePerNight() { return 4000.00; }
}