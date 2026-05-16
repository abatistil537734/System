package G14;

public class Driver {

    private String name;
    private String vehicle;
    private String location;
    private boolean available;
    private double rating;

    public Driver(String name, String vehicle, String location) {
        this.name = name;
        this.vehicle = vehicle;
        this.location = location;
        this.available = true;
        this.rating = 5.0;
    }

    public String getName() {
        return name;
    }

    public String getVehicle() {
        return vehicle;
    }

    public String getLocation() {
        return location;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public double getRating() {
        return rating;
    }
}
