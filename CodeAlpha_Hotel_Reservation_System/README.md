# Hotel Reservation System

A Java console application for searching, booking, managing, and cancelling hotel reservations.

## Features

- Standard, Deluxe, and Suite rooms with polymorphic pricing
- View all or available rooms and search by type
- Book and cancel reservations with generated IDs
- Validated dates, customer details, phone, email, room numbers, and menu choices
- Add, remove, change availability, and inspect rooms
- Automatic night and total-price calculation

## OOP Concepts

Encapsulation, constructors, classes and objects, inheritance (`StandardRoom`, `DeluxeRoom`, `SuiteRoom`), polymorphism through abstract `Room`, collections, and exception handling.

## Structure

```text
HotelReservationSystem/
├── src/ (Main, Hotel, Room, RoomType, room subclasses, Customer, Reservation)
└── README.md
```

## Compile and Run

From the `HotelReservationSystem` folder:

```text
javac -d out src/*.java
java -cp out Main
```

Dates use `dd-MM-yyyy`. A booking from `25-08-2026` to `28-08-2026` is 3 nights.