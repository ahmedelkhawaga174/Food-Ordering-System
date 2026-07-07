public class CardPayment extends Payment {

    public CardPayment() {
        super("Card");
    }

    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " EGP using Card.");
    }
}