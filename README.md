# Assignment 2 — Vehicle Management System

## A. Project Overview

A Java console application that models different vehicles, their drivers and their common operations. The purpose is to demonstrate inheritance, abstraction, constructor chaining, method overriding, encapsulation, and object relationships. A heterogeneous array of the abstract type `Vehicle` allows the same loop to operate on cars, motorcycles, trucks and electric cars.

The demonstration uses fictional driver and vehicle sample data. There is no database or external dependency.

## B. Class Hierarchy and Analysis

| Class | Responsibility | Fields and behavior |
|---|---|---|
| `Vehicle` (abstract) | Defines the common vehicle contract | `brand`, `year`, `driver`; abstract `startEngine()` and `stopEngine()`; concrete `displayInfo()` |
| `Car extends Vehicle` | Models a passenger car | `doors`, `fuelType`; car-specific engine messages and details |
| `Motorcycle extends Vehicle` | Models a motorcycle | `hasSidecar`; motorcycle-specific engine messages and details |
| `Truck extends Vehicle` | Models a truck | `capacity` (tonnes), `numAxles`; truck-specific engine messages and details |
| `ElectricCar extends Car` | Bonus: models an electric car | `batteryCapacity` (kWh); electric motor behavior |
| `Driver` | Stores driver identity | `name`, `licenseNumber`; `displayDriverInfo()` |
| `Main` | Runs the console demonstration | Creates vehicles and drivers, fills a `Vehicle[]`, loops through the objects and verifies sharing |

![UML class diagram](docs/uml-diagram.png)

### Inheritance, overriding and abstraction

`Vehicle` is abstract because a generic vehicle does not specify exactly how its engine operates. It declares two abstract methods, so concrete subclasses must supply implementations. The common constructor and `displayInfo()` method avoid duplicating shared brand and year logic. Car, Motorcycle and Truck directly extend Vehicle and call `super(brand, year)` in their constructors. ElectricCar directly extends Car and indirectly extends Vehicle: its constructor calls Car's constructor, which in turn calls Vehicle's constructor.

Each subclass overrides `startEngine()`, `stopEngine()` and `displayInfo()`. In `displayInfo()`, it first calls `super.displayInfo()` and then prints its own details. The `@Override` annotation makes the intent explicit and allows the compiler to detect mismatched method signatures. In Main, the array is declared as `Vehicle[]`, but Java selects each object's overridden method at runtime. This demonstrates polymorphism: identical method calls yield class-specific behavior.

### Access modifiers and constructor chaining

- `public`: constructors and methods used by callers.
- `protected`: the final `brand` field is accessible to subclasses, which use it in their engine messages. In Java, protected also permits access in the same package.
- `private`: `year`, `driver`, subclass-specific fields and Driver fields are hidden from direct external access. The year is exposed through `getYear()`.
- Default (package-private): `getDriver()` has no access modifier. It is available within the same package for identity comparisons in Main and tests, without making it part of the public interface.
- `final`: stable intrinsic vehicle attributes and driver identity fields cannot be reassigned after construction.

Constructors validate nonblank text and appropriate positive numbers. Shared fields are initialized by the superclass through `super(...)` before the subclass-specific fields are assigned.

### Composition and aggregation

Vehicle contains a private reference to a Driver (a HAS-A relationship). Two assignment styles demonstrate the intended distinction:

- `truck.assignDriver("Dana Karimova", "DL-1002")` creates a dedicated Driver internally, modeling composition-style ownership.
- `car.assignDriver(sharedDriver)`, `motorcycle.assignDriver(sharedDriver)` and `electricCar.assignDriver(sharedDriver)` use the same independently created Driver object, modeling aggregation and shared references.

The driver is optional until assignment; `displayDriverInfo()` handles a missing driver safely, and the demonstration assigns a driver to every vehicle. Java references alone do not impose exclusive lifetime ownership: the UML shows a shared aggregation association for the general relationship, while the dedicated creation method illustrates the composition-style case. Main checks driver identity with `==`, not by comparing names.

## C. Instructions to Compile and Run

Install a JDK (Java 11 or later; verified with Java 21). From the repository root:

```bash
cd src
javac *.java
java Main
```

To compile separately from the source folder and run tests (Git Bash/macOS/Linux), start from the repository root:

```bash
mkdir -p out
javac -d out src/*.java tests/*.java
java -cp out Main
java -cp out VehicleSystemTest
```

No Maven, external packages or database are required.

## D. Program Output

The program creates four vehicles and two drivers, processes all four through the same Vehicle array, and prints the result of the shared-driver and separate-driver checks.

![Visual capture of program and test output](docs/screenshots/program-output.png)

The image is a rendered capture of the actual console transcripts, available as [program-output.txt](docs/program-output.txt) and [test-output.txt](docs/test-output.txt).

## Testing and Results

The dependency-free `VehicleSystemTest` class verifies constructors, overridden start/stop messages, class-specific information, direct and indirect inheritance, shared driver object identity, dedicated driver information, null/missing driver handling, invalid inputs and the mixed-type vehicle array.

| Test area | Expected behavior | Result |
|---|---|---|
| Subclass constructors and overrides | Correct inherited year, start/stop messages and attributes | Pass |
| ElectricCar | Is both Car and Vehicle; electric motor messages and battery detail | Pass |
| Driver association | Shared identity is true; dedicated driver is a separate object | Pass |
| Validation | Missing driver is displayed safely; invalid inputs rejected | Pass |
| Vehicle array | Four different objects processed; null entry skipped | Pass |

**Execution result:** all 31 checks passed on Java 21.

## E. Reflection

Inheritance simplifies the design because Vehicle owns the common data and defines the common operations once. The subclasses focus only on their specific characteristics. Method overriding allows each vehicle to provide appropriate messages and extra information without changing the structure of the array-processing loop. ElectricCar also shows that inheritance can be extended beyond one level without repeating all the common code.

A design challenge is choosing which members should be protected and which should remain private. Protected brand is convenient for subclass-specific engine messages, while private fields retain stronger control of object state. Package-private getDriver provides the functionality needed for local identity checks without adding another public method. Another consideration is the difference between a dedicated driver and a driver shared by multiple vehicles; the separate assignment methods make the intended relationships explicit.

## Repository Structure and Git Workflow

```text
assignment2-vehicle-system/
├── src/
│   ├── Vehicle.java
│   ├── Car.java
│   ├── Motorcycle.java
│   ├── Truck.java
│   ├── ElectricCar.java
│   ├── Driver.java
│   └── Main.java
├── tests/
│   └── VehicleSystemTest.java
├── docs/
│   ├── screenshots/
│   │   └── program-output.png
│   ├── uml-diagram.png
│   ├── uml-diagram.dot
│   ├── program-output.txt
│   └── test-output.txt
├── README.md
└── .gitignore
```

| Branch | Purpose |
|---|---|
| `main` | Integrated working release |
| `feature/vehicle` | Abstract superclass and subclasses |
| `feature/driver` | Driver model and associations |
| `feature/main` | Main program, array processing and tests |
| `feature/docs` | Report, diagram and execution evidence |

The feature branches are merged into main with separate merge commits to preserve the development stages. Compiled class files and IDE configuration are ignored; the versioned files contain source code, documentation and test evidence.
