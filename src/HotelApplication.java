import java.util.Scanner;

// Entry point for the whole application. It creates the single Scanner the
// menus share and hands control over to the main menu.
public class HotelApplication {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MainMenu.mainMenu(scanner);
        scanner.close();
    }
}
