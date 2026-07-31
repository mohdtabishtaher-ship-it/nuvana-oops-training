public class bikeride extends ride {
    private static final double BASE_FARE = 3.0; // Base fare for bike ride
    private static final double COST_PER_KM = 0.5; // Cost per kilometer
    private static final double COST_PER_MINUTE = 0.2; // Cost per minute

    private final double distancekm;
    private final int timeInMinutes;

    public bikeride(int rideId, String customerName, double distancekm, int timeInMinutes) {
        super(rideId, customerName, distancekm, timeInMinutes);
        this.distancekm = distancekm;
        this.timeInMinutes = timeInMinutes;
    }

    @Override
    public double calculateFare() {
        return BASE_FARE + (COST_PER_KM * distancekm) + (COST_PER_MINUTE * timeInMinutes);
    }
}