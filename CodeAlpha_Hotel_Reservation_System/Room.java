public abstract class Room {
    private final int roomNumber;
    private boolean available;
    protected Room(int roomNumber) {
        if (roomNumber <= 0) throw new IllegalArgumentException("Room number must be positive.");
        this.roomNumber = roomNumber; this.available = true;
    }
    public abstract RoomType getRoomType();
    public abstract double getPricePerNight();
    public int getRoomNumber() { return roomNumber; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
    public String getDetails() { return String.format("%-8d %-10s Rs. %-8.2f %s", roomNumber, getRoomType().getDisplayName(), getPricePerNight(), available ? "Available" : "Booked"); }
}