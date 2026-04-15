import java.util.Scanner;

// ================== VEHICLE INTERFACE ==================
interface Vehicle {
    String getName();
    int getPricePerDay();
}

// ================== VEHICLES ==================
class Car implements Vehicle {
    public String getName() { return "Car"; }
    public int getPricePerDay() { return 1000; }
}

class Bike implements Vehicle {
    public String getName() { return "Bike"; }
    public int getPricePerDay() { return 300; }
}

class Auto implements Vehicle {
    public String getName() { return "Auto"; }
    public int getPricePerDay() { return 500; }
}

// ================== FACTORY ==================
class VehicleFactory {
    public static Vehicle getVehicle(String type) {
        if (type.equalsIgnoreCase("car")) return new Car();
        if (type.equalsIgnoreCase("bike")) return new Bike();
        if (type.equalsIgnoreCase("auto")) return new Auto();
        return null;
    }
}

// ================== SERVICE ==================
class RentalService {
    public String rent(Vehicle v, int days) {
        int total = v.getPricePerDay() * days;
        return "\nBooking Confirmed!" +
               "\nVehicle: " + v.getName() +
               "\nDays: " + days +
               "\nTotal Cost: $" + total;
    }
}

// ================== THREAD ==================
class BookingThread extends Thread {
    private Vehicle vehicle;
    private int days;
    private RentalService service;

    BookingThread(Vehicle v, int d, RentalService s) {
        this.vehicle = v;
        this.days = d;
        this.service = s;
    }

    public void run() {
        try {
            System.out.println(" Processing booking...");
            Thread.sleep(2000); // simulate delay

            String result = service.rent(vehicle, days);
            System.out.println(result);

        } catch (InterruptedException e) {
            System.out.println(" Booking failed");
        }
    }
}

// ================== MAIN ==================
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        RentalService service = new RentalService();

        System.out.println("===== VEHICLE RENTAL SYSTEM =====");
        System.out.println("Available: Car / Bike / Auto");

        System.out.print("Enter vehicle type: ");
        String type = sc.nextLine();

        Vehicle v = VehicleFactory.getVehicle(type);

        if (v == null) {
            System.out.println("Invalid vehicle type");
            return;
        }

        System.out.print("Enter number of days: ");
        int days = sc.nextInt();

        // Start thread
        BookingThread thread = new BookingThread(v, days, service);
        thread.start();
    }
} 
