public class Main {
    public static void main(String[] args) {

        Clothing jacket = new Clothing("white Jacket", "Entrance", "L");
        Clothing jacketB = new Clothing("Black Jacket", "Entrance", "M");
        Electronics phone = new Electronics("Phone", "Library", "Apple");
        Electronics phone2 = new Electronics("Phone", "Library", "Samsung");

        System.out.println("Klädesplagg: " + jacket.getName()
                + ", plats: " + jacket.getLocation()
                + ", storlek: " + jacket.getSize());

        System.out.println("Klädesplagg: " + jacketB.getName()
                + ", plats: " + jacketB.getLocation()
                + ", storlek: " + jacketB.getSize());

        System.out.println("Elektronik: " + phone.getName()
                + ", plats: " + phone.getLocation()
                + ", märke: " + phone.getBrand());


        System.out.println("Elektronik: " + phone2.getName()
                + ", plats: " + phone2.getLocation()
                + ", märke: " + phone2.getBrand());

    }
}