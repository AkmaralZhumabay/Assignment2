public class Driver {
    //private fields
    private String name;
    private String licenseNumber;
    //constructor
    public Driver(String name, String licenseNumber) {
        this.name = name;
        this.licenseNumber = licenseNumber;
    }

    //method to display driver info
    public void displayDriverInfo() {
        System.out.println("Driver: " + name + " (License: " + licenseNumber + ")");
    }
    //getter methods
    public String getName() {
        return name;
    }
    public String getLicenseNumber() {
        return licenseNumber;
    }
}