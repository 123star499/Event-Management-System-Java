package model;

public class EventTeam {

    private int teamId;
    private int bookingId;
    private int staffId;

    // Default Constructor
    public EventTeam() {
    }

    // Parameterized Constructor
    public EventTeam(int bookingId, int staffId) {
        this.bookingId = bookingId;
        this.staffId = staffId;
    }

    // Getters and Setters

    public int getTeamId() {
        return teamId;
    }

    public void setTeamId(int teamId) {
        this.teamId = teamId;
    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public int getStaffId() {
        return staffId;
    }

    public void setStaffId(int staffId) {
        this.staffId = staffId;
    }
}