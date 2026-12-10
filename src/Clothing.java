public class Clothing extends LostItem {
    private String size;

    public Clothing(String name, String location, String size) {
        super(name, location);
        this.size = size;
    }
    public String getSize() {
        return size;
    }

    @Override
    public void displayDetails() {
        System.out.println(
                "ID: " + getId() +
                        ", Namn: " + getName() +
                        ", Fyndplats: " + getLocation() +
                        ", Storlek: " + getSize());
    }
}
