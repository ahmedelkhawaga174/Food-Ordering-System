import java.util.ArrayList;

public class Order
{
    private ArrayList<MenuItem> items = new ArrayList<>();
    private double totalPrice=0;
    private Payment payment;
    public void setPayment(Payment payment) {
        this.payment = payment;
    }
    public void addItem(MenuItem item) {
        items.add(item);
    }
    public double calculateTotal() {

        totalPrice = 0;   // Reset first

        for (MenuItem item : items) {
            totalPrice += item.getPrice();
        }

        return totalPrice;
    }
    public void printOrder() {

        System.out.println("===== Order =====");

        for (MenuItem item : items) {
            System.out.println(item.getName()
                    + " - "
                    + item.getPrice() + " EGP");
        }

        double total = calculateTotal();


        if (payment != null) {
            payment.pay(total);
        }

        System.out.println("Total = " + total + " EGP");
    }

}
