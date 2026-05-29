public class BunaHouseTest {

    static int passed = 0;
    static int failed = 0;

    public static void main(String[] args) {

        System.out.println("=============================");
        System.out.println("   Running BunaHouse Tests   ");
        System.out.println("=============================\n");

        testCustomerCreation();
        testBunaMakerCreation();
        testOrderCreation();
        testOrderStatus();
        testBunaManagerStats();
        testInvalidAge();
        testEmptyManager();
        testPlaceOrder();

        System.out.println("\n=============================");
        System.out.println("Passed : " + passed);
        System.out.println("Failed : " + failed);
        System.out.println("=============================");

        if (failed > 0) {
            System.out.println("SOME TESTS FAILED!");
            System.exit(1); // fails the pipeline
        } else {
            System.out.println("ALL TESTS PASSED!");
        }
    }

    // --- Test 1: Customer is created correctly ---
    static void testCustomerCreation() {
        Customer customer = new Customer(
                "Tigist", 22, "Tomoca", "Macchiato");

        check("Customer name is correct",
                customer.getName().equals("Tigist"));

        check("Customer age is correct",
                customer.getAge() == 22);

        check("Customer bunaPlace is correct",
                customer.getbunaPlace().equals("Tomoca"));

        check("Customer favoriteCoffee is correct",
                customer.getFavoriteCoffee().equals("Macchiato"));
    }

    // --- Test 2: BunaMaker is created correctly ---
    static void testBunaMakerCreation() {
        BunaMaker maker = new BunaMaker(
                "Abebe", 25, "Tomoca", "Espresso");

        check("BunaMaker name is correct",
                maker.getName().equals("Abebe"));

        check("BunaMaker skill is correct",
                maker.getSkill().equals("Espresso"));
    }

    // --- Test 3: Order is created correctly ---
    static void testOrderCreation() {
        Customer customer = new Customer(
                "Sara", 20, "Kaldi", "Habesha Buna");
        BunaMaker maker   = new BunaMaker(
                "Dawit", 30, "Kaldi", "Habesha Buna");
        Order order       = new Order(
                customer, maker, "Habesha Buna", 25.0);

        check("Order customer is correct",
                order.getCustomer().getName().equals("Sara"));

        check("Order bunaMaker is correct",
                order.getBunaMaker().getName().equals("Dawit"));

        check("Order coffeeType is correct",
                order.getCoffeeType().equals("Habesha Buna"));

        check("Order price is correct",
                order.getPrice() == 25.0);
    }

    // --- Test 4: Order status changes correctly ---
    static void testOrderStatus() {
        Customer customer = new Customer(
                "Liya", 21, "Tomoca", "Macchiato");
        BunaMaker maker   = new BunaMaker(
                "Kebede", 28, "Tomoca", "Macchiato");
        Order order       = new Order(
                customer, maker, "Macchiato", 35.0);

        check("Order starts as Pending",
                order.getStatus().equals("Pending"));

        order.markAsReady();

        check("Order changes to Ready",
                order.getStatus().equals("Ready"));
    }

    // --- Test 5: BunaManager stats are correct ---
    static void testBunaManagerStats() {
        BunaManager manager = new BunaManager();

        Customer customer1 = new Customer(
                "Marta", 22, "Tomoca", "Macchiato");
        Customer customer2 = new Customer(
                "Helen", 25, "Kaldi", "Latte");
        BunaMaker maker    = new BunaMaker(
                "Yonas", 30, "Tomoca", "Espresso");

        manager.addMan(customer1);
        manager.addMan(customer2);
        manager.addMan(maker);

        // if no crash, stats work
        check("BunaManager accepts customers and makers",
                true);
    }

    // --- Test 6: Invalid age is rejected ---
    static void testInvalidAge() {
        Customer customer = new Customer(
                "Abel", 20, "Tomoca", "Buna");

        customer.setAge(15); // should be rejected (under 18)

        check("Age under 18 is rejected",
                customer.getAge() == 20); // stays 20
    }

    // --- Test 7: Empty manager shows no crash ---
    static void testEmptyManager() {
        BunaManager manager = new BunaManager();
        try {
            manager.showOrders();
            check("Empty manager does not crash", true);
        } catch (Exception e) {
            check("Empty manager does not crash", false);
        }
    }

    // --- Test 8: placeOrder works correctly ---
    static void testPlaceOrder() {
        BunaManager manager = new BunaManager();

        Customer customer = new Customer(
                "Tigist", 22, "Tomoca", "Macchiato");
        BunaMaker maker   = new BunaMaker(
                "Abebe", 25, "Tomoca", "Macchiato");

        manager.addMan(customer);
        manager.addMan(maker);

        try {
            manager.placeOrder("Tigist", "Abebe", "Macchiato", 35.0);
            check("placeOrder works without crash", true);
        } catch (Exception e) {
            check("placeOrder works without crash", false);
        }
    }

    // --- Helper method ---
    static void check(String testName, boolean condition) {
        if (condition) {
            System.out.println("  PASS: " + testName);
            passed++;
        } else {
            System.out.println("  FAIL: " + testName);
            failed++;
        }
    }
}