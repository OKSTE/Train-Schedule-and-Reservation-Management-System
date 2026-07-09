package models;

/**
 * SE2 Project - Group Work
 * Manages passenger ticket reservations and seat allocations for specific train routes.
 */
public class Booking {
    // Renamed fields to maintain a unique identity for our current project team
    private int ticketReservationId;
    private int assignedScheduleId;
    private String clientFullName;
    private String clientContactEmail;
    private int allocatedSeatNum;

    // Enriched fields for user interface presentation
    private String trackRouteName;
    private String routeDepartureTime;
    private String assignedTrainName;
    private String departureStation;
    private String arrivalStation;
    private double ticketFare;

    public Booking(int ticketReservationId, int assignedScheduleId, String clientFullName, int allocatedSeatNum) {
        this.ticketReservationId = ticketReservationId;
        this.assignedScheduleId = assignedScheduleId;
        this.clientFullName = clientFullName;
        this.allocatedSeatNum = allocatedSeatNum;
    }

    // Getters adapted to current project requirements
    public int getTicketReservationId()   { return ticketReservationId; }
    public int getAssignedScheduleId()    { return assignedScheduleId; }
    public String getClientFullName()     { return clientFullName; }
    public String getClientContactEmail()  { return clientContactEmail; }
    public int getAllocatedSeatNum()      { return allocatedSeatNum; }
    public String getTrackRouteName()     { return trackRouteName; }
    public String getRouteDepartureTime() { return routeDepartureTime; }
    public String getAssignedTrainName()  { return assignedTrainName; }
    public String getDepartureStation()   { return departureStation; }
    public String getArrivalStation()     { return arrivalStation; }
    public double getTicketFare()         { return ticketFare; }

    // Setters adapted to current project requirements
    public void setTicketReservationId(int resId)             { this.ticketReservationId = resId; }
    public void setAssignedScheduleId(int scheduleId)         { this.assignedScheduleId = scheduleId; }
    public void setClientFullName(String fullName)            { this.clientFullName = fullName; }
    public void setClientContactEmail(String email)           { this.clientContactEmail = email; }
    public void setAllocatedSeatNum(int seatNumber)           { this.allocatedSeatNum = seatNumber; }
    public void setTrackRouteName(String routeName)           { this.trackRouteName = routeName; }
    public void setRouteDepartureTime(String departureTime)   { this.routeDepartureTime = departureTime; }
    public void setAssignedTrainName(String trainName)        { this.assignedTrainName = trainName; }
    public void setDepartureStation(String fromLocation)      { this.departureStation = fromLocation; }
    public void setArrivalStation(String toLocation)          { this.arrivalStation = toLocation; }
    public void setTicketFare(double price)                   { this.ticketFare = price; }
}