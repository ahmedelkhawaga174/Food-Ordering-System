import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Create customer
        System.out.print("Enter your name: ");
        String name = input.nextLine();

        System.out.print("Enter your phone number: ");
        String phone = input.nextLine();

        Customer customer = new Customer(name, phone);

        // Create menu
        Menu menu = new Menu();

        // Show menu
        menu.showMenu();

        // Take order
        while (true) {
            System.out.print("Enter item ID (0 to finish): ");
            int id = input.nextInt();

            if (id == 0)
                break;

            MenuItem item = menu.getItemById(id);

            if (item != null) {
                customer.getOrder().addItem(item);
            } else {
                System.out.println("Invalid item ID.");
            }
        }

        // Choose payment
        while (true) {

            System.out.println("\nChoose Payment Method");
            System.out.println("1. Cash");
            System.out.println("2. Card");

            int choice = input.nextInt();

            if (choice == 1) {
                customer.getOrder().setPayment(new CashPayment());
                break;
            } else if (choice == 2) {
                customer.getOrder().setPayment(new CardPayment());
                break;
            } else {
                System.out.println("Invalid choice! Please enter 1 or 2.");
            }
        }

        // Print receipt
        System.out.println("\n===== Customer Information =====");
        System.out.println("Name : " + customer.getName());
        System.out.println("Phone: " + customer.getPhoneNumber());
        System.out.println();

        customer.getOrder().printOrder();

        // Send notification
        Notification notification;

        while (true) {

            System.out.println("\nChoose Notification Method");
            System.out.println("1. Email");
            System.out.println("2. SMS");

            int choice = input.nextInt();

            if (choice == 1) {
                notification = new EmailNotification();
                break;
            } else if (choice == 2) {
                notification = new SMSNotification();
                break;
            } else {
                System.out.println("Invalid choice! Please enter 1 or 2.");
            }
        }

        notification.send(customer);
        input.close();
    }
}