public class Motorcycle extends Vehicle {
    private boolean hasSidecar;
    //constructor
    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    public void startEngine() {
        System.out.println("Motorcycle engine starting...");
    }
    public void stopEngine() {
        System.out.println("Motorcycle engine stopping...");
    }
    public void displayMotorcycleInfo() {
        displayInfo();
        System.out.println("Has sidecar: " + hasSidecar);
    }
}
