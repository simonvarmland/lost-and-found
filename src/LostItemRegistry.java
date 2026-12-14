import java.util.ArrayList;
import java.util.List;

public class LostItemRegistry {

    private final List<LostItem> items = new ArrayList<>();

    public LostItemRegistry() {
        initializeItems();
    }

    public void addItem(LostItem item) {
        if (item == null) {
            System.out.println("Ogiltigt föremål.");
            return;
        }
        items.add(item);
    }

    public void displayAll() {

        if (items.isEmpty()) {
            System.out.println("Hittegodslådan är tom");
            return;
        }

        for (LostItem item : items) {
            item.displayDetails();
        }
    }

    public void searchByLocation(String location) {

        if (location == null || location.isBlank()) {
            System.out.println("Vänligen ange en plats som ett sökord.");
            return;
        }

        boolean found = false;

        for (LostItem item : items) {
            if (item.getLocation() != null
                    && item.getLocation().toLowerCase().contains(location.toLowerCase())) {
                found = true;
                item.displayDetails();
            }
        }

        if (!found) {
            System.out.println("Inga sökresultat.");
        }
    }

    public void searchByText(String text) {

        if (text == null || text.isBlank()) {
            System.out.println("Vänligen ange ett sökord.");
            return;
        }

        boolean found = false;

        text = text.toLowerCase();

        for (LostItem item : items) {

            String nameText = item.getName();
            String locationText = item.getLocation();

            boolean nameMatches = nameText != null
                    && nameText.toLowerCase().contains(text);

            boolean locationMatches = locationText != null
                    && locationText.toLowerCase().contains(text);

            if (nameMatches || locationMatches) {
                found = true;
                item.displayDetails();
            }
        }

        if (!found) {
            System.out.println("Inga sökresultat.");
        }
    }

    public LostItem findItemById(int id) {

        for (LostItem item : items) {

            int itemId = item.getId();

            if (itemId == id) {
                return item;
            }
        }

        return null;
    }

    public void removeItem(int id) {

        LostItem item = findItemById(id);

        if (item == null) {
            System.out.println("Skriv ett giltigt ID.");
        } else {
            items.remove(item);
            System.out.println("Objektet: " + item.getName() + " har tagits bort ur systemet.");
        }
    }

    public void editItem(int id, String name, String location) {
        LostItem item = findItemById(id);

        if (item == null) {
            System.out.println("Föremålet existerar inte.");
            return;
        }

        if (name != null) {
            boolean nameUpdated = item.setName(name);

            if (nameUpdated) {
                System.out.println("Namnet ändrades till: " + item.getName());
            } else {
                System.out.println("Ogiltigt namn");
            }
        }

        if (location != null) {
            boolean locationUpdated = item.setLocation(location);

            if (locationUpdated) {
                System.out.println("Fyndplatsen ändrades till: " + item.getLocation());
            } else {
                System.out.println("Ogiltig fyndplats");
            }
        }
    }

    private void initializeItems() {
        items.add(new Clothing("Levi's tröja", "Biblioteket", "L"));
        items.add(new Clothing("Carhartt mössa", "Entrén", "M"));
        items.add(new Electronics("Blå iPhone (15)", "Herrarnas omklädningsrum", "Apple"));
        items.add(new Electronics("Laptop (TravelMate TMP216)", "Cafét", "Acer"));
    }

    public void showStatistics() {
        int clothingCount = 0;
        int electronicsCount = 0;

        for (LostItem item : items) {
            if (item instanceof Clothing) {
                clothingCount++;
            } else if (item instanceof Electronics) {
                electronicsCount++;
            }
        }

        System.out.println("=== Statistik ===");
        System.out.println("Totalt antal föremål: " + items.size());
        System.out.println("Klädesplagg: " + clothingCount);
        System.out.println("Elektronik: " + electronicsCount);
    }
}