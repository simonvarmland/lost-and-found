public class Main {
    public static void main(String[] args) {

        Clothing jacket = new Clothing(1, "white Jacket", "Entrance", "L");
        Clothing jacketB = new Clothing(2, "Black Jacket", "Entrance", "M");
        Electronics phone = new Electronics(3, "Phone", "Library", "Apple");
        Electronics phone2 = new Electronics(4, "Phone", "Library", "Samsung");

        System.out.println(jacket.getName() + " " + jacket.getLocation() + " " + jacket.getSize());
        System.out.println(jacketB.getName() + " " + jacketB.getLocation() + " " + jacketB.getSize());


        System.out.println(phone.getName() + " " + phone.getLocation() + " " + phone.getBrand());
        System.out.println(phone2.getName() + " " + phone2.getLocation() + " " + phone2.getBrand());

    }
}