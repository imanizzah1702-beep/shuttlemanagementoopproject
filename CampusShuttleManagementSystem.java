
import java.util.ArrayList;
import java.util.Scanner;

public class CampusShuttleManagementSystem {

    // ArrayLists
    static ArrayList<Shuttle> shuttleList = new ArrayList<>();
    static ArrayList<Timetable> timetableList = new ArrayList<>();
    static ArrayList<PassengerTrip> tripList = new ArrayList<>();

    // Scanner
    static Scanner input = new Scanner(System.in);

    // Main
    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n==================================");
            System.out.println(" CAMPUS SHUTTLE BUS MANAGEMENT");
            System.out.println("==================================");
            System.out.println("1. Manage Shuttle Records");
            System.out.println("2. Manage Timetable");
            System.out.println("3. Manage Passenger Trips");
            System.out.println("4. Environmental Calculations");
            System.out.println("5. Generate Summary Report");
            System.out.println("6. Exit");
            System.out.println("==================================");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    manageShuttle();
                    break;

                case 2:
                    System.out.println("Timetable Management Selected");
                    break;

                case 3:
                    System.out.println("Passenger Trip Management Selected");
                    break;

                case 4:
                    environmentalCalculations();
                    break;

                case 5:
                    System.out.println("Summary Report Selected");
                    break;

                case 6:
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 6);

    }

    // Shuttle management menu
    public static void manageShuttle() {

        int choice;

        do {
            System.out.println("\n===== SHUTTLE MANAGEMENT =====");
            System.out.println("1. Add Shuttle");
            System.out.println("2. Display All Shuttles");
            System.out.println("3. Search Shuttle");
            System.out.println("4. Update Shuttle");
            System.out.println("5. Delete Shuttle");
            System.out.println("6. Back to Main Menu");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    addShuttle();
                    break;

                case 2:
                    displayAllShuttles();
                    break;

                case 3:
                    searchShuttle();
                    break;

                case 4:
                    updateShuttle();
                    break;

                case 5:
                    deleteShuttle();
                    break;

                case 6:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

    }

    // Add new shuttle
    public static void addShuttle() {

        System.out.println("\n===== ADD NEW SHUTTLE =====");

        System.out.print("Enter Shuttle ID: ");
        String id = input.next();

        System.out.print("Enter Plate Number: ");
        String plate = input.next();

        System.out.print("Enter Shuttle Capacity: ");
        int capacity = input.nextInt();

        System.out.print("Enter Fuel Rate (L/100km): ");
        double fuelRate = input.nextDouble();

        System.out.println("\nSelect Shuttle Type:");
        System.out.println("1. Diesel");
        System.out.println("2. Hybrid");

        System.out.print("Enter choice: ");
        int type = input.nextInt();

        if (type == 1) {

            DieselShuttle diesel = new DieselShuttle(
                    id, plate, capacity, fuelRate);

            shuttleList.add(diesel);

            System.out.println("Diesel Shuttle added successfully!");

        } else if (type == 2) {

            HybridShuttle hybrid = new HybridShuttle(
                    id, plate, capacity, fuelRate);

            shuttleList.add(hybrid);

            System.out.println("Hybrid Shuttle added successfully!");

        } else {

            System.out.println("Invalid shuttle type!");
        }
    }

    //displaying all shuttle
    public static void displayAllShuttles() {
        System.out.println("\n===== ALL SHUTTLE RECORDS =====");
        if (shuttleList.isEmpty()) {
            System.out.println("No shuttle records found.");
        } else {
            for (Shuttle shuttle : shuttleList) {
                shuttle.displayDetails();
                System.out.println("-------------------------");
            }
        }
    }
    //searching shuttle

    // Search shuttle by ID
    public static void searchShuttle() {

        System.out.println("\n===== SEARCH SHUTTLE =====");

        System.out.print("Enter Shuttle ID to search: ");
        String searchID = input.next();

        boolean found = false;

        for (Shuttle shuttle : shuttleList) {

            if (shuttle.getShuttleID().equalsIgnoreCase(searchID)) {

                shuttle.displayDetails();

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Shuttle not found!");
        }
    }

    //update shuttle
    public static void updateShuttle() {
        System.out.println("\n====== UPDATE SHUTTLE ======");
        System.out.println("Enter Shuttle ID to update: ");
        String searchId = input.next();
        boolean found = false;
        for (Shuttle shuttle : shuttleList) {
            if (shuttle.getShuttleID().equalsIgnoreCase(searchId)) {
                System.out.println("\nShuttle found !!\n");
                shuttle.displayDetails();

                System.out.println("\nEnter new Plate Number: ");
                String newPlate = input.next();

                System.out.println("Enter new Capacity: ");
                int newCapacity = input.nextInt();

                System.out.println("Enter new Fuel Rate: ");
                double newFuelRate = input.nextDouble();

                shuttle.setPlateNumber(newPlate);
                shuttle.setCapacity(newCapacity);
                shuttle.setFuelRate(newFuelRate);

                System.out.println("\nShuttle updated successfully!!!");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Shuttle not found!");
        }
    }
    public static void deleteShuttle(){
        System.out.println("\n====== DELETE SHUTTLE ======");
        System.out.println("Enter Shuttle ID to delete: ");
        String deleteID = input.next();
        boolean found = false;
        for (int i = 0; i < shuttleList.size(); i++){
            if (shuttleList.get(i).getShuttleID().equalsIgnoreCase(deleteID)){
                shuttleList.remove(i);
                System.out.println("\nShuttle deleted successfully!!");
                found = true;
                break;
            }
        }
        if (!found){
            System.out.println("Shuttle not Found!!");
        }
    }

    // Environmental Calculations
    public static void environmentalCalculations() {

        System.out.println("\n===== ENVIRONMENTAL CALCULATIONS =====");

        if (tripList.isEmpty()) {
            System.out.println("No passenger trip records available.");
            return;
        }

        double totalFuelUsed = 0;
        double totalPassengers = 0;

        for (PassengerTrip trip : tripList) {

            Shuttle selectedShuttle = null;

            // Find shuttle based on Shuttle ID
            for (Shuttle shuttle : shuttleList) {

                if (shuttle.getShuttleID().equalsIgnoreCase(trip.getShuttleID())) {
                    selectedShuttle = shuttle;
                    break;
                }
            }

            if (selectedShuttle == null) {
                System.out.println("Shuttle not found for Trip ID: " + trip.getTripID());
                continue;
            }

            // Get trip information
            double distance = trip.getDistance();
            int passengerCount = trip.getPassengerCount();
            int capacity = selectedShuttle.getCapacity();

            // Calculate fuel used
            double fuelUsed = selectedShuttle.calculateFuelUsed(distance);

            // Calculate fuel per passenger
            double fuelPerPassenger = 0;

            if (passengerCount > 0) {
                fuelPerPassenger = fuelUsed / passengerCount;
            }

            // Calculate occupancy rate
            double occupancyRate = 0;

            if (capacity > 0) {
                occupancyRate = ((double) passengerCount / capacity) * 100;
            }

            // Display calculation results
            System.out.println("\n--------------------------------");
            System.out.println("Trip ID: " + trip.getTripID());
            System.out.println("Shuttle ID: " + trip.getShuttleID());
            System.out.println("Distance: " + distance + " km");
            System.out.println("Passenger Count: " + passengerCount);
            System.out.println("Shuttle Capacity: " + capacity);

            System.out.printf("Fuel Used: %.2f L%n", fuelUsed);
            System.out.printf("Fuel per Passenger: %.4f L/passenger%n", fuelPerPassenger);
            System.out.printf("Occupancy Rate: %.2f%%%n", occupancyRate);

            totalFuelUsed += fuelUsed;
            totalPassengers += passengerCount;
        }

        // Display overall summary
        System.out.println("\n===== ENVIRONMENTAL SUMMARY =====");

        System.out.printf("Total Fuel Used: %.2f L%n", totalFuelUsed);
        System.out.println("Total Passengers: " + (int) totalPassengers);

        if (totalPassengers > 0) {
            double averageFuelPerPassenger = totalFuelUsed / totalPassengers;

            System.out.printf("Average Fuel per Passenger: %.4f L/passenger%n",
                    averageFuelPerPassenger);
        } else {
            System.out.println("Average Fuel per Passenger: Not available");
        }
    }




