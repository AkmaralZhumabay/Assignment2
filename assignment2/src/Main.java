public class Main {
    public static void main(String[] args) {
        //creating driver objects
        Driver driver1 = new Driver("Alina Rinatkyzy", "24865");
        Driver driver2 = new Driver("Erzhan Tynyshbai", "13795");

        //creating vehicle objects
        Car myCar = new Car("Chevrolet", 2019, 4, "Biofuel");
        Motorcycle myBike = new Motorcycle("Ural", 2024, true);
        Truck myTruck = new Truck("Volvo", 2023, 12, 6);

        //creating array of Vehicle objects
        Vehicle[] vehicles = new Vehicle[3];
        vehicles[0] = myCar;
        vehicles[1] = myBike;
        vehicles[2] = myTruck;
        System.out.println("=== VEHICLE MANAGEMENT SYSTEM ===\n");

        //loop through array and call methods
        for (int i = 0; i < vehicles.length; i++) {
            System.out.println("Vehicle " + (i+1) + ":");

            vehicles[i].startEngine();
            vehicles[i].displayInfo();
            vehicles[i].stopEngine();
            System.out.println();
        }

        //displaying driver information
        System.out.println("=== DRIVER INFORMATION ===");
        driver1.displayDriverInfo();
        driver2.displayDriverInfo();

        //showing specific vehicle details
        System.out.println("\n=== DETAILED VEHICLE INFO ===");
        System.out.println("Car Details:");
        ((Car)vehicles[0]).displayCarInfo(); //car type

        System.out.println("\nMotorcycle Details:");
        ((Motorcycle)vehicles[1]).displayMotorcycleInfo(); //motorcycle info

        System.out.println("\nTruck Details:");
        ((Truck)vehicles[2]).displayTruckInfo(); //truck type
    }
}