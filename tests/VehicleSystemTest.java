import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class VehicleSystemTest {
    private static int passed;

    public static void main(String[] args) {
        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Honda", 2021, false);
        Truck truck = new Truck("Volvo", 2023, 18.5, 3);
        ElectricCar electric = new ElectricCar("Hyundai", 2024, 4, 77.4);

        checkVehicle(car, "Car Toyota: engine started.",
                "Car Toyota: engine stopped.", "Doors: 4 | Fuel: Petrol", 2022);
        checkVehicle(motorcycle, "Motorcycle Honda: engine started.",
                "Motorcycle Honda: engine stopped.", "Sidecar: No", 2021);
        checkVehicle(truck, "Truck Volvo: diesel engine started.",
                "Truck Volvo: diesel engine stopped.", "Capacity: 18.5 tonnes | Axles: 3", 2023);
        checkVehicle(electric, "Electric car Hyundai: electric motor activated.",
                "Electric car Hyundai: electric motor deactivated.", "Battery: 77.4 kWh", 2024);
        check(electric instanceof Car && electric instanceof Vehicle, "Indirect inheritance");
        check(capture(car::displayDriverInfo).contains("Not assigned"), "Unassigned driver handled safely");
        Driver shared = new Driver("Arman Sadykov", "DL-1001");
        car.assignDriver(shared);
        motorcycle.assignDriver(shared);
        check(car.getDriver() == motorcycle.getDriver(), "Shared driver identity");
        check(capture(car::displayDriverInfo).contains("DL-1001"), "Driver information");
        truck.assignDriver("Dana Karimova", "DL-1002");
        check(truck.getDriver() != shared, "Dedicated driver identity");
        check(capture(truck::displayDriverInfo).contains("DL-1002"), "Dedicated driver information");
        expectInvalid(() -> car.assignDriver((Driver) null), "Null driver rejected");
        expectInvalid(() -> new Car(" ", 2022, 4, "Petrol"), "Blank brand rejected");
        expectInvalid(() -> new Truck("Volvo", 2023, Double.NaN, 3), "Invalid capacity rejected");
        expectInvalid(() -> new Driver("Arman", ""), "Blank license rejected");

        Vehicle[] vehicles = {car, motorcycle, truck, electric, null};
        int processed = 0;
        for (Vehicle v : vehicles) {
            if (v != null) {
                String output = capture(() -> {
                    v.startEngine();
                    v.displayInfo();
                    v.stopEngine();
                    v.displayDriverInfo();
                });
                check(output.contains("Brand:"), "Polymorphic array element " + processed);
                processed++;
            }
        }
        check(processed == 4, "Vehicle array supports mixed types");
        System.out.println("All " + passed + " checks passed.");
    }

    private static void checkVehicle(Vehicle vehicle, String start, String stop, String detail, int year) {
        check(vehicle.getYear() == year, "Constructor chain");
        String result = capture(() -> {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
        });
        check(result.contains(start), "Start override");
        check(result.contains(stop), "Stop override");
        check(result.contains("Year: " + year) && result.contains(detail), "Display info");
    }

    private static String capture(Runnable action) {
        PrintStream original = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (PrintStream temporary = new PrintStream(buffer)) {
            System.setOut(temporary);
            action.run();
        } finally {
            System.setOut(original);
        }
        return buffer.toString();
    }

    private static void check(boolean condition, String description) {
        if (!condition) {
            throw new AssertionError(description);
        }
        passed++;
    }

    private static void expectInvalid(Runnable action, String description) {
        try {
            action.run();
        } catch (IllegalArgumentException e) {
            passed++;
            return;
        }
        throw new AssertionError(description);
    }
}
