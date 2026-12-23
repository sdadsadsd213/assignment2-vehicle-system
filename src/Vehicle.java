public abstract class Vehicle {
    protected final String brand;
    private final int year;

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

}
