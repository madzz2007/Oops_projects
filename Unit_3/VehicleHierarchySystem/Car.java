class Car extends Vehicle implements VehicleOperations {

    private int seats;

    public Car(String brand, int speed, int seats) {
        super(brand, speed);
        this.seats = seats;
    }

    public void start() {
        System.out.println(brand + " Car is Starting...");
    }

    public void stop() {
        System.out.println(brand + " Car is Stopping...");
    }

    public void calculateMileage() {
        System.out.println("Mileage: 18 km/l");
    }

    public void displayDetails() {
        System.out.println("Vehicle Type: Car");
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);
        System.out.println("Seats: " + seats);
    }
}