public class Main {
    public static void main(String[] args) {
        Payment upiPayment = new UpiPayment(100.0, "INR", "Success");
        Payment creditCardPayment = new CreditCardPayment(200.0, "USD", "Pending");

        System.out.println("UPI Payment:");
        System.out.println("Amount: " + upiPayment.getAmount());
        System.out.println("Currency: " + upiPayment.getCurrency());
        System.out.println("Status: " + upiPayment.getStatus());

        System.out.println("\nCredit Card Payment:");
        System.out.println("Amount: " + creditCardPayment.getAmount());
        System.out.println("Currency: " + creditCardPayment.getCurrency());
        System.out.println("Status: " + creditCardPayment.getStatus());
    }
}