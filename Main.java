import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input       = new Scanner(System.in);
        BunaManager manager = new BunaManager();

        while (true) {

            System.out.println("\n===  Buna House MENU ===");
            System.out.println("1.  Register BunaMaker");
            System.out.println("2.  Register Customer");
            System.out.println("3.  Show All People");
            System.out.println("4.  Place Order");
            System.out.println("5.  Show All Orders");
            System.out.println("6.  Mark Order as Ready");
            System.out.println("7.  Search Person by Name");
            System.out.println("8.  Show Stats");
            System.out.println("9.  Exit");
            System.out.println("10. Show Daily Earnings");
            System.out.println("11. Print Customer Receipt");

            System.out.print("Choose option: ");

            int choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {

                System.out.print("Enter name: ");
                String name = input.nextLine();

                System.out.print("Enter age: ");
                int age = input.nextInt();
                input.nextLine();

                System.out.print("Enter Buna house name: ");
                String bunaPlace = input.nextLine();

                System.out.print("Enter coffee skill: ");
                String skill = input.nextLine();

                BunaMaker bunaMaker =
                        new BunaMaker(name, age, bunaPlace, skill);
                manager.addMan(bunaMaker);
                System.out.println("BunaMaker registered successfully!");

            } else if (choice == 2) {

                System.out.print("Enter name: ");
                String name = input.nextLine();

                System.out.print("Enter age: ");
                int age = input.nextInt();
                input.nextLine();

                System.out.print("Enter Buna house name: ");
                String bunaPlace = input.nextLine();

                System.out.print("Enter favorite coffee: ");
                String favoriteCoffee = input.nextLine();

                Customer customer =
                        new Customer(name, age, bunaPlace, favoriteCoffee);
                manager.addMan(customer);
                System.out.println("Customer registered successfully!");

            } else if (choice == 3) {

                manager.showMan();

            } else if (choice == 4) {

                System.out.print("Enter customer name: ");
                String customerName = input.nextLine();

                System.out.print("Enter BunaMaker name: ");
                String bunaMakerName = input.nextLine();

                System.out.print("Enter coffee type: ");
                String coffeeType = input.nextLine();

                System.out.print("Enter price (ETB): ");
                double price = input.nextDouble();
                input.nextLine();

                manager.placeOrder(customerName, bunaMakerName, coffeeType, price);

            } else if (choice == 5) {

                manager.showOrders();

            } else if (choice == 6) {

                System.out.print("Enter customer name: ");
                String customerName = input.nextLine();
                manager.markOrderReady(customerName);

            } else if (choice == 7) {

                System.out.print("Enter name to search: ");
                String name = input.nextLine();
                manager.findByName(name);

            } else if (choice == 8) {

                manager.showStats();

            } else if (choice == 9) {

                System.out.println("Program ended. Betam ameseginalehu! ☕");
                break;

            } else if (choice == 10) {

                manager.showDailyEarnings();

            } else if (choice == 11) {

                System.out.print("Enter customer name: ");
                String customerName = input.nextLine();
                manager.printReceipt(customerName);

            } else {

                System.out.println("Invalid option.");
            }
        }

        input.close();
    }
}