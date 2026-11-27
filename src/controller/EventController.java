package controller;
import dao.EventDAO;
import model.Event;
import java.util.Vector;
public class EventController {
    private EventDAO dao;
    public EventController() {
        this.dao = new EventDAO();
    }
    private String validateEvent(int eventId, String eventName, String amountText, boolean isUpdate) {
        eventName = eventName.trim();
        if(eventName.isEmpty())
            return "Event Name is Required";
        if(eventName.length() < 2)
            return "Event Name Must Contain At Least 2 Characters";
        if(!eventName.matches("[a-zA-Z ]+"))
            return "Event Name Can Contain Only Letters And Spaces";
        if(!isUpdate) {
            if(dao.isValueExists("event_name", eventName)) {
                return "Event Name Already Exists";
            }
        } else {
            if(dao.isValueExistsForUpdate("event_name", eventName, eventId)) {
                return "Event Name Already Exists";
            }
        }
        if(amountText.trim().isEmpty())
            return "Event Amount Is Required";
        double amount;
        try {
            amount = Double.parseDouble(amountText);
        } catch(Exception e) {
            return "Amount Must Be Numeric";
        }
        if(amount <= 0)
            return "Event Amount Must Be Greater Than 0";
        return "SUCCESS";
    }
    public String addEvent(String eventName, String amountText) {
        String validation = validateEvent(0, eventName, amountText, false);
        if(!validation.equals("SUCCESS"))
            return validation;
        Event event = new Event(eventName.trim(), Double.parseDouble(amountText));
        boolean status = dao.addEvent(event);
        return status ? "SUCCESS" : "Event Not Added";
    }
    public String updateEvent(int eventId, String eventName, String amountText) {
        if(eventId == 0)
            return "Select Event First";
        String validation = validateEvent(eventId, eventName, amountText, true);
        if(!validation.equals("SUCCESS"))
            return validation;
        Event event = new Event();
        event.setEventId(eventId);
        event.setEventName(eventName.trim());
        event.setEventAmount(Double.parseDouble(amountText));
        boolean status = dao.updateEvent(event);
        return status ? "SUCCESS" : "Update Failed";
    }
    public String deleteEvent(int eventId) {
        if(eventId == 0)
            return "Select Event First";
        boolean status = dao.deleteEvent(eventId);
        return status ? "SUCCESS" : "Delete Failed";
    }
    public Vector<Vector<Object>> getAllEvents() {
        return dao.getAllEvents();
    }
}