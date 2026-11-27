package controller;

import dao.BookingDAO;
import model.Booking;
import java.util.Vector;

public class BookingController {

    private BookingDAO dao;

    public BookingController() {
        this.dao = new BookingDAO();
    }

    // Dropdowns ke liye lists
    public Vector<String> getCustomerList() { return dao.getCustomerList(); }
    public Vector<String> getEventList() { return dao.getEventList(); }
    public Vector<String> getServicesByEvent(int eventId) { return dao.getServicesByEvent(eventId); }
    public double getEventAmount(int eventId) { return dao.getEventAmount(eventId); }
    public double getServiceAmount(int serviceId) { return dao.getServiceAmount(serviceId); }
    public Vector<Integer> getBookingServices(int bookingId) { return dao.getBookingServices(bookingId); }
    public Vector<Vector<Object>> getAllBookings() { return dao.getAllBookings(); }

    public String addBooking(String customerItem, String eventItem,
                              String bookingDateStr, String startDateStr,
                              String endDateStr, String guestCountStr,
                              double totalAmount, Vector<Integer> serviceIds) {
        // Validation
        String error = validateBooking(customerItem, eventItem,
                startDateStr, endDateStr, guestCountStr, bookingDateStr, -1);
        if (error != null) return error;

        int customerId = Integer.parseInt(customerItem.split(" - ")[0]);
        int eventId = Integer.parseInt(eventItem.split(" - ")[0]);
        java.sql.Date bookingDate = java.sql.Date.valueOf(bookingDateStr);
        java.sql.Date startDate = java.sql.Date.valueOf(startDateStr);
        java.sql.Date endDate = java.sql.Date.valueOf(endDateStr);
        int guestCount = Integer.parseInt(guestCountStr);

        boolean isDuplicate = dao.checkDuplicateBooking(customerId, eventId, startDate, endDate);
        if (isDuplicate) return "Booking Already Exists For This Customer And Event On Selected Dates";

        Booking booking = new Booking(customerId, eventId, bookingDate, startDate, endDate, guestCount, totalAmount);
        boolean status = dao.addBooking(booking);
        if (!status) return "Booking Save Failed";

        int bookingId = dao.getLastInsertedBookingId();
        dao.saveBookingServices(bookingId, serviceIds);
        return "SUCCESS";
    }

    public String updateBooking(int selectedBookingId, String customerItem, String eventItem,
                                 String bookingDateStr, String startDateStr,
                                 String endDateStr, String guestCountStr,
                                 double totalAmount, Vector<Integer> serviceIds) {
        if (selectedBookingId == -1) return "Please Select Booking From Table";

        String error = validateBooking(customerItem, eventItem,
                startDateStr, endDateStr, guestCountStr, bookingDateStr, selectedBookingId);
        if (error != null) return error;

        int customerId = Integer.parseInt(customerItem.split(" - ")[0]);
        int eventId = Integer.parseInt(eventItem.split(" - ")[0]);
        java.sql.Date bookingDate = java.sql.Date.valueOf(bookingDateStr);
        java.sql.Date startDate = java.sql.Date.valueOf(startDateStr);
        java.sql.Date endDate = java.sql.Date.valueOf(endDateStr);
        int guestCount = Integer.parseInt(guestCountStr);

        boolean isDuplicate = dao.checkDuplicateBookingForUpdate(
                customerId, eventId, startDate, endDate, selectedBookingId);
        if (isDuplicate) return "Booking Already Exists For This Customer And Event On Selected Dates";

        Booking booking = new Booking(selectedBookingId, customerId, eventId,
                bookingDate, startDate, endDate, guestCount, totalAmount);
        boolean status = dao.updateBooking(booking);
        if (!status) return "Booking Update Failed";

        dao.updateBookingServices(selectedBookingId, serviceIds);
        return "SUCCESS";
    }

    public String deleteBooking(int selectedBookingId, String startDateStr) {
        if (selectedBookingId == -1) return "Please Select A Booking";

        // Event lock check - agar event shuru ho gaya to delete nahi
        if (startDateStr != null && !startDateStr.isEmpty()) {
            java.sql.Date originalStartDate = java.sql.Date.valueOf(startDateStr);
            java.sql.Date today = java.sql.Date.valueOf(java.time.LocalDate.now().toString());
            if (today.compareTo(originalStartDate) >= 0) {
                return "This Event has already started or completed. You cannot delete it now.";
            }
        }

        if (dao.checkPaymentExists(selectedBookingId)) {
            return "Payment already exists for this booking. Cannot delete.";
        }

        boolean status = dao.deleteBooking(selectedBookingId);
        return status ? "SUCCESS" : "Delete Failed";
    }

    // Validation - save aur update dono use karenge
    private String validateBooking(String customerItem, String eventItem,
                                    String startDateStr, String endDateStr,
                                    String guestCountStr, String bookingDateStr,
                                    int selectedBookingId) {
        if (customerItem == null || customerItem.equals("Select Customer ID")) return "All Fields Are Mandatory. Please select valid Customer and Event.";
        if (eventItem == null || eventItem.equals("Select Event ID")) return "All Fields Are Mandatory. Please select valid Customer and Event.";
        if (startDateStr.trim().isEmpty() || endDateStr.trim().isEmpty() || guestCountStr.trim().isEmpty()) return "All Fields Are Mandatory. Please select valid Customer and Event.";

        if (!isValidDate(startDateStr)) return "Start Date Must Be A Valid Date In Format yyyy-MM-dd";
        if (!isValidDate(endDateStr)) return "End Date Must Be A Valid Date In Format yyyy-MM-dd";
        if (!isValidInteger(guestCountStr)) return "Guest Count Must Be A Number Only";

        java.sql.Date bookingDate = java.sql.Date.valueOf(bookingDateStr);
        java.sql.Date startDate = java.sql.Date.valueOf(startDateStr);
        java.sql.Date endDate = java.sql.Date.valueOf(endDateStr);

        // Min start date - 2 din baad
        java.util.Calendar cal = java.util.Calendar.getInstance();
        cal.setTime(bookingDate);
        cal.add(java.util.Calendar.DAY_OF_MONTH, 2);
        java.sql.Date minStart = new java.sql.Date(cal.getTimeInMillis());
        if (startDate.before(minStart)) return "Start Date Must Be At Least 2 Days After Booking Date";

        // Max advance - 1 saal
        java.util.Calendar maxCal = java.util.Calendar.getInstance();
        maxCal.setTime(bookingDate);
        maxCal.add(java.util.Calendar.YEAR, 1);
        java.sql.Date maxAdvanceDate = new java.sql.Date(maxCal.getTimeInMillis());
        if (startDate.after(maxAdvanceDate)) return "Start Date cannot be more than 1 year in advance.";

        if (endDate.before(startDate)) return "End Date Cannot Be Less Than Start Date";

        // Max 7 din
        long diffMs = endDate.getTime() - startDate.getTime();
        int diffDays = (int)(diffMs / (1000 * 60 * 60 * 24));
        if (diffDays > 7) return "Event duration cannot exceed 7 days.";

        int guestCount = Integer.parseInt(guestCountStr);
        if (guestCount < 50) return "Guest Count Minimum Should Be 50";
        if (guestCount > 2000) return "Guest Count Cannot Exceed 2000";

        return null;
    }

    private boolean isValidDate(String dateStr) {
        try { java.sql.Date.valueOf(dateStr); return true; }
        catch (IllegalArgumentException e) { return false; }
    }

    private boolean isValidInteger(String val) {
        try { Integer.parseInt(val); return true; }
        catch (NumberFormatException e) { return false; }
    }
}