public class Main {
    public static void main(String[] args) {
       LostItemRegistry registry = new LostItemRegistry();
       ConsoleMenu menu =  new ConsoleMenu(registry);
       menu.start();
    }
}