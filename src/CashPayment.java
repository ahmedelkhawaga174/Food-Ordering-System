public class CashPayment extends Payment {

    public CashPayment() {
        super("Cash");
    }

    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " EGP using Cash.");
    }
}