import java.util.Scanner;

public class ConsoleMenu {
    private final Scanner scanner;

    public ConsoleMenu() {
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("Välkommen till Lost & Found!");
        runGuestMenu();
        System.out.println("Programmet avslutas. Hej då!");
    }

    private void runGuestMenu() {
        while(true) {
            printGuestMenu();
            String line = scanner.nextLine().strip();
            int choice = Integer.parseInt(line);
            if (choice == 1) {
                System.out.println("Visa alla – kommer snart.");
            } else if (choice == 2) {
                System.out.println("Sök på namn – kommer snart.");
            } else if (choice == 3) {
                System.out.println("Fritextsök – kommer snart.");
            } else if (choice == 4) {
                System.out.println("Personalinloggning – byggs i nästa steg.");
            } else if (choice == 5) {
                break;
            } else {
                System.out.println("Det valet finns inte. Försök igen.");
            }
        }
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