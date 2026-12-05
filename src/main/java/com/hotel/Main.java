package com.hotel;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final RoomManager manager = new RoomManager();

    public static void main(String[] args) {
        seedRooms();
        System.out.println("=== HOTEL ROOM AVAILABILITY SYSTEM ===");
        while (true) {
            System.out.println("\n1. List rooms  2. Search availability  3. Book room  4. List bookings");
            System.out.println("5. Check-in  6. Check-out  7. Mark room ready  8. Cancel booking  0. Exit");
            System.out.print("Choose: ");
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> manager.getRooms().forEach(System.out::println);
                    case "2" -> search();
                    case "3" -> book();
                    case "4" -> manager.getBookings().forEach(System.out::println);
                    case "5" -> { manager.checkIn(read("Booking ID: ")); System.out.println("Check-in completed."); }
                    case "6" -> { manager.checkOut(read("Booking ID: ")); System.out.println("Check-out completed. Room needs cleaning."); }
                    case "7" -> { manager.markRoomReady(read("Room number: ")); System.out.println("Room is now available."); }
                    case "8" -> { manager.cancel(read("Booking ID: ")); System.out.println("Booking cancelled."); }
                    case "0" -> { System.out.println("Goodbye!"); return; }
                    default -> System.out.println("Invalid menu option.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
    private static void search() {
        LocalDate from = LocalDate.parse(read("Check-in date (YYYY-MM-DD): "));
        LocalDate to = LocalDate.parse(read("Check-out date (YYYY-MM-DD): "));
        String type = read("Room type (Standard/Deluxe/Suite/Any): ");
        int guests = Integer.parseInt(read("Number of guests: "));
        List<Room> found = manager.searchAvailable(from, to, type, guests);
        if (found.isEmpty()) System.out.println("No rooms found.");
        else found.forEach(System.out::println);
    }
    private static void book() {
        String guestName = read("Guest name: ");
        String contact = read("Contact: ");
        LocalDate from = LocalDate.parse(read("Check-in date (YYYY-MM-DD): "));
        LocalDate to = LocalDate.parse(read("Check-out date (YYYY-MM-DD): "));
        String type = read("Room type (Standard/Deluxe/Suite): ");
        int guests = Integer.parseInt(read("Number of guests: "));
        List<Room> found = manager.searchAvailable(from, to, type, guests);
        if (found.isEmpty()) { System.out.println("No matching rooms available."); return; }
        found.forEach(System.out::println);
        String roomNo = read("Enter room number to book: ");
        Room selected = found.stream().filter(r -> r.getRoomNumber().equalsIgnoreCase(roomNo)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Room not in available list."));
        Guest guest = new Guest("G-" + System.currentTimeMillis(), guestName, contact);
        Booking booking = manager.book(guest, selected, from, to, guests);
        System.out.println("Booking confirmed: " + booking);
    }
    private static String read(String prompt) { System.out.print(prompt); return scanner.nextLine().trim(); }
    private static void seedRooms() {
        manager.addRoom(new StandardRoom("101", 2, 2500));
        manager.addRoom(new StandardRoom("102", 2, 2500));
        manager.addRoom(new DeluxeRoom("201", 3, 4000));
        manager.addRoom(new DeluxeRoom("202", 3, 4200));
        manager.addRoom(new SuiteRoom("301", 4, 7500));
    }
}
