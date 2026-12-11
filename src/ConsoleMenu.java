import java.util.Scanner;

public class ConsoleMenu {
    private final Scanner scanner;
    private final LostItemRegistry registry;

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
                handleSearchByName();
            } else if (choice == 3) {
                handleFreeTextSearch();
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

    private void handleShowAll() {
        System.out.println("--- ALla registrerade föremål---");
        //TODO: Anropa registerhanterarens metod för att visa alla föremål
        System.out.println("[PLACEHOLDER: Visar alla föremål från registret]");
    }

    private void handleSearchByName() {
        System.out.println("Ange namn att söka efter");
        String searchTerm = scanner.nextLine().strip();
        //TODO: Anropa registerhanterarens sök-på-namn metod med searchTerm
        System.out.println("[PLACEHOLDER: Söker på namn '" + searchTerm + "']");
    }

    private void handleFreeTextSearch() {
        System.out.println("Ange sökord (namn eller fyndplats): ");
        String searchTerm = scanner.nextLine().strip();
        //TODO: Anropa registerhanterarens fritextsökning med searchTerm
        System.out.println("[PLACEHOLDER: Fritextsöker efter '" + searchTerm + "']");
    }
}