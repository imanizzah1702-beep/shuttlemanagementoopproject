public class Timetable {
    // the timetable attributes
    private String timeTableID;
    private String shuttleID;
    private String departureTime;
    private String arrivalTime;
    private String route;

    // constructor
    public Timetable(String timeTableID,String shuttleID,String departureTime,String arrivalTime, String route){
        this.timeTableID = timeTableID;
        this.shuttleID = shuttleID;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.route = route;

    }
    // getters

    public String getTimeTableID() {
        return timeTableID;
    }
    public String getShuttleID(){
        return shuttleID;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public String getRoute() {
        return route;
    }
    //setter
    public void setTimeTableID(String timeTableID){
        this.timeTableID = timeTableID;
    }

    public void setShuttleID(String shuttleID) {
        this.shuttleID = shuttleID;
    }

    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }
    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }
    public void setRoute(String route) {
        this.route = route;
    }
    //display table
    public void displayTimetable(){
        System.out.println("Timetable ID: " + timeTableID);
        System.out.println("Shuttle ID: " + shuttleID);
        System.out.println("Departure Time: " + departureTime);
        System.out.println("Arrival Time: " + arrivalTime);
        System.out.println("Route: " + route);
    }
}


