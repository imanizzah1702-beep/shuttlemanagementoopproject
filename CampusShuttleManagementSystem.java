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
            input.nextLine();

            switch (choice) {

                case 1:
                    manageShuttle();
                    break;

                case 2:
                    Timetablemanager.manageTimetable();
                    break;

                case 3:
                    managePassengerTrips();
                    break;

                case 4:
                    environmentalCalculations();
                    break;

                case 5:
                    generateSummaryReport();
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
        String id = input.nextLine();

        System.out.print("Enter Plate Number: ");
        String plate = input.nextLine();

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

    
    // ==========================================
    // PASSENGER TRIP MANAGEMENT
    // ==========================================
    
    public static void managePassengerTrips() {
    
        int choice;
    
        do {
            System.out.println("\n===== PASSENGER TRIP MANAGEMENT =====");
            System.out.println("1. Add Passenger Trip");
            System.out.println("2. Display All Passenger Trips");
            System.out.println("3. Search Passenger Trip");
            System.out.println("4. Update Passenger Trip");
            System.out.println("5. Delete Passenger Trip");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter your choice: ");
    
            choice = input.nextInt();
            input.nextLine();
    
            switch (choice) {
    
                case 1:
                    addPassengerTrip();
                    break;
    
                case 2:
                    displayAllPassengerTrips();
                    break;
    
                case 3:
                    searchPassengerTrip();
                    break;
    
                case 4:
                    updatePassengerTrip();
                    break;
    
                case 5:
                    deletePassengerTrip();
                    break;
    
                case 0:
                    System.out.println("Returning to Main Menu...");
                    break;
    
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
    
        } while (choice != 0);
    }
    
    
    // ==========================================
    // 1. ADD PASSENGER TRIP
    // ==========================================
    
    public static void addPassengerTrip() {
    
        System.out.println("\n===== ADD PASSENGER TRIP =====");
    
        System.out.print("Enter Trip ID: ");
        String tripID = input.nextLine();
    
        // Check duplicate Trip ID
        for (PassengerTrip trip : tripList) {
            if (trip.getTripID().equalsIgnoreCase(tripID)) {
                System.out.println("Trip ID already exists!");
                return;
            }
        }
    
        System.out.print("Enter Shuttle ID: ");
        String shuttleID = input.nextLine();
    
        System.out.print("Enter Distance (km): ");
        double distance = input.nextDouble();
    
        System.out.print("Enter Passenger Count: ");
        int passengerCount = input.nextInt();
        input.nextLine();
    
        PassengerTrip newTrip = new PassengerTrip(
            tripID, shuttleID, distance, passengerCount
        );
    
        tripList.add(newTrip);
    
        System.out.println("Passenger trip added successfully!");
    }
    
    
    // ==========================================
    // 2. DISPLAY ALL PASSENGER TRIPS
    // ==========================================
    
    public static void displayAllPassengerTrips() {
    
        System.out.println("\n===== ALL PASSENGER TRIPS =====");
    
        if (tripList.isEmpty()) {
            System.out.println("No passenger trip records found.");
            return;
        }
    
        for (PassengerTrip trip : tripList) {
            System.out.println("-------------------------");
            trip.displayTrip();
        }
    }
    
    
    // ==========================================
    // 3. SEARCH PASSENGER TRIP
    // ==========================================
    
    public static void searchPassengerTrip() {
    
        System.out.println("\n===== SEARCH PASSENGER TRIP =====");
    
        System.out.print("Enter Trip ID to search: ");
        String searchID = input.nextLine();
    
        for (PassengerTrip trip : tripList) {
    
            if (trip.getTripID().equalsIgnoreCase(searchID)) {
    
                System.out.println("\nPassenger Trip Found!");
                trip.displayTrip();
                return;
            }
        }
    
        System.out.println("Passenger trip not found.");
    }
    
    
    // ==========================================
    // 4. UPDATE PASSENGER TRIP
    // ==========================================
    
    public static void updatePassengerTrip() {
    
        System.out.println("\n===== UPDATE PASSENGER TRIP =====");
    
        System.out.print("Enter Trip ID to update: ");
        String updateID = input.nextLine();
    
        for (PassengerTrip trip : tripList) {
    
            if (trip.getTripID().equalsIgnoreCase(updateID)) {
    
                System.out.println("\nCurrent Trip Details:");
                trip.displayTrip();
    
                System.out.print("\nEnter new Distance (km): ");
                double newDistance = input.nextDouble();
    
                System.out.print("Enter new Passenger Count: ");
                int newPassengerCount = input.nextInt();
                input.nextLine();
    
                trip.setDistance(newDistance);
                trip.setPassengerCount(newPassengerCount);
    
                System.out.println("Passenger trip updated successfully!");
                return;
            }
        }
    
        System.out.println("Passenger trip not found.");
    }
    
    
    // ==========================================
    // 5. DELETE PASSENGER TRIP
    // ==========================================
    
    public static void deletePassengerTrip() {
    
        System.out.println("\n===== DELETE PASSENGER TRIP =====");
    
        System.out.print("Enter Trip ID to delete: ");
        String deleteID = input.nextLine();
    
        for (int i = 0; i < tripList.size(); i++) {
    
            if (tripList.get(i).getTripID().equalsIgnoreCase(deleteID)) {
    
                System.out.println("\nPassenger Trip Found:");
                tripList.get(i).displayTrip();
    
                tripList.remove(i);
    
                System.out.println("Passenger trip deleted successfully!");
                return;
            }
        }
    
        System.out.println("Passenger trip not found.");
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
    //MEMBER 5: SUMMARY REPORT
    public static void generateSummaryReport() {
    
        System.out.println("\n========================================");
        System.out.println("       CAMPUS SHUTTLE SUMMARY REPORT");
        System.out.println("========================================");
    
        // 1. SHUTTLE SUMMARY
        int dieselCount = 0;
        int hybridCount = 0;
    
        for (Shuttle shuttle : shuttleList) {
    
            if (shuttle instanceof DieselShuttle) {
                dieselCount++;
            } else if (shuttle instanceof HybridShuttle) {
                hybridCount++;
            }
        }
    
        System.out.println("\n===== SHUTTLE SUMMARY =====");
        System.out.println("Total Shuttles: " + shuttleList.size());
        System.out.println("Diesel Shuttles: " + dieselCount);
        System.out.println("Hybrid Shuttles: " + hybridCount);
    
        // 2. TIMETABLE SUMMARY
        System.out.println("\n===== TIMETABLE SUMMARY =====");
        System.out.println("Total Timetables: " + timetableList.size());
    
        if (timetableList.isEmpty()) {
            System.out.println("No timetable records available.");
        } else {
            for (Timetable timetable : timetableList) {
                System.out.println("----------------------------");
                timetable.displayTimetable();
            }
        }
    
        // 3. PASSENGER TRIP SUMMARY
        int totalPassengers = 0;
    
        for (PassengerTrip trip : tripList) {
            totalPassengers += trip.getPassengerCount();
        }
    
        double averagePassengers = 0;
    
        if (!tripList.isEmpty()) {
            averagePassengers =
                (double) totalPassengers / tripList.size();
        }
    
        System.out.println("\n===== PASSENGER TRIP SUMMARY =====");
        System.out.println("Total Passenger Trips: " + tripList.size());
        System.out.println("Total Passengers: " + totalPassengers);
    
        if (!tripList.isEmpty()) {
            System.out.printf("Average Passengers per Trip: %.2f%n",
                    averagePassengers);
        } else {
            System.out.println("Average Passengers per Trip: Not available");
        }
    
        // 4. ENVIRONMENTAL SUMMARY
        double totalFuelUsed = 0;
        double totalOccupancyRate = 0;
        int validTripCount = 0;
        int validPassengerCount = 0;
    
        for (PassengerTrip trip : tripList) {
    
            Shuttle selectedShuttle = null;
    
            // Find the shuttle associated with the trip
            for (Shuttle shuttle : shuttleList) {
    
                if (shuttle.getShuttleID().equalsIgnoreCase(
                        trip.getShuttleID())) {
    
                    selectedShuttle = shuttle;
                    break;
                }
            }
    
            if (selectedShuttle != null) {
    
                double fuelUsed =
                    selectedShuttle.calculateFuelUsed(trip.getDistance());
    
                int capacity = selectedShuttle.getCapacity();
                int passengers = trip.getPassengerCount();
    
                double occupancyRate = 0;
    
                if (capacity > 0) {
                    occupancyRate =
                        ((double) passengers / capacity) * 100;
                }
    
                totalFuelUsed += fuelUsed;
                totalOccupancyRate += occupancyRate;
                validTripCount++;
                validPassengerCount += passengers;
            }
        }
    
            System.out.println("\n===== ENVIRONMENTAL SUMMARY =====");
    
            System.out.printf("Total Fuel Used: %.2f L%n", totalFuelUsed);
    
            if (validPassengerCount > 0) {
    
                double fuelPerPassenger = totalFuelUsed / validPassengerCount;
    
                System.out.printf("Average Fuel per Passenger: %.4f L%n",fuelPerPassenger);
    
            } else {
                System.out.println("Average Fuel per Passenger: Not available");
            }
    
            if (validTripCount > 0) {
    
                double averageOccupancy = totalOccupancyRate / validTripCount;
    
                System.out.printf("Average Occupancy Rate: %.2f%%%n", averageOccupancy);
    
            } else {
                System.out.println("Average Occupancy Rate: Not available");
            }
    
            System.out.println("\n========================================");
            System.out.println("       END OF SUMMARY REPORT");
            System.out.println("========================================");
    }
}
    
    

