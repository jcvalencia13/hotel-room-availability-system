# Hotel Room Availability System

A Java console application for managing hotel room availability and guest reservations. The project demonstrates the four core principles of object-oriented programming (OOP) through a simple reservation workflow and a set of room, user, and booking classes.

## Project Overview

The Hotel Room Availability System provides a basic way to manage room inventory and guest reservations. Users can review available rooms, search by date range and room requirements, create or cancel bookings, and record guest check-in and check-out.

The application is designed as an educational project. Room and booking data are held in memory while the program is running; information is not retained after the application closes.

## Key Features

- **Room listing:** Display registered rooms, their capacity, nightly rates, and current status.
- **Availability search:** Find rooms based on check-in and check-out dates, room category, and guest count.
- **Reservation management:** Create bookings and view existing reservations.
- **Booking cancellation:** Cancel eligible confirmed reservations.
- **Guest check-in and check-out:** Update booking and room status as guests arrive and depart.
- **Housekeeping status:** Mark rooms as ready for use after cleaning.

Dates must be entered in `YYYY-MM-DD` format. The check-out date must be later than the check-in date.

## Technology

- **Programming language:** Java
- **Java version:** JDK 17 or later recommended
- **Application type:** Console-based

## Project Structure

The source files belong to the `com.hotel` Java package.

```text
hotel-room-availability-system/
├── Main.java
├── Room.java
├── RoomManager.java
├── RoomStatus.java
├── Booking.java
├── BookingStatus.java
├── User.java
├── Guest.java
├── Staff.java
├── StandardRoom.java
├── DeluxeRoom.java
├── SuiteRoom.java
├── Bookable.java
├── AvailabilityNotifier.java
└── README.md
```

## Getting Started

### Prerequisites

Install a JDK (version 17 or later recommended). Confirm that Java is available in your terminal:

```bash
java -version
javac -version
```

### Clone the repository

```bash
git clone https://github.com/jcvalencia13/hotel-room-availability-system.git
cd hotel-room-availability-system
```

### Compile the source files

Run the following command from the directory containing the Java source files:

```bash
javac -d out *.java
```

### Run the application

```bash
java -cp out com.hotel.Main
```

You can also open the project folder in Visual Studio Code and use the Extension Pack for Java to manage and run the Java application.

## Object-Oriented Programming

The project demonstrates the four fundamental OOP principles:

| Principle | Application |
|---|---|
| **Encapsulation** | Classes such as `Room`, `Booking`, and `User` use private fields and methods to control access to object data. |
| **Abstraction** | The abstract `Room` and `User` classes define shared structures and behaviors; the `Bookable` interface defines a common contract. |
| **Inheritance** | `StandardRoom`, `DeluxeRoom`, and `SuiteRoom` extend `Room`; `Guest` and `Staff` extend `User`. |
| **Polymorphism** | Room subclasses provide their own implementations of `calculateRate()`, allowing room-specific pricing behavior. |

## Scope and Limitations

This version is a console-based prototype with in-memory data storage. Records are reset when the application exits. Persistent database storage, user authentication, and a graphical user interface are outside the scope of the current implementation.

## Contributing

Suggestions and improvements are welcome. For substantial changes, open an issue to describe the proposed enhancement before submitting a pull request.

## License

No license has been specified for this repository. Unless a license is added, the repository remains subject to the default copyright rules.
