public class UpiPayment implements Payment {
    private double amount;
    private String currency;
    private String status;

    public UpiPayment(double amount, String currency, String status) {
        this.amount = amount;
        this.currency = currency;
        this.status = status;
    }
     public void processPayment(double amount) {
        // Implement UPI payment processing logic here
        System.out.println("Processing UPI payment of " + amount + " " + currency);
        // Update status after processing
        status = "Processed";
    }
    public double getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public String getStatus() {
        return status;
    }
}