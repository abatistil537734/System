package G14;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        RideSystem system = new RideSystem();
        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n========= MAIN MENU =========");
            System.out.println("1. Book Ride");
            System.out.println("2. View Drivers");
            System.out.println("3. View Ride History");
            System.out.println("4. Fare Estimator");
            System.out.println("5. Traffic Status");
            System.out.println("6. Admin Panel");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch(choice) {

                case 1:
                    system.bookRide();
                    break;

                case 2:
                    system.viewDrivers();
                    break;

                case 3:
                    system.viewRideHistory();
                    break;

                case 4:
                    system.estimateFare();
                    break;

                case 5:
                    system.showTraffic();
                    break;

                case 6:
                    system.adminPanel();
                    break;

                case 7:
                    System.out.println("Thank you for using the system.");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while(choice != 7);

        sc.close();
    }
}
