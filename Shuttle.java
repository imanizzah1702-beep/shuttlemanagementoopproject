public class Shuttle {
    // the atributes
    private String shuttleID;
    private String plateNumber;
    private int capacity;
    private double fuelRate;

    // the constructor
    public Shuttle(String shuttleId,String plateNumber,int capacity, double fuelRate){
        this.shuttleID = shuttleId;
        this.plateNumber = plateNumber;
        this.capacity = capacity;
        this.fuelRate = fuelRate;
    }
    // getters
    public String getShuttleID(){return shuttleID;}
    public String getPlateNumber(){
        return plateNumber;
    }
    public int getCapacity(){
        return capacity;
    }

    public double getFuelRate() {
        return fuelRate;
    }
    // the stters
    public void setPlateNumber(String plateNumber) {
        this.plateNumber = plateNumber;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public void setFuelRate(double fuelRate){
        this.fuelRate = fuelRate;
    }

    // calculating the fuel consumption
    public double calculateFuelUsed(double distance) {
        return (distance * fuelRate) / 100;
    }
    // displaying the information
    public void displayDetails() {
        System.out.println("Shuttle ID: " + shuttleID);
        System.out.println("Plate Number: " + plateNumber);
        System.out.println("Capacity: " + capacity);
        System.out.println("Fuel Rate: " + fuelRate + "L/100km");
    }
}
