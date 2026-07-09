public class ValuPayment extends Payment {

    public ValuPayment() {
        super("Valu Installments");
    }

    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount +
                " EGP using Valu Installments.");
    }
}