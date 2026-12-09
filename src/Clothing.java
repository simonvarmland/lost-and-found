public class Clothing extends LostItem {
    private String size;

    public Clothing(String name, String location, String size) {
        super(name, location);
        this.size = size;
    }
    public String getSize() {
        return size;
    }
}
