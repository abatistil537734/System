package G14;

public class Ride {

    private Passenger passenger;
    private Driver driver;
    private String pickup;
    private String dropoff;
    private double fare;

    public Ride(Passenger passenger, Driver driver,
                String pickup, String dropoff,
                double fare) {

        this.passenger = passenger;
        this.driver = driver;
        this.pickup = pickup;
        this.dropoff = dropoff;
        this.fare = fare;
    }

    public void displayRide() {

        System.out.println("\n===== RIDE DETAILS =====");
        System.out.println("Passenger: " + passenger.getName());
        System.out.println("Driver: " + driver.getName());
        System.out.println("Vehicle: " + driver.getVehicle());
        System.out.println("Pickup: " + pickup);
        System.out.println("Dropoff: " + dropoff);
        System.out.println("Fare: PHP " + fare);
    }
}
