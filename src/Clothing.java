public class Clothing extends LostItem {
    private String size;

    public Clothing(int id, String name, String location, String size) {
        super(id, name, location);
        this.size = size;
    }
    public String getSize() {
        return size;
    }
}
