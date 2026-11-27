package model;

public class EventService {

    private int eventId;
    private int serviceId;

    // Default Constructor
    public EventService() {
    }

    // Parameterized Constructor
    public EventService(int eventId, int serviceId) {
        this.eventId = eventId;
        this.serviceId = serviceId;
    }

    // Getters and Setters

    public int getEventId() {
        return eventId;
    }

    public void setEventId(int eventId) {
        this.eventId = eventId;
    }

    public int getServiceId() {
        return serviceId;
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }
}