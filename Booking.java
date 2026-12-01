package com.hotel;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

public class Booking {
    private final String bookingId = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    private final Guest guest;
    private final Room room;
    private final LocalDate checkIn;
    private final LocalDate checkOut;
    private final double total;
    private BookingStatus status = BookingStatus.CONFIRMED;

    public Booking(Guest guest, Room room, LocalDate checkIn, LocalDate checkOut) {
        if (guest == null || room == null || checkIn == null || checkOut == null || !checkOut.isAfter(checkIn))
            throw new IllegalArgumentException("Invalid booking details.");
        this.guest = guest; this.room = room; this.checkIn = checkIn; this.checkOut = checkOut;
        this.total = ChronoUnit.DAYS.between(checkIn, checkOut) * room.calculateRate();
    }
    public String getBookingId() { return bookingId; }
    public Guest getGuest() { return guest; }
    public Room getRoom() { return room; }
    public LocalDate getCheckIn() { return checkIn; }
    public LocalDate getCheckOut() { return checkOut; }
    public double getTotal() { return total; }
    public BookingStatus getStatus() { return status; }
    public void setStatus(BookingStatus status) { this.status = status; }
    @Override public String toString() {
        return String.format("%s | Guest: %s | Room: %s | %s to %s | PHP %.2f | %s",
                bookingId, guest.getName(), room.getRoomNumber(), checkIn, checkOut, total, status);
    }
}
