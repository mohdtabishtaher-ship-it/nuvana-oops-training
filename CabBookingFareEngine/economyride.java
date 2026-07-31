public class economyride extends ride {
    private static final double BASE_FARE = 5.0; // Base fare for economy ride
    private static final double COST_PER_KM = 1.0; // Cost per kilometer
    private static final double COST_PER_MINUTE = 0.5; // Cost per minute

    private final double distancekm;
    private final int timeInMinutes;

    public economyride(int rideId, String customerName, double distancekm, int timeInMinutes) {
        super(rideId, customerName, distancekm, timeInMinutes);
        this.distancekm = distancekm;
        this.timeInMinutes = timeInMinutes;
    }

    @Override
    public double calculateFare() {
        return BASE_FARE + (COST_PER_KM * distancekm) + (COST_PER_MINUTE * timeInMinutes);
    }
   
}