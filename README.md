# Hotel Room Availability System

A Java-based console application for managing hotel room availability and guest reservations. The project was developed as an educational demonstration of object-oriented programming (OOP), with a focus on organizing room types, users, bookings, and availability operations into maintainable Java classes.

## Overview

The system provides basic hotel reservation workflows, including viewing rooms, searching for available accommodations, creating and cancelling bookings, and recording guest check-in and check-out.

Room and booking information is stored in memory during runtime. This version is intended as a learning project and does not use a persistent database.

## Features

- **Room management** — view rooms and their current status.
- **Availability search** — search using check-in and check-out dates, room type, and guest capacity.
- **Reservations** — create and cancel bookings.
- **Guest operations** — record guest check-in and check-out.
- **Housekeeping status** — mark rooms as ready after housekeeping.

Enter dates using the `YYYY-MM-DD` format. The check-out date must be later than the check-in date.

## Technology Stack

- **Language:** Java 17
- **Build tool:** Apache Maven
- **Recommended IDE:** Visual Studio Code
- **Java tooling:** Extension Pack for Java

## Project Structure

The project follows the standard Maven directory layout:

```text
hotel-room-availability-system/
├── .vscode/
│   ├── launch.json
│   └── settings.json
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── hotel/
│                   ├── Main.java
│                   ├── Room.java
│                   ├── RoomManager.java
│                   ├── Booking.java
│                   ├── User.java
│                   ├── Guest.java
│                   ├── Staff.java
│                   ├── StandardRoom.java
│                   ├── DeluxeRoom.java
│                   ├── SuiteRoom.java
│                   └── ...
├── .gitignore
├── pom.xml
└── README.md
```

## Prerequisites

Before running the application, install:

1. **JDK 17 or later** — verify the installation with `java -version`.
2. **Apache Maven 3.8 or later** — verify the installation with `mvn -version`.
3. **Visual Studio Code** (optional) with the **Extension Pack for Java**.

Make sure Java and Maven are available in your system's PATH if you intend to run the commands from a terminal.

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/jcvalencia13/hotel-room-availability-system.git
cd hotel-room-availability-system
```

### 2. Open the project

Open the repository's root directory in Visual Studio Code. Make sure you open the folder containing `pom.xml`, rather than only the `src` directory.

If prompted, allow VS Code to import the Maven project and finish configuring the Java workspace.

### 3. Compile the project

From the repository root, run:

```bash
mvn clean compile
```

### 4. Run the application

Run the application with Maven:

```bash
mvn exec:java
```

Alternatively, open `src/main/java/com/hotel/Main.java` in VS Code and select **Run**, or use the **Run Hotel Room Availability System** configuration in the Run and Debug panel.

## Object-Oriented Programming Principles

The application demonstrates the four fundamental OOP principles:

| Principle | Implementation |
|---|---|
| **Encapsulation** | Classes such as `Room`, `Booking`, and `User` keep fields private and provide controlled access to their data. |
| **Abstraction** | Abstract classes such as `Room` and `User`, together with the `Bookable` interface, define common behavior and contracts. |
| **Inheritance** | `StandardRoom`, `DeluxeRoom`, and `SuiteRoom` extend `Room`; `Guest` and `Staff` extend `User`. |
| **Polymorphism** | Room subclasses provide their own implementation of the `calculateRate()` method. |

## Troubleshooting

- **Java is not recognized:** Confirm that JDK 17 or later is installed and that its `bin` directory is configured in your system PATH.
- **Maven is not recognized:** Install Apache Maven, configure its `bin` directory in PATH, and reopen the terminal.
- **VS Code does not detect the project:** Open the repository root folder containing `pom.xml`, then allow the Java extension to import the Maven project.
- **Java language-server issues:** Confirm that VS Code is using an installed JDK. If necessary, run **Java: Clean Java Language Server Workspace** from the Command Palette and restart VS Code.

## Current Scope and Limitations

This project is an educational prototype. Room and booking records are maintained in memory and are reset when the application terminates. Database integration, persistent storage, authentication, and a graphical user interface are not included in the current version.

## Contributing

Contributions that improve code quality, usability, documentation, or test coverage are welcome. For substantial changes, consider opening an issue first to discuss the proposed update.

## License

No license has been specified for this repository yet. Until a license is added, the default copyright rules apply.
