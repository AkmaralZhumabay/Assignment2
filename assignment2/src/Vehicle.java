public abstract class Vehicle {
    //protected fields so subclasses can access them
    protected String brand;
    protected int year;

    //constructor
    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public abstract void startEngine();
    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Brand: " + brand + ", Year: " + year);
    }
}