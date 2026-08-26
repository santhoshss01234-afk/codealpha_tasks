import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Hotel {
    private final List<Room> rooms = new ArrayList<>(); private final List<Customer> customers = new ArrayList<>(); private final List<Reservation> reservations = new ArrayList<>();
    private int nextReservationNumber = 1001; private int nextCustomerNumber = 1;
    public void addRoom(Room room) { if (findRoom(room.getRoomNumber()) != null) throw new IllegalArgumentException("A room with that number already exists."); rooms.add(room); }
    public boolean removeRoom(int number) { Room room = findRoom(number); if (room == null) throw new IllegalArgumentException("Room not found."); if (!room.isAvailable()) throw new IllegalArgumentException("Booked rooms cannot be removed."); return rooms.remove(room); }
    public Room findRoom(int number) { for (Room room : rooms) if (room.getRoomNumber() == number) return room; return null; }
    public List<Room> getRooms() { return new ArrayList<>(rooms); }
    public List<Room> searchAvailableRooms(RoomType type) { List<Room> result = new ArrayList<>(); for (Room room : rooms) if (room.isAvailable() && (type == null || room.getRoomType() == type)) result.add(room); return result; }
    public Reservation bookRoom(Customer customer, int number, LocalDate checkIn, LocalDate checkOut) {
        Room room = findRoom(number); if (room == null) throw new IllegalArgumentException("Room not found."); if (!room.isAvailable()) throw new IllegalArgumentException("That room is already booked.");
        Reservation reservation = new Reservation(String.format("RES%d", nextReservationNumber++), customer, room, checkIn, checkOut); customers.add(customer); reservations.add(reservation); room.setAvailable(false); return reservation;
    }
    public Reservation cancelReservation(String id) { for (Reservation reservation : reservations) if (reservation.getReservationId().equalsIgnoreCase(id)) { if (reservation.getStatus() == Reservation.Status.CANCELLED) throw new IllegalArgumentException("Reservation is already cancelled."); reservation.cancel(); reservation.getRoom().setAvailable(true); return reservation; } throw new IllegalArgumentException("Reservation not found."); }
    public List<Reservation> getReservations() { return new ArrayList<>(reservations); }
    public String createCustomerId() { return String.format("CUS%03d", nextCustomerNumber++); }
}