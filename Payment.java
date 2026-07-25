public interface Payment {
    void processPayment(double amount);
    double getAmount();
    String getCurrency();
    String getStatus();
}