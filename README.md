# Hotel Reservation Application

A command line hotel reservation system written in Java. Customers can
create an account, search for available rooms by date, book a room and
view their reservations. Hotel staff have an admin menu to view customers,
rooms and reservations, and to add new rooms.

## How it works

The application is built in layers so each part has a single job and the
layers do not reach across each other:

- **model** – the data objects: `Customer`, `Room`, `FreeRoom`,
  `Reservation`, the `IRoom` interface and the `RoomType` enum.
- **service** – the business logic and in memory storage:
  `CustomerService` and `ReservationService`. Both are singletons.
- **api** – the resource classes that act as the API between the UI and
  the services: `HotelResource` (customers) and `AdminResource` (staff).
- **menus** – the command line interface: `MainMenu` and `AdminMenu`,
  started from `HotelApplication`.

## Features

- Create a customer account with email validated by a regular expression.
- Search available rooms for a check in / check out date range.
- If no rooms are open, the system recommends rooms seven days later.
- Book a room while preventing double booking of the same room for
  overlapping dates.
- View your own reservations.
- Admin menu to list customers, rooms and reservations and to add rooms.
- Paid rooms show a price, free rooms show "Free".
- Date rules: check out must be after check in, no past dates, no
  impossible dates such as 13/13/2025.
- All user input is wrapped in try/catch so the app does not crash.

## Build and run

From the project root:

```
javac -d out (all .java files under src)
java -cp out HotelApplication
```

On Windows PowerShell:

```
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out HotelApplication
```

## Project layout

```
src/
  HotelApplication.java
  MainMenu.java
  AdminMenu.java
  Tester.java
  api/
    HotelResource.java
    AdminResource.java
  model/
    Customer.java
    IRoom.java
    Room.java
    FreeRoom.java
    Reservation.java
    RoomType.java
  service/
    CustomerService.java
    ReservationService.java
```
