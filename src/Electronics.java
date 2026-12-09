public class Electronics extends LostItem {
    private String brand;

    public Electronics(int id, String name, String location, String brand) {
        super(id, name, location);
        this.brand = brand;
    }

    public String getBrand() {
        return brand;
    }
}
