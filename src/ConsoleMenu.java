import java.util.Scanner;

public class ConsoleMenu {
    private final Scanner scanner;

    public ConsoleMenu() {
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("Välkommen till Lost & Found!");
        printGuestMenu();
        System.out.println("Programmet avslutas. Hej då!");
    }

    private void printGuestMenu() {
        System.out.println();
        System.out.println("=== Gästmeny ===");
        System.out.println("1. Visa alla föremål");
        System.out.println("2. Sök på namn");
        System.out.println("3. Fritextsök (namn och fyndplats)");
        System.out.println("4. Logga in som personal");
        System.out.println("5. Avsluta");
        System.out.print("Välj ett nummer: ");
    }

}