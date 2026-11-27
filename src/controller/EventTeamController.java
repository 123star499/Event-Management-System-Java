package controller;
import dao.EventTeamDAO;
import model.EventTeam;
import java.util.Vector;

public class EventTeamController {

    private EventTeamDAO dao;

    public EventTeamController() {
        this.dao = new EventTeamDAO();
    }

    public String[] getBookingList() {
        return dao.getBookingList();
    }

    public String[] getStaffList() {
        return dao.getStaffList();
    }

    private String validateEventTeam(int teamId, int bookingIndex, int staffIndex,
            String bookingItem, String staffItem, boolean isUpdate) {

       
        if (bookingItem == null || staffItem == null ||
            bookingItem.trim().isEmpty() || staffItem.trim().isEmpty()) {
            return "Select Valid Booking And Staff";
        }

        int bookingId = Integer.parseInt(bookingItem.split(" - ")[0]);
        int staffId   = Integer.parseInt(staffItem.split(" - ")[0]);

        boolean duplicate;
        if (isUpdate) {
            duplicate = dao.isStaffAlreadyAssignedForUpdate(bookingId, staffId, teamId);
        } else {
            duplicate = dao.isStaffAlreadyAssigned(bookingId, staffId);
        }

        if (duplicate) {
            return "Staff Already Assigned To This Booking";
        }

        return "SUCCESS";
    }

    public String addEventTeam(int bookingIndex, int staffIndex,
            String bookingItem, String staffItem) {

        String validation = validateEventTeam(0, bookingIndex, staffIndex,
                bookingItem, staffItem, false);

        if (!validation.equals("SUCCESS")) {
            return validation;
        }

        int bookingId = Integer.parseInt(bookingItem.split(" - ")[0]);
        int staffId   = Integer.parseInt(staffItem.split(" - ")[0]);

        EventTeam team = new EventTeam(bookingId, staffId);
        boolean status = dao.addEventTeam(team);
        return status ? "SUCCESS" : "Save Failed";
    }

    public String updateEventTeam(int teamId, int bookingIndex, int staffIndex,
            String bookingItem, String staffItem) {

        if (teamId == 0) {
            return "Select Record First";
        }

        String validation = validateEventTeam(teamId, bookingIndex, staffIndex,
                bookingItem, staffItem, true);

        if (!validation.equals("SUCCESS")) {
            return validation;
        }

        int bookingId = Integer.parseInt(bookingItem.split(" - ")[0]);
        int staffId   = Integer.parseInt(staffItem.split(" - ")[0]);

        EventTeam team = new EventTeam(bookingId, staffId);
        team.setTeamId(teamId);
        boolean status = dao.updateEventTeam(team);
        return status ? "SUCCESS" : "Update Failed";
    }

    public String deleteEventTeam(int teamId) {
        if (teamId == 0) {
            return "Select Record First";
        }
        boolean status = dao.deleteEventTeam(teamId);
        return status ? "SUCCESS" : "Delete Failed";
    }

    public Vector<Vector<Object>> getAllEventTeams() {
        return dao.getAllEventTeams();
    }
}