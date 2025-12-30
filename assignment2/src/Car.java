public class Car extends Vehicle {
    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        this.doors = doors;
        this.fuelType = fuelType;
    }

    public void startEngine() {
        System.out.println("Car engine starting...");
    }

    public void stopEngine() {
        System.out.println("Car engine stopping...");
    }

    //additional method for Car
    public void displayCarInfo() {
        displayInfo(); // Call parent method
        System.out.println("Doors: " + doors + ", Fuel: " + fuelType);
    }
}