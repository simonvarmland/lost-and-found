public abstract class LostItem {
    private static int nextId = 1;
    private final int id;
    private String name;
    private String location;

    public LostItem(String name, String location) {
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
}