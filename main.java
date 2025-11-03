public class Main {
    public static void main(String[] args) {
        Payment creditCard = new CreditCardPayment();
        creditCard.processPayment();

        PayPalPayment paypal = new PayPalPayment();
        paypal.processPayment();
        paypal.refund();
    }
}