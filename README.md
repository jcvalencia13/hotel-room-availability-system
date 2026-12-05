# Hotel Room Availability System

A Java 17 console application for checking room availability, creating bookings, and managing guest check-in/check-out. The project demonstrates the four core principles of object-oriented programming (OOP).

## Requirements

- JDK 17 or newer
- Apache Maven 3.8 or newer
- Visual Studio Code with Microsoft's Extension Pack for Java

## Project structure

```text
src/main/java/com/hotel/   Java source files (package com.hotel)
.vscode/                   VS Code launch and Java settings
pom.xml                    Maven build configuration
README.md                  Project documentation
```

## Run in VS Code

1. Install JDK 17 or newer and confirm `java -version` works in the VS Code terminal.
2. Install the Extension Pack for Java.
3. Open this repository's root folder (the folder containing pom.xml) in VS Code.
4. Allow VS Code to import the Maven project.
5. Open `src/main/java/com/hotel/Main.java` and choose Run, or use Run and Debug and select **Run Hotel Room Availability System**.

## Run from the terminal

Run these commands from the repository root:

```bash
mvn clean compile
mvn exec:java
```

Check your installations with `java -version` and `mvn -version`. If Maven is not recognized, install Apache Maven and reopen the terminal.

## Features

- List rooms and current room status
- Search by check-in/check-out dates, room type, and guest capacity
- Create and cancel bookings
- Check guests in and out
- Mark rooms ready after housekeeping

Use dates in YYYY-MM-DD format. The check-out date must be later than the check-in date.

## OOP principles

- **Encapsulation:** private fields with controlled access in Room, Booking, and User.
- **Abstraction:** Room and User are abstract classes; Bookable defines an availability contract.
- **Inheritance:** room types extend Room; Guest and Staff extend User.
- **Polymorphism:** each room subtype overrides calculateRate().

## Project note

This is an educational in-memory prototype. Room and booking data reset when the application exits; persistent database storage is not implemented.
