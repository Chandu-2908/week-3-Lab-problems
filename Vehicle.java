
public class Vehicle {
    private String vehicleId;
    private String brand;
    private String model;
    private double rentPerDay;
    private boolean isAvailable;

    private static int totalVehicles = 0;
    private static double totalRevenue = 0;
    private static String companyName = "Default Rentals";
    private static int totalRentalDays = 0;
    private static int vehicleCounter = 0;

    public Vehicle(String brand, String model, double rentPerDay) {
        this.brand = brand;
        this.model = model;
        this.rentPerDay = rentPerDay;
        this.isAvailable = true;
        this.vehicleId = generateVehicleId();
        totalVehicles++;
    }

    public double rentVehicle(int days) {
        if (!isAvailable) {
            System.out.println("Vehicle " + vehicleId + " is not available.");
            return 0;
        }
        double rent = calculateRent(days);
        isAvailable = false;
        System.out.println(brand + " " + model + " rented for " + days + " days. Rent: " + rent);
        return rent;
    }

    public void returnVehicle() {
        if (isAvailable) {
            System.out.println("Vehicle " + vehicleId + " was not rented.");
        } else {
            isAvailable = true;
            System.out.println("Vehicle " + vehicleId + " has been returned.");
        }
    }

    public double calculateRent(int days) {
        double amount = rentPerDay * days;
        totalRevenue += amount;
        totalRentalDays += days;
        return amount;
    }

    public void displayVehicleInfo() {
        System.out.println("-----------------------------------");
        System.out.println("Vehicle ID    : " + vehicleId);
        System.out.println("Brand         : " + brand);
        System.out.println("Model         : " + model);
        System.out.println("Rent per Day  : " + rentPerDay);
        System.out.println("Available     : " + (isAvailable ? "Yes" : "No"));
        System.out.println("-----------------------------------");
    }

    public static void setCompanyName(String name) {
        companyName = name;
    }

    public static double getTotalRevenue() {
        return totalRevenue;
    }

    public static double getAverageRentPerDay() {
        if (totalRentalDays == 0) return 0;
        return totalRevenue / totalRentalDays;
    }

    public static void displayCompanyStats() {
        System.out.println("========== " + companyName + " ==========");
        System.out.println("Total Vehicles     : " + totalVehicles);
        System.out.println("Total Revenue      : " + totalRevenue);
        System.out.println("Total Rental Days  : " + totalRentalDays);
        System.out.println("Avg Rent per Day   : " + getAverageRentPerDay());
        System.out.println("====================================");
    }

    private static String generateVehicleId() {
        vehicleCounter++;
        return String.format("VEH%03d", vehicleCounter);
    }

    public static void main(String[] args) {
        setCompanyName("Speedy Rentals");

        Vehicle[] vehicles = new Vehicle[3];
        vehicles[0] = new Vehicle("Toyota", "Corolla", 1000);
        vehicles[1] = new Vehicle("Honda", "Civic", 1200);
        vehicles[2] = new Vehicle("Ford", "Focus", 900);

        vehicles[0].rentVehicle(3);
        vehicles[1].rentVehicle(2);
        vehicles[0].returnVehicle();
        vehicles[2].rentVehicle(5);

        for (int i = 0; i < vehicles.length; i++) {
            vehicles[i].displayVehicleInfo();
        }

        Vehicle.displayCompanyStats();
    }
}
