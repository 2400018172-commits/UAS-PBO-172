public class Ramuan extends Item {
    public Ramuan(String name, double price) {
        super(name, price);
    }

    @Override
    public void displayInfo() {
        System.out.println(getName() + " Harga " + (int) getPrice() + " koin");
    }
}
