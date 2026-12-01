# Hotel Room Availability System
This is a Java-based system that creates a tracker for hotel systems to check whether a preferred room is available. This is made possible by using the four principles of OOP.

Java OOP project with real-time room status updates for guests and hotel staff.

Structure:

model/ Room (abstract), StandardRoom, DeluxeRoom, SuiteRoom, User (abstract), Guest, Staff, Booking, Bookable, enums
service/ Hotel, AvailabilityNotifier, AvailabilityListener (Observer pattern)
ui/ Main (console demo)
OOP concepts

Encapsulation: private fields with controlled access (Room, Booking, User)

Inheritance: StandardRoom/DeluxeRoom/SuiteRoom extend Room; Guest/Staff extend User

Abstraction: abstract Room and User, interfaces Bookable and AvailabilityListener

Polymorphism: each room type overrides calculateRate()
