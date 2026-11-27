package model;

import java.sql.Date;

public class Booking {

    private int bookingId;
    private int customerId;
    private int eventId;
    private Date bookingDate;
    private Date eventStartDate;
    private Date eventEndDate;
    private int guestCount;
    private double totalAmount;

    public Booking() {
    }

    public Booking(int customerId, int eventId,
                   Date bookingDate,
                   Date eventStartDate,
                   Date eventEndDate,
                   int guestCount,
                   double totalAmount) {

        this.customerId = customerId;
        this.eventId = eventId;
        this.bookingDate = bookingDate;
        this.eventStartDate = eventStartDate;
        this.eventEndDate = eventEndDate;
        this.guestCount = guestCount;
        this.totalAmount = totalAmount;
    }

    public Booking(
        int bookingId,
        int customerId,
        int eventId,
        Date bookingDate,
        Date eventStartDate,
        Date eventEndDate,
        int guestCount,
        double totalAmount) {

    this.bookingId = bookingId;
    this.customerId = customerId;
    this.eventId = eventId;
    this.bookingDate = bookingDate;
    this.eventStartDate = eventStartDate;
    this.eventEndDate = eventEndDate;
    this.guestCount = guestCount;
    this.totalAmount = totalAmount;
    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public int getEventId() {
        return eventId;
    }

    public void setEventId(int eventId) {
        this.eventId = eventId;
    }

    public Date getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(Date bookingDate) {
        this.bookingDate = bookingDate;
    }

    public Date getEventStartDate() {
        return eventStartDate;
    }

    public void setEventStartDate(Date eventStartDate) {
        this.eventStartDate = eventStartDate;
    }

    public Date getEventEndDate() {
        return eventEndDate;
    }

    public void setEventEndDate(Date eventEndDate) {
        this.eventEndDate = eventEndDate;
    }

    public int getGuestCount() {
        return guestCount;
    }

    public void setGuestCount(int guestCount) {
        this.guestCount = guestCount;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
}