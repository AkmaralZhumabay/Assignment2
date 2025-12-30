public class Truck extends Vehicle {
    private double capacity;
    private int numAxles;
    //constructor
    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    public void startEngine() {
        System.out.println("Truck engine starting...");
    }

    public void stopEngine() {
        System.out.println("Truck engine stopping...");
    }
    public void displayTruckInfo() {
        displayInfo();
        System.out.println("Capacity: " + capacity + " tons, Axles: " + numAxles);
    }
}
