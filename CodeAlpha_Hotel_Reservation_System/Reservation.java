import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Reservation {
    public enum Status { CONFIRMED, CANCELLED }
    private final String reservationId; private final Customer customer; private final Room room;
    private final LocalDate checkIn, checkOut; private final long numberOfNights; private final double totalPrice;
    private Status status;
    public Reservation(String reservationId, Customer customer, Room room, LocalDate checkIn, LocalDate checkOut) {
        if (!checkOut.isAfter(checkIn)) throw new IllegalArgumentException("Check-out must be after check-in.");
        this.reservationId = reservationId; this.customer = customer; this.room = room; this.checkIn = checkIn; this.checkOut = checkOut;
        numberOfNights = ChronoUnit.DAYS.between(checkIn, checkOut); if (numberOfNights <= 0) throw new IllegalArgumentException("Number of nights must be positive.");
        totalPrice = room.getPricePerNight() * numberOfNights; status = Status.CONFIRMED;
    }
    public void cancel() { status = Status.CANCELLED; }
    public String getReservationId() { return reservationId; } public Customer getCustomer() { return customer; }
    public Room getRoom() { return room; } public LocalDate getCheckIn() { return checkIn; } public LocalDate getCheckOut() { return checkOut; }
    public long getNumberOfNights() { return numberOfNights; } public double getTotalPrice() { return totalPrice; } public Status getStatus() { return status; }
}