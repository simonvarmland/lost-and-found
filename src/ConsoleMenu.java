import java.util.Scanner;

public class ConsoleMenu {
    private final Scanner scanner;
    private final LostItemRegistry registry;
    private static final String STAFF_PASSWORD = "admin";

    public ConsoleMenu(LostItemRegistry registry) {
        this.scanner = new Scanner(System.in);
        this.registry = registry;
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
                handleShowAll();
            } else if (choice == 2) {
                handleSearchByLocation();
            } else if (choice == 3) {
                handleFreeTextSearch();
            } else if (choice == 4) {
              handleStaffLogin();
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
        System.out.println("2. Sök på Fyndplats");
        System.out.println("3. Fritextsök");
        System.out.println("4. Logga in som personal");
        System.out.println("5. Avsluta");
        System.out.print("Välj ett nummer: ");
    }

    private void handleShowAll() {
        System.out.println("--- Alla registrerade föremål ---");
        registry.displayAll();
    }

    private void handleSearchByLocation() {
        System.out.print("Ange fyndplats att söka efter: ");
        String location = scanner.nextLine().strip();
        registry.searchByLocation(location);
    }

    private void handleFreeTextSearch() {
        System.out.print("Ange sökord (namn eller fyndplats): ");
        String searchTerm = scanner.nextLine().strip();
        registry.searchByText(searchTerm);
    }

    private void handleStaffLogin() {
        System.out.println("Ange personallösenord");
        String password = scanner.nextLine().strip();

        if (password.equals(STAFF_PASSWORD)) {
            System.out.println("Inloggning lyckades");
            runStaffMenu();
        } else {
            System.out.println("Fel lösenord. Åtkomst nekas");
        }
    }

    private void runStaffMenu() {
        while (true) {
            printStaffMenu();
            String line = scanner.nextLine().strip();
            int choice = Integer.parseInt(line);

            if (choice == 1) {
                handleShowAll();
            } else if (choice == 2) {
                handleFreeTextSearch();
            } else if (choice == 3) {
                System.out.println("Lägg till föremål – kommer snart.");
            } else if (choice == 4) {
                System.out.println("Ändra föremål – kommer snart.");
            } else if (choice == 5) {
                System.out.println("Ta bort föremål – kommer snart.");
            } else if (choice == 6) {
                System.out.println("Loggar ut från personalläge...");
                break;
            } else {
                System.out.println("Det valet finns inte. Försök igen.");
            }
        }
    }

    private void printStaffMenu() {
        System.out.println();
        System.out.println("=== Personalmeny ===");
        System.out.println("1. Visa alla föremål");
        System.out.println("2. Fritextsök");
        System.out.println("3. Lägg till föremål");
        System.out.println("4. Ändra föremål");
        System.out.println("5. Ta bort föremål");
        System.out.println("6. Logga ut");
        System.out.print("Välj ett nummer: ");
    }
}