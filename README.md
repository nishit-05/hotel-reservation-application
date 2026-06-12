# Hotel Reservation Application

![Java](https://img.shields.io/badge/Java-17-007396?logo=openjdk&logoColor=white)
![Build](https://img.shields.io/badge/build-passing-brightgreen)
![Interface](https://img.shields.io/badge/interface-CLI-blue)
![Paradigm](https://img.shields.io/badge/paradigm-OOP-orange)
![License](https://img.shields.io/badge/license-MIT-green)

A command line hotel reservation system written in Java. Customers can create an account, search
for available rooms by date, book a room, and view their reservations. Hotel staff get a separate
admin menu to view customers, rooms, and reservations, and to add new rooms to the hotel.

The project is built to show off object oriented design: interfaces and inheritance for
polymorphism, encapsulated model classes, Java collections for in memory storage, regular
expressions for input validation, and exception handling so the program never crashes on bad input.

## Features

- Create a customer account with the email checked by a regular expression.
- Search for available rooms across a check in and check out date range.
- If no rooms are open for those dates, the system recommends rooms seven days later.
- Book a room while preventing a room from being double booked for overlapping dates.
- View all of your own reservations.
- Admin menu to list every customer, room, and reservation, and to add new rooms.
- Paid rooms display a price while free rooms display "Free".
- Strong date rules: check out must be after check in, no past dates, and impossible dates such
  as 13/13/2025 are rejected.
- Every piece of user input is wrapped in try and catch so the app keeps running no matter what
  is typed.

## How It Works

The application is split into layers so that each part has a single responsibility and the layers
never reach across each other. If the user interface ever needed to change from a command line to
a web page, only the menu layer would need to be rewritten.

- **Model** holds the data objects: `Customer`, `Room`, `FreeRoom`, `Reservation`, the `IRoom`
  interface, and the `RoomType` enum. `Room` implements `IRoom` and `FreeRoom` extends `Room`,
  which is where the polymorphism comes from.
- **Service** holds the business logic and the in memory storage. `CustomerService` keeps the
  customers and `ReservationService` keeps the rooms and reservations. Both are singletons so the
  whole program shares one set of data.
- **API (resources)** is the layer the user interface talks to. `HotelResource` is for regular
  customers and `AdminResource` is for staff. These classes hold almost no logic of their own and
  simply pass the work to the services.
- **Menus** are the command line interface. `MainMenu` and `AdminMenu` read the user input with a
  switch statement, and `HotelApplication` is the entry point that starts everything.

Rooms are stored in a `HashMap` keyed by room number, which guarantees room numbers stay unique.
Booking walks through the existing reservations and refuses any room whose dates overlap, so the
same room can never be booked twice for the same range. When a search comes back empty, the
service pushes the dates forward by seven days and searches again to suggest an alternative.

## Built With

- Java 17
- Java Collections (`HashMap`, `ArrayList`)
- `java.util.Date` and `Calendar` for date handling
- `java.util.regex` for email validation

## Requirements

- Java JDK 14 or higher (developed and tested on JDK 17)

## Getting Started

Clone the repository and move into the project folder:

```
git clone https://github.com/nishit-05/hotel-reservation-application.git
cd hotel-reservation-application
```

### Build the project

From the project root, compile every source file into an `out` folder.

On Windows PowerShell:

```
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
```

On macOS or Linux:

```
javac -d out $(find src -name "*.java")
```

### Run the application

```
java -cp out HotelApplication
```

You will be greeted with the main menu:

```
Welcome to the Hotel Reservation Application
--------------------------------------------
1. Find and reserve a room
2. See my reservations
3. Create an account
4. Admin
5. Exit
```

A typical first run is to open the Admin menu (option 4) and add a few rooms, create an account
(option 3), then find and reserve a room (option 1).

## Project Layout

```
src/
  HotelApplication.java     entry point
  MainMenu.java             customer facing menu
  AdminMenu.java            staff facing menu
  Tester.java               small driver used to test email validation
  api/
    HotelResource.java      API for customers
    AdminResource.java      API for staff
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

## Author

**Nishit Dongre**

- GitHub: [@nishit-05](https://github.com/nishit-05)

## Contact

If you have any questions or feedback, feel free to reach out:

- LinkedIn: [Nishit Dongre](https://www.linkedin.com/in/nishitdongre/)
- Email: nishitdongre@gmail.com

## License

This project is licensed under the MIT License. See the [LICENSE](LICENSE) file for details.
