package com.hotel;

public class DeluxeRoom extends Room {
    public DeluxeRoom(String roomNumber, int capacity, double baseRate) { super(roomNumber, capacity, baseRate); }
    @Override public String getRoomType() { return "Deluxe"; }
    @Override public double calculateRate() { return getBaseRate() * 1.20; }
}
