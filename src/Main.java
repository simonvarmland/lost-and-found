public class Main {
    public static void main(String[] args) {
        ConsoleMenu menu = new ConsoleMenu();
        menu.start();

        Clothing jacket = new Clothing("White Jacket", "Entrance", "L");
        Clothing jacketB = new Clothing("Black Jacket", "Entrance", "M");
        Electronics phone = new Electronics("Phone", "Library", "Apple");
        Electronics phone2 = new Electronics("Phone", "Library", "Samsung");

        LostItem[] items = {
                jacket,
                jacketB,
                phone,
                phone2
        };

        for (LostItem item : items) {
            item.displayDetails();
        }

    }
}