package com.hotel;

public class SuiteRoom extends Room {
    public SuiteRoom(String roomNumber, int capacity, double baseRate) { super(roomNumber, capacity, baseRate); }
    @Override public String getRoomType() { return "Suite"; }
    @Override public double calculateRate() { return getBaseRate() * 1.50; }
}
