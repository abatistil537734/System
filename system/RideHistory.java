package G14;

import java.util.ArrayList;

public class RideHistory {

    private ArrayList<Ride> rides;

    public RideHistory() {
        rides = new ArrayList<>();
    }

    public void addRide(Ride ride) {
        rides.add(ride);
    }

    public void displayHistory() {

        if(rides.isEmpty()) {
            System.out.println("\nNo Ride History.");
            return;
        }

        for(Ride ride : rides) {
            ride.displayRide();
        }
    }
}
