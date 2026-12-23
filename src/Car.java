public class Car extends Vehicle {
    private final int doors;
    private final String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        if (doors <= 0 || fuelType == null || fuelType.isBlank()) {
            throw new IllegalArgumentException("Car needs positive doors and a fuel type.");
        }
        this.doors = doors;
        this.fuelType = fuelType.trim();
    }

    @Override
    public void startEngine() {
        System.out.println("Car " + brand + ": engine started.");
    }

    @Override
    public void stopEngine() {
        System.out.println("Car " + brand + ": engine stopped.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Doors: " + doors + " | Fuel: " + fuelType);
    }
}
