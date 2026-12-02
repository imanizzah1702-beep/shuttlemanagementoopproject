
public class PassengerTrip {

    // Attributes
    private String tripID;
    private String shuttleID;
    private double distance;
    private int passengerCount;

    // Constructor
    public PassengerTrip(String tripID, String shuttleID,
                         double distance, int passengerCount) {

        this.tripID = tripID;
        this.shuttleID = shuttleID;
        this.distance = distance;
        this.passengerCount = passengerCount;
    }

    // Getters
    public String getTripID() {
        return tripID;
    }

    public String getShuttleID() {
        return shuttleID;
    }

    public double getDistance() {
        return distance;
    }

    public int getPassengerCount() {
        return passengerCount;
    }

    // Setters
    public void setDistance(double distance) {
        this.distance = distance;
    }

    public void setPassengerCount(int passengerCount) {
        this.passengerCount = passengerCount;
    }

    // Display passenger trip
    public void displayTrip() {

        System.out.println("Trip ID: " + tripID);
        System.out.println("Shuttle ID: " + shuttleID);
        System.out.println("Distance: " + distance + " km");
        System.out.println("Passenger Count: " + passengerCount);
    }
}
