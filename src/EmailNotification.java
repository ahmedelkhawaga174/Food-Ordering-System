public class EmailNotification implements Notification {

    @Override
    public void send(Customer customer) {
        System.out.println("================================");
        System.out.println("Email Notification");
        System.out.println("Dear " + customer.getName() + ",");
        System.out.println("Your food order has been placed successfully.");
        System.out.println("================================");
    }
}