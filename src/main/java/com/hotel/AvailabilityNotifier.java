package com.hotel;

public class AvailabilityNotifier {
    public void notifyChange(Room room, String message) {
        System.out.println("[AVAILABILITY UPDATE] " + room.getRoomNumber() + " - " + message + " | Current status: " + room.getStatus());
    }
}
