public class ElectricCar extends Car {
    private final double batteryCapacity;

    public ElectricCar(String brand, int year, int doors, double batteryCapacity) {
        super(brand, year, doors, "Electric");
        if (!Double.isFinite(batteryCapacity) || batteryCapacity <= 0) {
            throw new IllegalArgumentException("Battery capacity must be positive.");
        }
        this.batteryCapacity = batteryCapacity;
    }

    @Override
    public void startEngine() {
        System.out.println("Electric car " + brand + ": electric motor activated.");
    }

    @Override
    public void stopEngine() {
        System.out.println("Electric car " + brand + ": electric motor deactivated.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Battery: " + batteryCapacity + " kWh");
    }
}
