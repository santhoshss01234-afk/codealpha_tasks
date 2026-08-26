# Hotel Reservation System

A Java console application for searching, booking, managing, and cancelling hotel reservations.

## Project Location

```text
codealpha_tasks/
└── CodeAlpha_Hotel_Reservation_System/
	├── Customer.java
	├── DeluxeRoom.java
	├── Hotel.java
	├── Main.java
	├── Reservation.java
	├── Room.java
	├── RoomType.java
	├── StandardRoom.java
	├── SuiteRoom.java
	└── README.md
```

All Java source files are located directly in the `CodeAlpha_Hotel_Reservation_System` folder. There is no `src` directory.

## Features

- Standard, Deluxe, and Suite rooms with polymorphic pricing
- View all or available rooms and search by room type
- Book and cancel reservations with generated reservation IDs
- Validate customer details, room numbers, menu choices, and dates
- Add, remove, update, and inspect rooms
- Calculate the number of nights and total booking price automatically

## Default Rooms

The application starts with six available rooms:

| Room numbers | Type | Price per night |
| --- | --- | ---: |
| 101, 102 | Standard | Rs. 1,500.00 |
| 201, 202 | Deluxe | Rs. 2,500.00 |
| 301, 302 | Suite | Rs. 4,000.00 |

## OOP Concepts

The project demonstrates encapsulation, constructors, classes and objects, inheritance, polymorphism through the abstract `Room` class, collections, and exception handling.

## Compile and Run

Open a terminal in the project folder:

```text
cd CodeAlpha_Hotel_Reservation_System
javac -d out *.java
java -cp out Main
```

## Sample Output

```text
====================================
	   HOTEL RESERVATION SYSTEM
====================================
1. View All Rooms
2. Search Available Rooms
3. Search Rooms by Type
4. Book a Room
5. View Reservations
6. Cancel Reservation
7. Manage Rooms
8. Exit
Enter your choice: 8
Thank you for using the Hotel Reservation System.
```

Dates must use `dd-MM-yyyy`. For example, a booking from `25-08-2026` to `28-08-2026` is 3 nights.