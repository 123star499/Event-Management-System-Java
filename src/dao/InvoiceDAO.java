package dao;

import database.DBConnection;
import model.Invoice;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Vector;

public class InvoiceDAO {

    Connection con;

    public InvoiceDAO() {
        con = DBConnection.getConnection();
    }

    //==================================================
    // LOAD ALL BOOKINGS FOR INVOICE TABLE
    //==================================================

    public Vector<Vector<Object>> getInvoiceList() {

        Vector<Vector<Object>> data = new Vector<>();

        try {

            String query =
                    "SELECT " +
                    "b.booking_id, " +
                    "c.customer_name, " +
                    "e.event_name, " +
                    "b.booking_date, " +
                    "b.total_amount, " +
                    "COALESCE(SUM(bp.amount),0) AS paid_amount " +
                    "FROM booking b " +
                    "INNER JOIN customer c ON b.customer_id=c.customer_id " +
                    "INNER JOIN event e ON b.event_id=e.event_id " +
                    "LEFT JOIN booking_payment bp ON b.booking_id=bp.booking_id " +
                    "GROUP BY b.booking_id,c.customer_name,e.event_name,b.booking_date,b.total_amount " +
                    "ORDER BY b.booking_id DESC";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ResultSet rs =
                    ps.executeQuery();

            while(rs.next()) {

                double total =
                        rs.getDouble("total_amount");

                double paid =
                        rs.getDouble("paid_amount");

                double remaining =
                        total-paid;

                String status;

                if(paid==0)
                    status="Unpaid";
                else if(remaining<=0)
                    status="Paid";
                else
                    status="Partial";

                Vector<Object> row =
                        new Vector<>();

                row.add(
                        rs.getInt("booking_id"));

                row.add(
                        rs.getString("customer_name"));

                row.add(
                        rs.getString("event_name"));

                row.add(
                        rs.getDate("booking_date"));

                row.add(total);

                row.add(paid);

                row.add(remaining);

                row.add(status);

                data.add(row);
            }

        }
        catch(Exception e) {

            e.printStackTrace();
        }

        return data;
    }

    //==================================================
    // SEARCH BOOKING
    //==================================================

    public Vector<Vector<Object>> searchInvoice(String bookingId) {

        Vector<Vector<Object>> data = new Vector<>();

        try {

            String query =
                    "SELECT " +
                    "b.booking_id, " +
                    "c.customer_name, " +
                    "e.event_name, " +
                    "b.booking_date, " +
                    "b.total_amount, " +
                    "COALESCE(SUM(bp.amount),0) AS paid_amount " +
                    "FROM booking b " +
                    "INNER JOIN customer c ON b.customer_id=c.customer_id " +
                    "INNER JOIN event e ON b.event_id=e.event_id " +
                    "LEFT JOIN booking_payment bp ON b.booking_id=bp.booking_id " +
                    "WHERE b.booking_id LIKE ? " +
                    "GROUP BY b.booking_id,c.customer_name,e.event_name,b.booking_date,b.total_amount";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(
                    1,
                    "%" + bookingId + "%");

            ResultSet rs =
                    ps.executeQuery();

            while(rs.next()) {

                double total =
                        rs.getDouble("total_amount");

                double paid =
                        rs.getDouble("paid_amount");

                double remaining =
                        total-paid;

                String status;

                if(paid==0)
                    status="Unpaid";
                else if(remaining<=0)
                    status="Paid";
                else
                    status="Partial";

                Vector<Object> row =
                        new Vector<>();

                row.add(rs.getInt("booking_id"));
                row.add(rs.getString("customer_name"));
                row.add(rs.getString("event_name"));
                row.add(rs.getDate("booking_date"));
                row.add(total);
                row.add(paid);
                row.add(remaining);
                row.add(status);

                data.add(row);
            }

        }
        catch(Exception e) {

            e.printStackTrace();
        }

        return data;
    }

    //==================================================
    // GET COMPLETE INVOICE DETAILS
    // CHANGE: eventAmount aur serviceAmount ab days aur
    //         guest_count ke hisaab se calculate hoga
    //==================================================

    public Invoice getInvoiceDetails(int bookingId) {

        Invoice invoice = null;

        try {

            // CHANGE: start_date, end_date, guest_count bhi fetch karo
            // taaki Java mein days calculate kar sakein
            String query =
                    "SELECT " +
                    "b.booking_id, " +
                    "b.booking_date, " +
                    "b.event_start_date, " +
                    "b.event_end_date, " +
                    "b.guest_count, " +
                    "b.total_amount, " +

                    "c.customer_name, " +
                    "c.mobile, " +
                    "c.email, " +
                    "c.address, " +

                    "e.event_name, " +
                    "e.event_amount, " +

                    "COALESCE((SELECT SUM(amount) " +
                    "FROM booking_payment " +
                    "WHERE booking_id=b.booking_id),0) AS paid_amount " +

                    // CHANGE: service_total wali subquery hatayi —
                    // ab Java mein service-wise calculate karenge
                    // isliye service details alag query se lenge

                    "FROM booking b " +

                    "INNER JOIN customer c " +
                    "ON b.customer_id=c.customer_id " +

                    "INNER JOIN event e " +
                    "ON b.event_id=e.event_id " +

                    "WHERE b.booking_id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, bookingId);

            ResultSet rs =
                    ps.executeQuery();

            if(rs.next()) {

                invoice = new Invoice();

                invoice.setBookingId(
                        rs.getInt("booking_id"));

                invoice.setCustomerName(
                        rs.getString("customer_name"));

                invoice.setMobile(
                        rs.getString("mobile"));

                invoice.setEmail(
                        rs.getString("email"));

                invoice.setAddress(
                        rs.getString("address"));

                invoice.setEventName(
                        rs.getString("event_name"));

                invoice.setBookingDate(
                        rs.getDate("booking_date"));

                java.sql.Date startDate = rs.getDate("event_start_date");
                java.sql.Date endDate   = rs.getDate("event_end_date");

                invoice.setEventStartDate(startDate);
                invoice.setEventEndDate(endDate);

                int guestCount = rs.getInt("guest_count");
                invoice.setGuestCount(guestCount);

                // CHANGE: days calculate karo — start se end tak (inclusive)
                long diffMillis = endDate.getTime() - startDate.getTime();
                int days = (int)(diffMillis / (1000 * 60 * 60 * 24)) + 1;

                // CHANGE: eventAmount = eventPrice × days
                double eventPricePerDay = rs.getDouble("event_amount");
                double totalEventAmount = eventPricePerDay * days;
                invoice.setEventAmount(totalEventAmount);

                invoice.setPaidAmount(
                        rs.getDouble("paid_amount"));

                // CHANGE: service amount alag query se — catering alag, baki alag
                double totalServiceAmount =
                        calculateServiceAmount(bookingId, guestCount, days);
                invoice.setServiceAmount(totalServiceAmount);
            }

        }
        catch(Exception e) {

            e.printStackTrace();
        }

        return invoice;
    }

    //==================================================
    // CHANGE: NEW HELPER METHOD
    // Catering = amount × guests × days
    // Other    = amount × days
    //==================================================

    private double calculateServiceAmount(int bookingId, int guestCount, int days) {

        double total = 0;

        try {

            // service_name se catering check karenge (service_type column nahi hai DB mein)
            String query =
                    "SELECT s.service_amount, s.service_name " +
                    "FROM booking_service bs " +
                    "INNER JOIN service s ON bs.service_id = s.service_id " +
                    "WHERE bs.booking_id = ?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, bookingId);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                double amount     = rs.getDouble("service_amount");
                String name       = rs.getString("service_name");

                if(name != null &&
                   name.toLowerCase().contains("catering")) {
                    // Catering: per guest per day (BookingPanel jaisa logic)
                    total += amount * guestCount * days;
                } else {
                    // Other services: per day only
                    total += amount * days;
                }
            }

        }
        catch(Exception e) {

            e.printStackTrace();
        }

        return total;
    }

    //==================================================
    // SEARCH BOOKINGS
    //==================================================

    public Vector<Vector<Object>> searchBookings(String bookingId) {

        Vector<Vector<Object>> data = new Vector<>();

        try {

            Connection con = DBConnection.getConnection();

            String query =
            "SELECT b.booking_id, c.customer_name, e.event_name, " +
            "b.booking_date, " +
            "CASE " +
            "WHEN IFNULL(p.total_paid,0)=0 THEN 'Unpaid' " +
            "WHEN IFNULL(p.total_paid,0)>=b.total_amount THEN 'Paid' " +
            "ELSE 'Partial' END AS status " +
            "FROM booking b " +
            "JOIN customer c ON b.customer_id=c.customer_id " +
            "JOIN event e ON b.event_id=e.event_id " +
            "LEFT JOIN (" +
            "SELECT booking_id,SUM(amount) total_paid " +
            "FROM booking_payment " +
            "GROUP BY booking_id" +
            ") p ON b.booking_id=p.booking_id ";

            if (!bookingId.trim().isEmpty()) {
                query += " WHERE b.booking_id=?";
            }

            PreparedStatement ps = con.prepareStatement(query);

            if (!bookingId.trim().isEmpty()) {
                ps.setInt(1, Integer.parseInt(bookingId));
            }

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Vector<Object> row = new Vector<>();

                row.add(rs.getInt("booking_id"));
                row.add(rs.getString("customer_name"));
                row.add(rs.getString("event_name"));
                row.add(rs.getDate("booking_date"));
                row.add(rs.getString("status"));

                data.add(row);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return data;
    }

}