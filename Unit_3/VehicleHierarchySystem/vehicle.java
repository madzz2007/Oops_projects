class Vehicle {
    protected String brand;
    protected int speed;
    static int vehicleCount = 0;

    public Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
        vehicleCount++;
    }

    public final void showCategory() {
        System.out.println("Category: Transport Vehicle");
    }

    public static void showVehicleCount() {
        System.out.println("Total Vehicles Created: " + vehicleCount);
    }
}