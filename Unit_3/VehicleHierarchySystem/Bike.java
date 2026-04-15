class Bike extends Vehicle implements VehicleOperations {

    private boolean helmetRequired;

    public Bike(String brand, int speed, boolean helmetRequired) {
        super(brand, speed);
        this.helmetRequired = helmetRequired;
    }

    public void start() {
        System.out.println(brand + " Bike is Starting...");
    }

    public void stop() {
        System.out.println(brand + " Bike is Stopping...");
    }

    public void calculateMileage() {
        System.out.println("Mileage: 45 km/l");
    }

    public void displayDetails() {
        System.out.println("Vehicle Type: Bike");
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);
        System.out.println("Helmet Required: " + helmetRequired);
    }
}