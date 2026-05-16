package G14;

public class FareCalculator {

    public static double calculateFare(int distance) {

        double baseFare = 40;
        double perKm = 10;

        return baseFare + (distance * perKm);
    }
}
