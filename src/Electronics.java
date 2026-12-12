public class Electronics extends LostItem {
    private String brand;

    public Electronics(String name, String location, String brand) {
        super(name, location);

        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("Ogiltigt märke.");
        }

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
