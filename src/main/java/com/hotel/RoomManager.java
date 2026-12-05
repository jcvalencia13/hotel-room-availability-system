package com.hotel;

import java.time.LocalDate;
import java.util.*;

public class RoomManager {
    private final Map<String, Room> rooms = new LinkedHashMap<>();
    private final List<Booking> bookings = new ArrayList<>();
    private final AvailabilityNotifier notifier = new AvailabilityNotifier();

    public void addRoom(Room room) {
        if (rooms.containsKey(room.getRoomNumber())) throw new IllegalArgumentException("Room number already exists.");
        rooms.put(room.getRoomNumber(), room);
    }
    public Collection<Room> getRooms() { return Collections.unmodifiableCollection(rooms.values()); }
    public List<Booking> getBookings() { return Collections.unmodifiableList(bookings); }

    public List<Room> searchAvailable(LocalDate from, LocalDate to, String type, int guests) {
        if (from == null || to == null || !to.isAfter(from) || guests < 1) throw new IllegalArgumentException("Invalid search criteria.");
        List<Room> results = new ArrayList<>();
        for (Room room : rooms.values()) {
            if (room.getCapacity() < guests || room.getStatus() == RoomStatus.MAINTENANCE
                    || room.getStatus() == RoomStatus.NEEDS_CLEANING || room.getStatus() == RoomStatus.OCCUPIED) continue;
            if (type != null && !type.equalsIgnoreCase("Any") && !room.getRoomType().equalsIgnoreCase(type)) continue;
            boolean conflict = bookings.stream().filter(b -> b.getRoom().equals(room))
                    .filter(b -> b.getStatus() == BookingStatus.CONFIRMED || b.getStatus() == BookingStatus.CHECKED_IN)
                    .anyMatch(b -> from.isBefore(b.getCheckOut()) && to.isAfter(b.getCheckIn()));
            if (!conflict) results.add(room);
        }
        return results;
    }

    public Booking book(Guest guest, Room room, LocalDate from, LocalDate to, int guests) {
        if (!rooms.containsKey(room.getRoomNumber())) throw new IllegalArgumentException("Room not managed by this hotel.");
        if (searchAvailable(from, to, room.getRoomType(), guests).stream().noneMatch(r -> r.equals(room)))
            throw new IllegalStateException("Room is not available for those dates.");
        Booking booking = new Booking(guest, room, from, to);
        bookings.add(booking);
        room.setStatus(RoomStatus.RESERVED);
        notifier.notifyChange(room, "Booking confirmed: " + booking.getBookingId());
        return booking;
    }

    public void cancel(String bookingId) {
        Booking booking = findBooking(bookingId);
        if (booking.getStatus() != BookingStatus.CONFIRMED) throw new IllegalStateException("Only confirmed bookings can be cancelled.");
        booking.setStatus(BookingStatus.CANCELLED);
        booking.getRoom().setStatus(RoomStatus.AVAILABLE);
        notifier.notifyChange(booking.getRoom(), "Booking cancelled");
    }
    public void checkIn(String bookingId) {
        Booking booking = findBooking(bookingId);
        if (booking.getStatus() != BookingStatus.CONFIRMED) throw new IllegalStateException("Booking is not confirmed.");
        booking.setStatus(BookingStatus.CHECKED_IN);
        booking.getRoom().setStatus(RoomStatus.OCCUPIED);
        notifier.notifyChange(booking.getRoom(), "Guest checked in");
    }
    public void checkOut(String bookingId) {
        Booking booking = findBooking(bookingId);
        if (booking.getStatus() != BookingStatus.CHECKED_IN) throw new IllegalStateException("Guest is not checked in.");
        booking.setStatus(BookingStatus.CHECKED_OUT);
        booking.getRoom().setStatus(RoomStatus.NEEDS_CLEANING);
        notifier.notifyChange(booking.getRoom(), "Guest checked out; housekeeping required");
    }
    public void markRoomReady(String roomNumber) {
        Room room = rooms.get(roomNumber);
        if (room == null) throw new IllegalArgumentException("Room not found.");
        if (room.getStatus() != RoomStatus.NEEDS_CLEANING) throw new IllegalStateException("Room does not require cleaning.");
        room.setStatus(RoomStatus.AVAILABLE);
        notifier.notifyChange(room, "Housekeeping marked room ready");
    }
    private Booking findBooking(String id) {
        return bookings.stream().filter(b -> b.getBookingId().equalsIgnoreCase(id)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Booking ID not found."));
    }
}
