public class Order {

    private Customer customer;
    private BunaMaker bunaMaker;
    private String coffeeType;
    private String status;
    private double price;

    public Order(Customer customer,
                 BunaMaker bunaMaker,
                 String coffeeType,
                 double price) {

        this.customer   = customer;
        this.bunaMaker  = bunaMaker;
        this.coffeeType = coffeeType;
        this.status     = "Pending";
        this.price      = price;
    }

    public Customer getCustomer()   { return customer; }
    public BunaMaker getBunaMaker() { return bunaMaker; }
    public String getCoffeeType()   { return coffeeType; }
    public String getStatus()       { return status; }
    public double getPrice()        { return price; }

    public void markAsReady() {
        this.status = "Ready";
    }

    public void printOrder() {
        System.out.println("--- Order ---");
        System.out.println("Customer : " + customer.getName());
        System.out.println("BunaMaker: " + bunaMaker.getName());
        System.out.println("Coffee   : " + coffeeType);
        System.out.println("Price    : " + price + " ETB");
        System.out.println("Status   : " + status);
    }

    public void generateReceipt() {
        System.out.println("================================");
        System.out.println("       BUNA HOUSE RECEIPT       ");
        System.out.println("================================");
        System.out.println("Customer  : " + customer.getName());
        System.out.println("BunaMaker : " + bunaMaker.getName());
        System.out.println("Coffee    : " + coffeeType);
        System.out.println("Price     : " + price + " ETB");
        System.out.println("Status    : " + status);
        System.out.println("--------------------------------");
        System.out.println("  Thank you for visiting us!  ");
        System.out.println("     Betam ameseginalehu! ☕   ");
        System.out.println("================================");
    }
}