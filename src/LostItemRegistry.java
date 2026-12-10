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
            if (location.equalsIgnoreCase(item.getLocation())) {
                found = true;
                item.displayDetails();
            }
        }

        if (!found) {
            System.out.println("Inga sökresultat.");
        }
    }

    private void initializeItems() {
        items.add(new Clothing("Levi's tröja", "Biblioteket", "L"));
        items.add(new Clothing( "Carhartt mössa", "Entrén", "M"));
        items.add(new Electronics("Blå iPhone (15)", "Herrarnas omklädningsrum", "Apple"));
        items.add(new Electronics("Laptop (TravelMate TMP216)", "Cafét", "Acer"));
    }
}