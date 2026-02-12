class Vehicle {
    private String vehicleId;
    private String brand;
    private String model;
    private double rentPerDay;
    private boolean isAvailable;

    private int totalDaysRented;

    private static int totalVehicles = 0;
    private static double totalRevenue = 0;
    private static String companyName = "";
    private static int rentalDays = 0;

    public Vehicle(String vehicleId, String brand, String model, double rentPerDay) {
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.model = model;
        this.rentPerDay = rentPerDay;
        this.isAvailable = true;
        this.totalDaysRented = 0;
        totalVehicles++;
    }

    public void rentVehicle(int days) {
        if (isAvailable && days > 0) {
            double rent = calculateRent(days);
            isAvailable = false;
            totalDaysRented += days;
            rentalDays += days;
        } else {
            System.out.println("Vehicle " + vehicleId + " is not available for rent.");
        }
    }

    public void returnVehicle() {
        isAvailable = true;
    }

    private double calculateRent(int days) {
        double rent = rentPerDay * days;
        totalRevenue += rent;
        return rent;
    }

    public void displayVehicleInfo() {
        System.out.println("Vehicle ID: " + vehicleId);
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Rent Per Day: " + rentPerDay);
        System.out.println("Available: " + (isAvailable ? "Yes" : "No"));
        System.out.println("Total Days Rented: " + totalDaysRented);
    }

    public static void setCompanyName(String name) {
        companyName = name;
    }

    public static double getTotalRevenue() {
        return totalRevenue;
    }

    public static double getAverageRentPerDay() {
        if (rentalDays == 0) return 0;
        return totalRevenue / rentalDays;
    }

    public static void displayCompanyStats() {
        System.out.println("Company Name: " + companyName);
        System.out.println("Total Vehicles: " + totalVehicles);
        System.out.println("Total Revenue: " + totalRevenue);
        System.out.println("Total Rental Days: " + rentalDays);
        System.out.println("Average Rent Per Day: " + getAverageRentPerDay());
    }
}

public class VehicleRentalSystem {
    public static void main(String[] args) {
        Vehicle.setCompanyName("Swift Rentals");

        Vehicle v1 = new Vehicle("V001", "Toyota", "Camry", 50);
        Vehicle v2 = new Vehicle("V002", "Honda", "Civic", 45);
        Vehicle v3 = new Vehicle("V003", "Ford", "Focus", 40);

        v1.rentVehicle(3);
        v2.rentVehicle(2);
        v1.returnVehicle();
        v3.rentVehicle(5);

        System.out.println("\n--- Vehicle Information ---");
        v1.displayVehicleInfo();
        System.out.println();
        v2.displayVehicleInfo();
        System.out.println();
        v3.displayVehicleInfo();

        System.out.println("\n--- Company Statistics ---");
        Vehicle.displayCompanyStats();
    }
}
