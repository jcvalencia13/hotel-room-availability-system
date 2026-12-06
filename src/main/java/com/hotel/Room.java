package com.hotel;

import java.time.LocalDate;
import java.util.Objects;

public abstract class Room implements Bookable {
    private final String roomNumber;
    private final int capacity;
    private final double baseRate;
    private RoomStatus status;

    protected Room(String roomNumber, int capacity, double baseRate) {
        if (roomNumber == null || roomNumber.isBlank()) throw new IllegalArgumentException("Room number required.");
        if (capacity < 1 || baseRate <= 0) throw new IllegalArgumentException("Capacity and rate must be positive.");
        this.roomNumber = roomNumber;
        this.capacity = capacity;
        this.baseRate = baseRate;
        this.status = RoomStatus.AVAILABLE;
    }

    public abstract String getRoomType();
    public abstract double calculateRate();

    public String getRoomNumber() { return roomNumber; }
    public int getCapacity() { return capacity; }
    public double getBaseRate() { return baseRate; }
    public RoomStatus getStatus() { return status; }

    public void setStatus(RoomStatus newStatus) {
        this.status = Objects.requireNonNull(newStatus);
    }

    @Override
    public boolean isAvailable(LocalDate checkIn, LocalDate checkOut) {
        return status == RoomStatus.AVAILABLE;
    }

    @Override
    public String toString() {
        return String.format("Room %s | %-8s | Capacity: %d | Rate/night: PHP %.2f | Status: %s",
                roomNumber, getRoomType(), capacity, calculateRate(), status);
    }
}
