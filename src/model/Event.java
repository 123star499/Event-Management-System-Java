package model;

public class Event {

    private int eventId;
    private String eventName;
    private double eventAmount;

    public Event() {
    }

    public Event(String eventName, double eventAmount) {
        this.eventName = eventName;
        this.eventAmount = eventAmount;
    }

    public int getEventId() {
        return eventId;
    }

    public void setEventId(int eventId) {
        this.eventId = eventId;
    }

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public double getEventAmount() {
        return eventAmount;
    }

    public void setEventAmount(double eventAmount) {
        this.eventAmount = eventAmount;
    }
}