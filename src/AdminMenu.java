import api.AdminResource;
import model.Customer;
import model.FreeRoom;
import model.IRoom;
import model.Room;
import model.RoomType;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Scanner;

// The menu hotel staff use. Like MainMenu it routes choices with a switch
// statement and guards user input with try/catch.
public class AdminMenu {

    private static final AdminResource adminResource = AdminResource.getInstance();

    public static void adminMenu(Scanner scanner) {
        boolean keepRunning = true;

        while (keepRunning) {
            printMenu();

            String input = scanner.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);

                switch (choice) {
                    case 1:
                        seeAllCustomers();
                        break;
                    case 2:
                        seeAllRooms();
                        break;
                    case 3:
                        seeAllReservations();
                        break;
                    case 4:
                        addRoom(scanner);
                        break;
                    case 5:
                        keepRunning = false;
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
        System.out.println("Admin Menu");
        System.out.println("--------------------------------------------");
        System.out.println("1. See all Customers");
        System.out.println("2. See all Rooms");
        System.out.println("3. See all Reservations");
        System.out.println("4. Add a Room");
        System.out.println("5. Back to Main Menu");
        System.out.println("--------------------------------------------");
        System.out.print("Please select a number for the menu option: ");
    }

    private static void seeAllCustomers() {
        Collection<Customer> customers = adminResource.getAllCustomers();

        if (customers.isEmpty()) {
            System.out.println("There are no customers yet.");
            return;
        }

        for (Customer customer : customers) {
            System.out.println(customer);
        }
    }

    private static void seeAllRooms() {
        Collection<IRoom> rooms = adminResource.getAllRooms();

        if (rooms.isEmpty()) {
            System.out.println("There are no rooms yet.");
            return;
        }

        for (IRoom room : rooms) {
            System.out.println(room);
        }
    }

    private static void seeAllReservations() {
        adminResource.displayAllReservations();
    }

    private static void addRoom(Scanner scanner) {
        List<IRoom> roomsToAdd = new ArrayList<>();
        boolean addingRooms = true;

        while (addingRooms) {
            String roomNumber = getRoomNumber(scanner, roomsToAdd);
            double price = getPrice(scanner);
            RoomType roomType = getRoomType(scanner);

            IRoom room;
            if (price == 0.0) {
                // A zero price room becomes a FreeRoom so it shows as Free.
                room = new FreeRoom(roomNumber, roomType);
            } else {
                room = new Room(roomNumber, price, roomType);
            }

            roomsToAdd.add(room);

            System.out.print("Would you like to add another room? (y/n): ");
            String again = scanner.nextLine().trim();
            if (!again.equalsIgnoreCase("y")) {
                addingRooms = false;
            }
        }

        adminResource.addRoom(roomsToAdd);
        System.out.println("Room(s) added successfully.");
    }

    // Keeps asking until we get a non empty room number that is not already
    // used, either in the hotel or in the batch we are currently adding.
    private static String getRoomNumber(Scanner scanner, List<IRoom> pending) {
        while (true) {
            System.out.print("Enter the room number: ");
            String roomNumber = scanner.nextLine().trim();

            if (roomNumber.isEmpty()) {
                System.out.println("The room number cannot be empty.");
                continue;
            }

            if (roomNumberExists(roomNumber, pending)) {
                System.out.println("That room number is already taken. Please use a different one.");
                continue;
            }

            return roomNumber;
        }
    }

    private static boolean roomNumberExists(String roomNumber, List<IRoom> pending) {
        if (adminResource.getAllRooms() != null) {
            for (IRoom room : adminResource.getAllRooms()) {
                if (room.getRoomNumber().equals(roomNumber)) {
                    return true;
                }
            }
        }
        for (IRoom room : pending) {
            if (room.getRoomNumber().equals(roomNumber)) {
                return true;
            }
        }
        return false;
    }

    // Keeps asking until we get a number that is zero or higher.
    private static double getPrice(Scanner scanner) {
        while (true) {
            System.out.print("Enter the price per night (enter 0 for a free room): ");
            String input = scanner.nextLine().trim();

            try {
                double price = Double.parseDouble(input);
                if (price < 0) {
                    System.out.println("The price cannot be negative.");
                    continue;
                }
                return price;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number for the price.");
            }
        }
    }

    // Keeps asking until the user enters SINGLE or DOUBLE.
    private static RoomType getRoomType(Scanner scanner) {
        while (true) {
            System.out.print("Enter the room type (SINGLE or DOUBLE): ");
            String input = scanner.nextLine().trim();

            RoomType roomType = RoomType.valueOfLabel(input);
            if (roomType == null) {
                System.out.println("Please enter either SINGLE or DOUBLE.");
                continue;
            }
            return roomType;
        }
    }
}
