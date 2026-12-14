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
                handleAddItem();
            } else if (choice == 4) {
                handleEditItem();
            } else if (choice == 5) {
                handleRemoveItem();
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

    private void handleAddItem() {
        System.out.println("Vilken typ av föremål vill du lägga till?");
        System.out.println("1. Kläder");
        System.out.println("2. Elektronik");
        System.out.print("Välj typ: ");
        int type = Integer.parseInt(scanner.nextLine().strip());

        if (type != 1 && type != 2) {
            System.out.println("Ogiltigt val.");
            return;
        }

        System.out.print("Namn: ");
        String name = scanner.nextLine().strip();
        System.out.print("Fyndplats: ");
        String location = scanner.nextLine().strip();

        if (type == 1) {
            System.out.print("Storlek: ");
            String size = scanner.nextLine().strip();
            try {
                registry.addItem(new Clothing(name, location, size));
                System.out.println("Klädesplagg tillagt!");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        } else {
            System.out.print("Märke: ");
            String brand = scanner.nextLine().strip();
            try {
                registry.addItem(new Electronics(name, location, brand));
                System.out.println("Elektronik tillagd!");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void handleEditItem() {
        handleShowAll();
        System.out.print("Ange ID på föremålet du vill ändra: ");
        int id = Integer.parseInt(scanner.nextLine().strip());

        System.out.print("Nytt namn (tryck Enter för att hoppa över): ");
        String nameInput = scanner.nextLine();
        String newName = nameInput.isEmpty() ? null : nameInput;

        System.out.print("Ny fyndplats (tryck Enter för att hoppa över): ");
        String locationInput = scanner.nextLine();
        String newLocation = locationInput.isEmpty() ? null : locationInput;

        registry.editItem(id, newName, newLocation);
    }

    private void handleRemoveItem() {
        handleShowAll();
        System.out.print("Ange ID på föremålet du vill ta bort: ");
        int id = Integer.parseInt(scanner.nextLine().strip());
        registry.removeItem(id);
    }

    private int readNumber() {
        String line = scanner.nextLine().strip();
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
