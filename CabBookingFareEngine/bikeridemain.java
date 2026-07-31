public  class bikeridemain {
    public static void main(String[] args) {
        // Create a bike ride instance
        bikeride bikeRide = new bikeride(1, "John Doe", 10.0, 15);
        bikeRide.printreceipt();

        // Create an economy ride instance
        economyride economyRide = new economyride(2, "Jane Smith", 8.0, 20);
        economyRide.printreceipt();

        // Create a premium ride instance
        premiumride premiumRide = new premiumride(3, "Alice Johnson", 12.0, 25);
        premiumRide.printreceipt();
    }
}