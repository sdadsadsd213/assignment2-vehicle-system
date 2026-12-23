public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Honda", 2021, false);
        Truck truck = new Truck("Volvo", 2023, 18.5, 3);
        ElectricCar electricCar = new ElectricCar("Hyundai", 2024, 4, 77.4);

        // The same driver object is assigned to three vehicles (aggregation).
        Driver sharedDriver = new Driver("Arman Sadykov", "DL-1001");
        car.assignDriver(sharedDriver);
        motorcycle.assignDriver(sharedDriver);
        electricCar.assignDriver(sharedDriver);

        // The truck creates and contains its own dedicated driver.
        truck.assignDriver("Dana Karimova", "DL-1002");

        Vehicle[] vehicles = {car, motorcycle, truck, electricCar};

        System.out.println("=== VEHICLE MANAGEMENT SYSTEM ===");
        for (Vehicle vehicle : vehicles) {
            if (vehicle == null) {
                continue;
            }
            System.out.println();
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
            vehicle.displayDriverInfo();
        }

        System.out.println();
        System.out.println("=== ASSOCIATION CHECK ===");
        System.out.println("Car and motorcycle share a driver: "
                + (car.getDriver() == motorcycle.getDriver()));
        System.out.println("Truck has a separate driver: "
                + (truck.getDriver() != sharedDriver));
        System.out.println("Vehicles processed: " + vehicles.length);
    }
}
