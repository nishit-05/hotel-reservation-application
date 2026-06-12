import api.HotelResource;
import model.IRoom;
import model.Reservation;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Scanner;

// The menu a regular customer sees when the app starts. Uses a switch
// statement to route the user's choice and try/catch blocks so bad input
// never crashes the program.
public class MainMenu {

    private static final HotelResource hotelResource = HotelResource.getInstance();
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("MM/dd/yyyy");

    public static void mainMenu(Scanner scanner) {
        boolean keepRunning = true;

        while (keepRunning) {
            printMenu();

            String input = scanner.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);

                switch (choice) {
                    case 1:
                        findAndReserveRoom(scanner);
                        break;
                    case 2:
                        seeMyReservations(scanner);
                        break;
                    case 3:
                        createAccount(scanner);
                        break;
                    case 4:
                        AdminMenu.adminMenu(scanner);
                        break;
                    case 5:
                        keepRunning = false;
                        System.out.println("Thanks for visiting. Goodbye!");
                        break;
                    default:
                        System.out.println("Please pick a number between 1 and 5.");
                }
            } catch (NumberFormatException e) {
                System.out.println("That is not a valid option. Please enter a number between 1 and 5.");
            }
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("Welcome to the Hotel Reservation Application");
        System.out.println("--------------------------------------------");
        System.out.println("1. Find and reserve a room");
        System.out.println("2. See my reservations");
        System.out.println("3. Create an account");
        System.out.println("4. Admin");
        System.out.println("5. Exit");
        System.out.println("--------------------------------------------");
        System.out.print("Please select a number for the menu option: ");
    }

    private static void findAndReserveRoom(Scanner scanner) {
        Date checkInDate = getCheckInDate(scanner);
        Date checkOutDate = getCheckOutDate(scanner, checkInDate);

        Collection<IRoom> availableRooms = hotelResource.findARoom(checkInDate, checkOutDate);

        if (availableRooms.isEmpty()) {
            // Nothing open, so try a week later as a recommendation.
            Collection<IRoom> recommendedRooms =
                    hotelResource.findRecommendedRooms(checkInDate, checkOutDate);

            if (recommendedRooms.isEmpty()) {
                System.out.println("Sorry, there are no available rooms for those dates "
                        + "and no recommended rooms either.");
                return;
            }

            Date recommendedCheckIn = hotelResource.addDefaultPlusDays(checkInDate);
            Date recommendedCheckOut = hotelResource.addDefaultPlusDays(checkOutDate);

            System.out.println("No rooms were open for your dates.");
            System.out.println("Here are some recommended rooms for "
                    + DATE_FORMAT.format(recommendedCheckIn) + " to "
                    + DATE_FORMAT.format(recommendedCheckOut) + ":");
            printRooms(recommendedRooms);

            bookFromList(scanner, recommendedRooms, recommendedCheckIn, recommendedCheckOut);
            return;
        }

        System.out.println("The following rooms are available:");
        printRooms(availableRooms);

        bookFromList(scanner, availableRooms, checkInDate, checkOutDate);
    }

    // Shared booking flow used for both normal and recommended results.
    private static void bookFromList(Scanner scanner, Collection<IRoom> rooms,
                                     Date checkInDate, Date checkOutDate) {
        System.out.print("Would you like to book one of these rooms? (y/n): ");
        String wantsToBook = scanner.nextLine().trim();

        if (!wantsToBook.equalsIgnoreCase("y")) {
            return;
        }

        System.out.print("Do you have an account with us? (y/n): ");
        String hasAccount = scanner.nextLine().trim();

        if (!hasAccount.equalsIgnoreCase("y")) {
            System.out.println("Please create an account first using menu option 3.");
            return;
        }

        System.out.print("Please enter your email (name@domain.com): ");
        String email = scanner.nextLine().trim();

        if (hotelResource.getCustomer(email) == null) {
            System.out.println("We could not find an account for that email. "
                    + "Please create an account first using menu option 3.");
            return;
        }

        System.out.print("Please enter the room number you would like to book: ");
        String roomNumber = scanner.nextLine().trim();

        IRoom roomToBook = findRoomInList(rooms, roomNumber);

        if (roomToBook == null) {
            System.out.println("That room number is not in the list of available rooms.");
            return;
        }

        try {
            Reservation reservation =
                    hotelResource.bookARoom(email, roomToBook, checkInDate, checkOutDate);
            System.out.println("Your reservation has been created:");
            System.out.println(reservation);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void seeMyReservations(Scanner scanner) {
        System.out.print("Please enter your email (name@domain.com): ");
        String email = scanner.nextLine().trim();

        Collection<Reservation> reservations = hotelResource.getCustomersReservations(email);

        if (reservations == null || reservations.isEmpty()) {
            System.out.println("You do not have any reservations yet.");
            return;
        }

        for (Reservation reservation : reservations) {
            System.out.println(reservation);
            System.out.println();
        }
    }

    private static void createAccount(Scanner scanner) {
        System.out.print("Enter your first name: ");
        String firstName = scanner.nextLine().trim();

        System.out.print("Enter your last name: ");
        String lastName = scanner.nextLine().trim();

        System.out.print("Enter your email (name@domain.com): ");
        String email = scanner.nextLine().trim();

        try {
            hotelResource.createACustomer(email, firstName, lastName);
            System.out.println("Your account has been created.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    // Asks for a date until the user enters a valid, non past date.
    private static Date getCheckInDate(Scanner scanner) {
        while (true) {
            System.out.print("Enter check in date (mm/dd/yyyy), for example 06/15/2026: ");
            String input = scanner.nextLine().trim();

            Date date = parseDate(input);
            if (date == null) {
                continue;
            }

            if (date.before(today())) {
                System.out.println("The check in date cannot be in the past.");
                continue;
            }

            return date;
        }
    }

    // Asks for a check out date until it is valid and strictly after the
    // check in date, which guarantees at least a one day stay.
    private static Date getCheckOutDate(Scanner scanner, Date checkInDate) {
        while (true) {
            System.out.print("Enter check out date (mm/dd/yyyy), for example 06/16/2026: ");
            String input = scanner.nextLine().trim();

            Date date = parseDate(input);
            if (date == null) {
                continue;
            }

            if (!date.after(checkInDate)) {
                System.out.println("The check out date must be at least one day after the check in date.");
                continue;
            }

            return date;
        }
    }

    // Parses a date and rejects impossible ones like 13/13/2025 by turning
    // off lenient parsing. Returns null when the text is not a valid date.
    private static Date parseDate(String input) {
        try {
            DATE_FORMAT.setLenient(false);
            return DATE_FORMAT.parse(input);
        } catch (ParseException e) {
            System.out.println("That is not a valid date. Please use the format mm/dd/yyyy.");
            return null;
        }
    }

    private static IRoom findRoomInList(Collection<IRoom> rooms, String roomNumber) {
        for (IRoom room : rooms) {
            if (room.getRoomNumber().equals(roomNumber)) {
                return room;
            }
        }
        return null;
    }

    private static void printRooms(Collection<IRoom> rooms) {
        for (IRoom room : rooms) {
            System.out.println(room);
        }
    }

    // Midnight today, used so a same day booking is still allowed.
    private static Date today() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        return calendar.getTime();
    }
}
