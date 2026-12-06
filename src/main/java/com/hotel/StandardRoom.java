package com.hotel;

public class StandardRoom extends Room {
    public StandardRoom(String roomNumber, int capacity, double baseRate) { super(roomNumber, capacity, baseRate); }
    @Override public String getRoomType() { return "Standard"; }
    @Override public double calculateRate() { return getBaseRate(); }
}
