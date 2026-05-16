package G14;

import java.util.PriorityQueue;

public class PriorityDriverQueue {

    private PriorityQueue<Driver> drivers;

    public PriorityDriverQueue() {

        drivers = new PriorityQueue<>(
                (a, b) -> a.getLocation().compareTo(b.getLocation()));
    }

    public void addDriver(Driver driver) {
        drivers.add(driver);
    }

    public Driver getNearestDriver() {
        return drivers.poll();
    }
}
