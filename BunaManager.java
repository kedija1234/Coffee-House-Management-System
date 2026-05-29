import java.util.ArrayList;

public class BunaManager {

    private ArrayList<Human> people = new ArrayList<>();
    private ArrayList<Order> orders = new ArrayList<>();

    public void addMan(BunaMaker bunaMaker) {
        people.add(bunaMaker);
    }

    public void addMan(Customer customer) {
        people.add(customer);
    }

    public void showMan() {
        if (people.isEmpty()) {
            System.out.println("There is no data");
            return;
        }
        for (Human person : people) {
            System.out.println("☕☕☕☕☕☕☕");
            person.printInformation();
        }
    }

    public void placeOrder(String customerName,
                           String bunaMakerName,
                           String coffeeType,
                           double price) {

        Customer foundCustomer   = null;
        BunaMaker foundBunaMaker = null;

        for (Human person : people) {

            if (person instanceof Customer
                    && person.getName().equalsIgnoreCase(customerName)) {
                foundCustomer = (Customer) person;
            }

            if (person instanceof BunaMaker
                    && person.getName().equalsIgnoreCase(bunaMakerName)) {
                foundBunaMaker = (BunaMaker) person;
            }
        }

        if (foundCustomer == null) {
            System.out.println("Customer not found: " + customerName);
            return;
        }

        if (foundBunaMaker == null) {
            System.out.println("BunaMaker not found: " + bunaMakerName);
            return;
        }

        Order order = new Order(foundCustomer, foundBunaMaker, coffeeType, price);
        orders.add(order);
        foundBunaMaker.prepareCoffee();
        System.out.println("Order placed successfully!");
    }

    public void showOrders() {
        if (orders.isEmpty()) {
            System.out.println("No orders yet.");
            return;
        }
        for (Order order : orders) {
            System.out.println("☕☕☕☕☕☕☕");
            order.printOrder();
        }
    }

    public void markOrderReady(String customerName) {
        for (Order order : orders) {
            if (order.getCustomer().getName()
                    .equalsIgnoreCase(customerName)
                    && order.getStatus().equals("Pending")) {

                order.markAsReady();
                System.out.println("Order for "
                        + customerName + " marked as Ready!");
                return;
            }
        }
        System.out.println("No pending order found for: " + customerName);
    }

    public void findByName(String name) {
        boolean found = false;
        for (Human person : people) {
            if (person.getName().equalsIgnoreCase(name)) {
                person.printInformation();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No person found with name: " + name);
        }
    }

    public void showStats() {
        int customerCount  = 0;
        int bunaMakerCount = 0;

        for (Human person : people) {
            if (person instanceof Customer)  customerCount++;
            if (person instanceof BunaMaker) bunaMakerCount++;
        }

        System.out.println("===== Buna House Stats =====");
        System.out.println("Total Customers  : " + customerCount);
        System.out.println("Total BunaMakers : " + bunaMakerCount);
        System.out.println("Total Orders     : " + orders.size());
    }

    public void showDailyEarnings() {
        double total = 0;
        for (Order order : orders) {
            total += order.getPrice();
        }
        System.out.println("===== Daily Earnings =====");
        System.out.println("Total Orders  : " + orders.size());
        System.out.println("Total Earnings: " + total + " ETB");
    }

    public void printReceipt(String customerName) {
        boolean found = false;
        for (Order order : orders) {
            if (order.getCustomer().getName()
                    .equalsIgnoreCase(customerName)) {
                order.generateReceipt();
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("No order found for: " + customerName);
        }
    }
}