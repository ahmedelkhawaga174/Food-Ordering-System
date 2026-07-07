public class SMSNotification implements Notification {

    @Override
    public void send(Customer customer) {
        System.out.println("================================");
        System.out.println("SMS Notification");
        System.out.println("Dear " + customer.getName() + ",");
        System.out.println("Your order is confirmed.");
        System.out.println("================================");
    }
}