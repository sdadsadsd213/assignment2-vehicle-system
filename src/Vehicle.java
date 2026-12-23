public abstract class Vehicle {
    protected final String brand;
    private final int year;
    private Driver driver;

    public Vehicle(String brand, int year) {
        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("Brand cannot be blank.");
        }
        if (year <= 0) {
            throw new IllegalArgumentException("Year must be positive.");
        }
        this.brand = brand.trim();
        this.year = year;
    }

    public abstract void startEngine();
    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Brand: " + brand + " | Year: " + year);
    }

    public int getYear() {
        return year;
    }

    // Aggregation: an existing driver can be shared by several vehicles.
    public void assignDriver(Driver driver) {
        if (driver == null) {
            throw new IllegalArgumentException("Driver cannot be null.");
        }
        this.driver = driver;
    }

    // Composition-style ownership: create a dedicated driver inside this vehicle.
    public void assignDriver(String name, String licenseNumber) {
        this.driver = new Driver(name, licenseNumber);
    }

    // Package-private: intended for other classes in this package, including tests.
    Driver getDriver() {
        return driver;
    }

    public void displayDriverInfo() {
        if (driver == null) {
            System.out.println("Driver: Not assigned");
        } else {
            driver.displayDriverInfo();
        }
    }
}
