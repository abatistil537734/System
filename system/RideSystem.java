package G14;

import java.util.*;

public class RideSystem {

    private ArrayList<Driver> drivers;
    private RideHistory history;
    private Graph graph;
    private Scanner sc;

    public RideSystem() {

        sc = new Scanner(System.in);

        history = new RideHistory();

        drivers = new ArrayList<>();

        drivers.add(new Driver("Monkey D. Dragon", "Toyota Vios", "Matina"));
        drivers.add(new Driver("Gol D.Roger", "SUV", "Bajada"));
        drivers.add(new Driver("Portgas D. Ace", "Van", "SM Lanang"));
        drivers.add(new Driver("Monkey D. Luffy", "Motorcyle", "Roxas"));
        drivers.add(new Driver("Rocks D. Xebec", "Honda Civic", "UM Bolton"));
        drivers.add(new Driver("Marshall D. Teach", "Toyota Prius", "UM Matina"));
        drivers.add(new Driver("Davy D. Jones", "Honda Accord", "SM Ecoland"));
        
        
        graph = new Graph();
        graph.addEdge("Matina Crossing", "Roxas", 6);
        graph.addEdge("Matina Crossing", "SM Ecoland", 4);
        graph.addEdge("Matina Crossing", "UM Matina", 4);
        graph.addEdge("Matina Crossing", "UM Bolton", 5);
        graph.addEdge("Matina Crossing", "Bajada", 7);
        
        graph.addEdge("Roxas", "SM Lanang", 5);
        graph.addEdge("Roxas", "Bajada", 5);
        graph.addEdge("Roxas", "SM Ecoland", 5);
        graph.addEdge("Roxas", "Roxas", 5);
        graph.addEdge("Roxas", "Matina Crossing", 5);
        
        graph.addEdge("UM Matina", "UM Bolton", 4);
        graph.addEdge("UM Matina", "Matina Crossing", 4);
        graph.addEdge("UM Matina", "UM Matina", 4);
        graph.addEdge("UM Matina", "Bajada", 4);
        graph.addEdge("UM Matina", "Roxas", 4);
        
        graph.addEdge("SM Lanang", "SM Ecoland", 3);
        graph.addEdge("SM Lanang", "Roxas", 3);
        graph.addEdge("SM Lanang", "Matina Crossing", 3);
        graph.addEdge("SM Lanang", "Bajada", 3);
        graph.addEdge("SM Lanang", "SM Lanang", 3);   
        
        graph.addEdge("UM Bolton", "SM Ecoland", 3);
        graph.addEdge("UM Bolton", "Roxas", 3);
        graph.addEdge("UM Bolton", "Matina Crossing", 3);
        graph.addEdge("UM Bolton", "Bajada", 3);
        graph.addEdge("UM Bolton", "SM Lanang", 3);
        
        graph.addEdge("Bajada", "SM Ecoland", 3);
        graph.addEdge("Bajada", "Roxas", 3);
        graph.addEdge("Bajada", "Matina Crossing", 3);
        graph.addEdge("Bajada", "Bajada", 3);
        graph.addEdge("Bajada", "SM Lanang", 3);
        
        graph.addEdge("SM Ecoland", "SM Ecoland", 3);
        graph.addEdge("SM Ecoland", "Roxas", 3);
        graph.addEdge("SM Ecoland", "Matina Crossing", 3);
        graph.addEdge("SM Ecoland", "Bajada", 3);
        graph.addEdge("SM Ecoland", "SM Lanang", 3);
        
        
        
        
        
    }

    public void bookRide() {

        sc.nextLine();

        System.out.print("\nEnter Passenger Name: ");
        String name = sc.nextLine();

        Passenger passenger = new Passenger(name);

        System.out.print("Pickup Location: ");
        String pickup = sc.nextLine();

        System.out.print("Dropoff Location: ");
        String dropoff = sc.nextLine();

        Driver assignedDriver = null;

        for(Driver d : drivers) {

            if(d.isAvailable()) {
                assignedDriver = d;
                d.setAvailable(false);
                break;
            }
        }

        if(assignedDriver == null) {

            System.out.println("\nNo Available Drivers.");
            return;
        }

        System.out.println("\nSearching nearest driver...");

        System.out.println("\nDriver Found:");
        System.out.println("Name: " + assignedDriver.getName());
        System.out.println("Vehicle: "
                + assignedDriver.getVehicle());

        Dijkstra.shortestPath(graph, pickup, dropoff);

        double fare = FareCalculator.calculateFare(8);

        System.out.println("Estimated Fare: PHP " + fare);

        Ride ride = new Ride(passenger,
                assignedDriver,
                pickup,
                dropoff,
                fare);

        history.addRide(ride);

        System.out.println("\nRide Successfully Booked.");
    }

    public void viewDrivers() {

        System.out.println("\n===== DRIVERS =====");

        for(Driver d : drivers) {

            System.out.println("Name: " + d.getName());
            System.out.println("Vehicle: " + d.getVehicle());
            System.out.println("Location: " + d.getLocation());
            System.out.println("Rating: " + d.getRating());
            System.out.println();
        }
    }

    public void viewRideHistory() {
        history.displayHistory();
    }

    public void estimateFare() {

        System.out.print("\nEnter Distance (km): ");
        int dist = sc.nextInt();

        double fare = FareCalculator.calculateFare(dist);

        System.out.println("Estimated Fare: PHP " + fare);
    }

    public void showTraffic() {
        TrafficManager.showTrafficStatus();
    }

    public void adminPanel() {

        Admin admin = new Admin();
        admin.generateReport();
    }
}
