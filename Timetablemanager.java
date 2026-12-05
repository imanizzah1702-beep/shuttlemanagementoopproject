public class Timetablemanager {

    public static void manageTimetable() {

        int choice;

        do {
            System.out.println("\n===== TIMETABLE MANAGEMENT =====");
            System.out.println("1. Add Timetable");
            System.out.println("2. Display All Timetables");
            System.out.println("3. Search Timetable");
            System.out.println("4. Update Timetable");
            System.out.println("5. Delete Timetable");
            System.out.println("6. Back to Main Menu");

            System.out.print("Enter your choice: ");

            choice = CampusShuttleManagementSystem.input.nextInt();

            switch (choice) {

                case 1:
                    addTimetable();
                    break;

                case 2:
                    displayAllTimetables();
                    break;

                case 3:
                    searchTimetable();
                    break;

                case 4:
                    updateTimetable();
                    break;

                case 5:
                    deleteTimetable();
                    break;

                case 6:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }
    // Add new timetable
    public static void addTimetable() {

        System.out.println("\n===== ADD NEW TIMETABLE =====");

        // Enter timetable ID
        System.out.print("Enter Timetable ID: ");
        String id = CampusShuttleManagementSystem.input.next();

        // Check duplicate timetable ID
        for (Timetable t : CampusShuttleManagementSystem.timetableList) {

            if (t.getTimeTableID().equalsIgnoreCase(id)) {
                System.out.println("Timetable ID already exists!");
                return;
            }
        }

        // Enter shuttle ID
        System.out.print("Enter Shuttle ID: ");
        String shuttleID = CampusShuttleManagementSystem.input.next();

        // Check whether shuttle exists
        boolean shuttleFound = false;

        for (Shuttle s : CampusShuttleManagementSystem.shuttleList) {

            if (s.getShuttleID().equalsIgnoreCase(shuttleID)) {
                shuttleFound = true;
                break;
            }
        }

        if (!shuttleFound) {
            System.out.println("Shuttle ID does not exist!");
            return;
        }

        // Enter departure and arrival time
        System.out.print("Enter Departure Time: ");
        String departure = CampusShuttleManagementSystem.input.next();

        System.out.print("Enter Arrival Time: ");
        String arrival = CampusShuttleManagementSystem.input.next();

        // Enter route
        System.out.print("Enter Route: ");
        String route = CampusShuttleManagementSystem.input.next();

        // Create timetable object
        Timetable timetable = new Timetable(
                id, shuttleID, departure, arrival, route
        );

        // Add timetable into ArrayList
        CampusShuttleManagementSystem.timetableList.add(timetable);

        System.out.println("Timetable added successfully!");
    }

    // Display all timetables
    public static void displayAllTimetables() {

        System.out.println("\n===== ALL TIMETABLE RECORDS =====");

        if (CampusShuttleManagementSystem.timetableList.isEmpty()) {

            System.out.println("No timetable records found.");

        } else {

            for (Timetable timetable :
                    CampusShuttleManagementSystem.timetableList) {

                timetable.displayTimetable();

                System.out.println("-------------------------");
            }
        }
    }
    // Search timetable
    public static void searchTimetable() {

        System.out.println("\n===== SEARCH TIMETABLE =====");

        System.out.print("Enter Timetable ID: ");
        String searchID = CampusShuttleManagementSystem.input.next();

        boolean found = false;

        for (Timetable t : CampusShuttleManagementSystem.timetableList) {

            if (t.getTimeTableID().equalsIgnoreCase(searchID)) {

                System.out.println("\n--- TIMETABLE FOUND ---");
                t.displayTimetable();

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Timetable not found!");
        }
    }
    // Update timetable
    public static void updateTimetable() {

        System.out.println("\n===== UPDATE TIMETABLE =====");

        System.out.print("Enter Timetable ID to update: ");
        String searchID = CampusShuttleManagementSystem.input.next();

        boolean found = false;

        for (Timetable t : CampusShuttleManagementSystem.timetableList) {

            if (t.getTimeTableID().equalsIgnoreCase(searchID)) {

                System.out.println("\n--- CURRENT TIMETABLE ---");
                t.displayTimetable();

                System.out.println("\nEnter New Details:");

                System.out.print("Enter New Shuttle ID: ");
                String shuttleID = CampusShuttleManagementSystem.input.next();

                boolean shuttleFound = false;

                for (Shuttle s : CampusShuttleManagementSystem.shuttleList) {
                    if (s.getShuttleID().equalsIgnoreCase(shuttleID)) {
                        shuttleFound = true;
                        break;
                    }
                }

                if (!shuttleFound) {
                    System.out.println("Shuttle ID does not exist!");
                    return;
                }

                System.out.print("Enter New Departure Time: ");
                String departure = CampusShuttleManagementSystem.input.next();

                System.out.print("Enter New Arrival Time: ");
                String arrival = CampusShuttleManagementSystem.input.next();

                System.out.print("Enter New Route: ");
                String route = CampusShuttleManagementSystem.input.next();

                t.setShuttleID(shuttleID);
                t.setDepartureTime(departure);
                t.setArrivalTime(arrival);
                t.setRoute(route);

                System.out.println("Timetable updated successfully!");

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Timetable not found!");
        }
    }
    // Delete timetable
    public static void deleteTimetable() {

        System.out.println("\n===== DELETE TIMETABLE =====");

        System.out.print("Enter Timetable ID to delete: ");
        String searchID = CampusShuttleManagementSystem.input.next();

        boolean found = false;

        for (Timetable t : CampusShuttleManagementSystem.timetableList) {

            if (t.getTimeTableID().equalsIgnoreCase(searchID)) {

                CampusShuttleManagementSystem.timetableList.remove(t);

                System.out.println("Timetable deleted successfully!");

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Timetable not found!");
        }
    }
}