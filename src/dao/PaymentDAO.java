package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Vector;

import database.DBConnection;
import model.Payment;

public class PaymentDAO {

    Connection con;

    public PaymentDAO() {
        con = DBConnection.getConnection();
    }

    // 1. CREATE (Save)
    public boolean addPayment(Payment payment) {
        String query = "INSERT INTO booking_payment (booking_id, payment_date, amount, payment_mode) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, payment.getBookingId());
            ps.setDate(2, payment.getPaymentDate());
            ps.setDouble(3, payment.getAmount());
            ps.setString(4, payment.getPaymentMode());
            return ps.executeUpdate() > 0;
        } catch(Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // 2. READ ALL (For JTable)
    public Vector<Payment> getAllPayments() {
        Vector<Payment> paymentList = new Vector<>();
        String query = "SELECT bp.payment_id, bp.booking_id, c.customer_name, "
        + "bp.payment_date, bp.amount, bp.payment_mode "
        + "FROM booking_payment bp "
        + "INNER JOIN booking b ON bp.booking_id = b.booking_id "
        + "INNER JOIN customer c ON b.customer_id = c.customer_id";
        
        try (PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Payment p = new Payment(
                        rs.getInt("payment_id"),
                        rs.getInt("booking_id"),
                         rs.getString("customer_name"),
                        rs.getDate("payment_date"),
                        rs.getDouble("amount"),
                        rs.getString("payment_mode")
                );
                paymentList.add(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return paymentList;
    }

    // 3. UPDATE
    public boolean updatePayment(Payment payment) {
        String query = "UPDATE booking_payment SET booking_id=?, payment_date=?, amount=?, payment_mode=? WHERE payment_id=?";
        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, payment.getBookingId());
            ps.setDate(2, payment.getPaymentDate());
            ps.setDouble(3, payment.getAmount());
            ps.setString(4, payment.getPaymentMode());
            ps.setInt(5, payment.getPaymentId());
            return ps.executeUpdate() > 0;
        } catch(Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // 4. DELETE
    public boolean deletePayment(int paymentId) {
        String query = "DELETE FROM booking_payment WHERE payment_id=?";
        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, paymentId);
            return ps.executeUpdate() > 0;
        } catch(Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // GET BOOKING LIST FOR COMBOBOX (Updated to show Customer Name)
    public Vector<String> getBookingList() {
        Vector<String> data = new Vector<>();
        
        // SQL JOIN query to get both Booking ID and Customer Name
        // Note: Please check your actual table and column names for 'customer' and 'customer_name'
        String query = "SELECT b.booking_id, c.customer_name " +
                       "FROM booking b " +
                       "INNER JOIN customer c ON b.customer_id = c.customer_id";

        try (PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            
            while(rs.next()) {
                // This will format it as: "1 - Arjun Singh" instead of "1 - Booking"
                String displayText = rs.getInt("booking_id") + " - " + rs.getString("customer_name");
                data.add(displayText);
            }
            
        } catch(Exception e) {
            e.printStackTrace();
        }
        
        return data;
    }

    // NAYA METHOD: Get Financial Details for a Booking
    public double[] getFinancialDetails(int bookingId) {
        // details[0] = Total Amount, details[1] = Total Paid Amount
        double[] details = new double[]{0.0, 0.0}; 
        
        // Query: booking table se total layega, aur payment table se sum karega
        String query = "SELECT b.total_amount, COALESCE(SUM(p.amount), 0) AS paid_amount " +
                       "FROM booking b " +
                       "LEFT JOIN booking_payment p ON b.booking_id = p.booking_id " +
                       "WHERE b.booking_id = ? " +
                       "GROUP BY b.booking_id, b.total_amount";

        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, bookingId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    details[0] = rs.getDouble("total_amount");
                    details[1] = rs.getDouble("paid_amount");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return details;
    }
}