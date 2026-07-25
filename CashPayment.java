public class CashPayment implements Payment {
    private double amount;
    private String currency;
    private String status;

    public CashPayment(double amount, String currency, String status) {
        this.amount = amount;
        this.currency = currency;
        this.status = status;
    }
    public void processPayment(double amount) {
        // Implement cash payment processing logic here
        System.out.println("Processing cash payment of " + amount + " " + currency);
        // Update status after processing
        status = "Processed";
    }
    public double getAmount() {
        return amount;
    }

    public String   getCurrency() {
        return currency;
    }

    public String getStatus() {
        return status;
    }
}
