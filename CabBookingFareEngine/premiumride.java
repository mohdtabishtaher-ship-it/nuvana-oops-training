public class premiumride extends ride {
    private final double distancekm;
    private final int timeInMinutes;

    public premiumride(int rideId, String customerName, double distancekm, int timeInMinutes) {
        super(rideId, customerName, distancekm, timeInMinutes);
        this.distancekm = distancekm;
        this.timeInMinutes = timeInMinutes;
    }
    @Override
    public double calculateFare() {
        double baseFare = 10.0; // Base fare for premium ride
        double costPerKm = 2.0; // Cost per kilometer
        double costPerMinute = 1.0; // Cost per minute

        return baseFare + (costPerKm * this.distancekm) + (costPerMinute * this.timeInMinutes);
    }
    
}