
public class DieselShuttle extends Shuttle {
    // contructor
    public DieselShuttle(String shuttleID, String plateNumber, int capacity, double fuelRate) {
        super(shuttleID, plateNumber, capacity, fuelRate);
    }
    // overide to display information

    @Override
    public void displayDetails() {
        System.out.println("Shuttle Type: Diesel");
        super.displayDetails();
    }
}

