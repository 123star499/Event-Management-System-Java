package controller;

import dao.EventServiceDAO;
import model.EventService;

import java.util.ArrayList;
import java.util.Vector;

public class EventServiceController {

    private EventServiceDAO dao;

    public EventServiceController() {

        dao = new EventServiceDAO();
    }

    public Vector<String> getEventList() {

        return dao.getEventList();
    }

    public Vector<String> getServiceList() {

        return dao.getServiceList();
    }

    public Vector<Vector<Object>> getAllMappings() {

        return dao.getAllMappings();
    }

    public Vector<Vector<Object>> searchMappings(String text) {

        return dao.searchMappings(text);
    }

    public String addMapping(String eventItem, String serviceItem) {

        if(eventItem == null || eventItem.equals("Select Event"))
            return "Please Select Event";

        if(serviceItem == null || serviceItem.equals("Select Service"))
            return "Please Select Service";

        int eventId =
                Integer.parseInt(eventItem.split(" - ")[0]);

        int serviceId =
                Integer.parseInt(serviceItem.split(" - ")[0]);

        if(dao.checkDuplicate(eventId, serviceId))
            return "This Service Is Already Assigned To This Event";

        EventService eventService =
                new EventService(eventId, serviceId);

        boolean status =
                dao.addEventService(eventService);

        if(status)
            return "SUCCESS";

        return "Save Failed";
    }

    public String deleteMapping(String eventItem, String serviceItem) {

        if(eventItem == null || eventItem.equals("Select Event"))
            return "Please Select Event";

        if(serviceItem == null || serviceItem.equals("Select Service"))
            return "Please Select Service";

        int eventId =
                Integer.parseInt(eventItem.split(" - ")[0]);

        int serviceId =
                Integer.parseInt(serviceItem.split(" - ")[0]);

        boolean status =
                dao.deleteEventService(eventId, serviceId);

        if(status)
            return "SUCCESS";

        return "Delete Failed";
    }

    public String addMultipleMappings(String eventItem, ArrayList<String> serviceItems) {
        if (eventItem == null || eventItem.equals("Select Event"))
            return "Please Select Event";

        if (serviceItems == null || serviceItems.isEmpty())
            return "Please Select At Least One Service";

        int eventId = Integer.parseInt(eventItem.split(" - ")[0]);
        boolean anySuccess = false;

        for (String serviceItem : serviceItems) {
            int serviceId = Integer.parseInt(serviceItem.split(" - ")[0]);

            // Agar service pehle se added nahi hai tabhi insert karein
            if (!dao.checkDuplicate(eventId, serviceId)) {
                EventService eventService = new EventService(eventId, serviceId);
                boolean status = dao.addEventService(eventService);
                if (status) {
                    anySuccess = true;
                }
            } else {
                anySuccess = true; // Agar duplicate hai toh bhi process rokna nahi hai
            }
        }

        if (anySuccess)
            return "SUCCESS";

        return "Save Failed";
    }
}