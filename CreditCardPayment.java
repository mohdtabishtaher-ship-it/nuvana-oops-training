public class CreditCardPayment implements Payment {
    private double amount;
    private String currency;
    private String status;

    public CreditCardPayment(double amount, String currency, String status) {
        this.amount = amount;
        this.currency = currency;
        this.status = status;
    }
public void processPayment(double amount) {
        // Implement credit card payment processing logic here
        System.out.println("Processing credit card payment of " + amount + " " + currency);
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

