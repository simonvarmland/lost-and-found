public abstract class LostItem {
    private static int nextId = 1;
    private final int id;
    private String name;
    private String location;

    public LostItem(String name, String location) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Ogiltigt namn.");
        }

        if (location == null || location.isBlank()) {
            throw new IllegalArgumentException("Ogiltig fyndplats.");
        }

        this.id = nextId++;
        this.name = name;
        this.location = location;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public boolean setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }

        this.name = name;
        return true;
    }

    public boolean setLocation(String location) {
        if (location == null || location.trim().isEmpty()) {
            return false;
        }

        this.location = location;
        return true;
    }

    public abstract void displayDetails();
}