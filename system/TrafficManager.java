package G14;

import java.util.Random;

public class TrafficManager {

    public static void showTrafficStatus() {

        String[] status = {
                "Light Traffic",
                "Moderate Traffic",
                "Heavy Traffic"
        };

        Random rand = new Random();

        System.out.println("\nTraffic Status: "
                + status[rand.nextInt(status.length)]);
    }
}
