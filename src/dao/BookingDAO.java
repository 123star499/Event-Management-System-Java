package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Vector;
import database.DBConnection;
import model.Booking;
public class BookingDAO {
    public boolean addBooking(Booking booking) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO booking(customer_id,event_id,"
                    + "booking_date,event_start_date,"
                    + "event_end_date,guest_count,total_amount)"
                    + " VALUES(?,?,?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, booking.getCustomerId());
            ps.setInt(2, booking.getEventId());
            ps.setDate(3, booking.getBookingDate());
            ps.setDate(4, booking.getEventStartDate());
            ps.setDate(5, booking.getEventEndDate());
            ps.setInt(6, booking.getGuestCount());
            ps.setDouble(7, booking.getTotalAmount());
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public Vector<Vector<Object>> getAllBookings() {
        Vector<Vector<Object>> data = new Vector<>();
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT b.booking_id,"
                    + "c.customer_id,"
                    + "c.customer_name,"
                    + "e.event_id,"
                    + "e.event_name,"
                    + "b.booking_date,"
                    + "b.event_start_date,"
                    + "b.event_end_date,"
                    + "b.guest_count,"
                    + "b.total_amount "
                    + "FROM booking b "
                    + "JOIN customer c "
                    + "ON b.customer_id = c.customer_id "
                    + "JOIN event e "
                    + "ON b.event_id = e.event_id";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                Vector<Object> row = new Vector<>();
                row.add(rs.getInt("booking_id"));
                row.add(rs.getInt("customer_id") + " - " + rs.getString("customer_name"));
                row.add(rs.getInt("event_id") + " - " + rs.getString("event_name"));
                row.add(rs.getDate("booking_date"));
                row.add(rs.getDate("event_start_date"));
                row.add(rs.getDate("event_end_date"));
                row.add(rs.getInt("guest_count"));
                row.add(rs.getDouble("total_amount"));
                data.add(row);
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
        return data;
    }
    public boolean updateBooking(Booking booking) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "UPDATE booking SET "
                    + "customer_id=?,"
                    + "event_id=?,"
                    + "booking_date=?,"
                    + "event_start_date=?,"
                    + "event_end_date=?,"
                    + "guest_count=?,"
                    + "total_amount=? "
                    + "WHERE booking_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, booking.getCustomerId());
            ps.setInt(2, booking.getEventId());
            ps.setDate(3, booking.getBookingDate());
            ps.setDate(4, booking.getEventStartDate());
            ps.setDate(5, booking.getEventEndDate());
            ps.setInt(6, booking.getGuestCount());
            ps.setDouble(7, booking.getTotalAmount());
            ps.setInt(8, booking.getBookingId());
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch(Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public Vector<String> getCustomerList() {
        Vector<String> customers = new Vector<>();
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT customer_id, customer_name "
                    + "FROM customer";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                customers.add(rs.getInt("customer_id") + " - " + rs.getString("customer_name"));
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
        return customers;
    }
    public Vector<String> getEventList() {
        Vector<String> events = new Vector<>();
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT event_id, event_name "
                    + "FROM event";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                events.add(rs.getInt("event_id") + " - " + rs.getString("event_name"));
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
        return events;
    }
    public double getEventAmount(int eventId) {
        double amount = 0;
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT event_amount FROM event WHERE event_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, eventId);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                amount = rs.getDouble("event_amount");
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
        return amount;
    }
    public Vector<String> getServicesByEvent(int eventId) {
        Vector<String> services = new Vector<>();
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT s.service_id, "
                    + "s.service_name, "
                    + "s.service_amount, "
                    + "v.vendor_name "
                    + "FROM event_service es "
                    + "INNER JOIN service s "
                    + "ON es.service_id=s.service_id "
                    + "INNER JOIN vendor v "
                    + "ON s.vendor_id=v.vendor_id "
                    + "WHERE es.event_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, eventId);
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                services.add(rs.getInt("service_id") + " - " + rs.getString("vendor_name") + " - " + rs.getString("service_name") + " (Rs. " + rs.getDouble("service_amount") + ")");
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
        return services;
    }
    public int getLastInsertedBookingId() {
        int bookingId = 0;
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT MAX(booking_id) AS booking_id "
                    + "FROM booking";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                bookingId = rs.getInt("booking_id");
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
        return bookingId;
    }
    public void saveBookingServices(int bookingId, Vector<Integer> serviceIds) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO booking_service "
                    + "(booking_id,service_id) "
                    + "VALUES(?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            for(Integer serviceId : serviceIds) {
                ps.setInt(1, bookingId);
                ps.setInt(2, serviceId);
                ps.executeUpdate();
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
    public boolean deleteBooking(int bookingId) {
        try {
            Connection con = DBConnection.getConnection();
            String query1 = "DELETE FROM booking_service "
                    + "WHERE booking_id=?";
            PreparedStatement ps1 = con.prepareStatement(query1);
            ps1.setInt(1, bookingId);
            ps1.executeUpdate();
            String query2 = "DELETE FROM booking "
                    + "WHERE booking_id=?";
            PreparedStatement ps2 = con.prepareStatement(query2);
            ps2.setInt(1, bookingId);
            int rows = ps2.executeUpdate();
            return rows > 0;
        } catch(Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public double getServiceAmount(int serviceId) {
        double amount = 0;
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT service_amount "
                    + "FROM service "
                    + "WHERE service_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, serviceId);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                amount = rs.getDouble("service_amount");
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
        return amount;
    }
    public Vector<Integer> getBookingServices(int bookingId) {
        Vector<Integer> serviceIds = new Vector<>();
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT service_id "
                    + "FROM booking_service "
                    + "WHERE booking_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, bookingId);
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                serviceIds.add(rs.getInt("service_id"));
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
        return serviceIds;
    }
    public boolean updateBookingServices(int bookingId, Vector<Integer> serviceIds) {
        try {
            Connection con = DBConnection.getConnection();
            String deleteQuery = "DELETE FROM booking_service "
                    + "WHERE booking_id=?";
            PreparedStatement ps1 = con.prepareStatement(deleteQuery);
            ps1.setInt(1, bookingId);
            ps1.executeUpdate();
            saveBookingServices(bookingId, serviceIds);
            return true;
        } catch(Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public boolean checkDuplicateBooking(int customerId, int eventId, java.sql.Date startDate, java.sql.Date endDate) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT COUNT(*) FROM booking "
                    + "WHERE customer_id=? "
                    + "AND event_id=? "
                    + "AND event_start_date=? "
                    + "AND event_end_date=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, customerId);
            ps.setInt(2, eventId);
            ps.setDate(3, startDate);
            ps.setDate(4, endDate);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public boolean checkDuplicateBookingForUpdate(int customerId, int eventId, java.sql.Date startDate, java.sql.Date endDate, int bookingId) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT COUNT(*) FROM booking "
                    + "WHERE customer_id=? "
                    + "AND event_id=? "
                    + "AND event_start_date=? "
                    + "AND event_end_date=? "
                    + "AND booking_id!=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, customerId);
            ps.setInt(2, eventId);
            ps.setDate(3, startDate);
            ps.setDate(4, endDate);
            ps.setInt(5, bookingId);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public boolean checkPaymentExists(int bookingId) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT COUNT(*) FROM booking_payment "
                    + "WHERE booking_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, bookingId);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}