public class Electronics extends LostItem {
    private String brand;

    public Electronics(String name, String location, String brand) {
        super(name, location);
        this.brand = brand;
    }

    public String getBrand() {

        return brand;
    }

    @Override
    public void displayDetails() {
        System.out.println(
                "ID: " + getId() +
                        ", Namn: " + getName() +
                        ", Fyndplats: " + getLocation() +
                        ", Märke: " + getBrand());
    }
}
