public class Customer extends Human {

    private String favoriteCoffee;

    public Customer(String name,
                    int age,
                    String bunaPlace,
                    String favoriteCoffee) {

        super(name, age, bunaPlace);
        this.favoriteCoffee = favoriteCoffee;
    }

    public String getFavoriteCoffee() { return favoriteCoffee; }

    public void setFavoriteCoffee(String favoriteCoffee) {
        if (favoriteCoffee != null &&
                !favoriteCoffee.isEmpty()) {
            this.favoriteCoffee = favoriteCoffee;
        }
    }

    @Override
    public void printInformation() {
        System.out.println("=== Customer Information ===");
        super.printMereja();
        System.out.println("Favorite Coffee: " + favoriteCoffee);
    }
}