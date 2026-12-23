public class Driver {
    private final String name;
    private final String licenseNumber;

    public Driver(String name, String licenseNumber) {
        if (name == null || name.isBlank()
                || licenseNumber == null || licenseNumber.isBlank()) {
            throw new IllegalArgumentException("Driver name and license cannot be blank.");
        }
        this.name = name.trim();
        this.licenseNumber = licenseNumber.trim();
    }

    public void displayDriverInfo() {
        System.out.println("Driver: " + name + " | License: " + licenseNumber);
    }
}
