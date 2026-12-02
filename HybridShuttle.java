public class HybridShuttle extends Shuttle {
    //constructor
    public HybridShuttle(String shuttleID,String plateNumber,int capacity,double fuelRate){
        super(shuttleID,plateNumber,capacity,fuelRate);
    }
    // display hybrid shuttle
    @Override
    public void displayDetails() {
        System.out.println("Shuttle Type: Hybrid");
        super.displayDetails();
    }
}
