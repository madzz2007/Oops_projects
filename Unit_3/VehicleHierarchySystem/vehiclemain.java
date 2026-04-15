import java.util.Scanner;

public class VehicleMain {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        System.out.println("1. Car");
        System.out.println("2. Bike");
        System.out.print("Enter Choice: ");
        int choice = s.nextInt();
        s.nextLine();

        System.out.print("Enter Brand: ");
        String brand = s.nextLine();

        System.out.print("Enter Speed: ");
        int speed = s.nextInt();

        VehicleOperations v;

        if (choice == 1) {
            System.out.print("Enter Number of Seats: ");
            int seats = s.nextInt();
            v = new Car(brand, speed, seats);
        } else {
            System.out.print("Helmet Required (true/false): ");
            boolean helmet = s.nextBoolean();
            v = new Bike(brand, speed, helmet);
        }

        v.start();
        v.calculateMileage();
        v.stop();

        Vehicle.showVehicleCount();

        s.close();
    }
}