package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Vector;
import javax.swing.JOptionPane;
import database.DBConnection;
import model.Customer;
public class CustomerDAO {
    public boolean addCustomer(Customer customer) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO customer(customer_name,aadhar,mobile,email,address) VALUES(?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, customer.getCustomerName());
            ps.setString(2, customer.getAadhar());
            ps.setString(3, customer.getMobile());
            ps.setString(4, customer.getEmail());
            ps.setString(5, customer.getAddress());
            int rows = ps.executeUpdate();
            if (rows > 0) {
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public void viewCustomers() {
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM customer";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                System.out.println(
                        rs.getInt("customer_id") + " | " +
                        rs.getString("customer_name") + " | " +
                        rs.getString("mobile") + " | " +
                        rs.getString("email"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public Vector<Vector<Object>> getAllCustomers() {
        Vector<Vector<Object>> data = new Vector<>();
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM customer";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                row.add(rs.getInt("customer_id"));
                row.add(rs.getString("customer_name"));
                row.add(rs.getString("aadhar"));
                row.add(rs.getString("mobile"));
                row.add(rs.getString("email"));
                row.add(rs.getString("address"));
                data.add(row);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return data;
    }
    public boolean updateCustomer(Customer customer) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "UPDATE customer SET customer_name=?,aadhar=?,mobile=?,email=?,address=? WHERE customer_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, customer.getCustomerName());
            ps.setString(2, customer.getAadhar());
            ps.setString(3, customer.getMobile());
            ps.setString(4, customer.getEmail());
            ps.setString(5, customer.getAddress());
            ps.setInt(6, customer.getCustomerId());
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public boolean deleteCustomer(int customerId) {
        try {
            System.out.println("Trying to delete ID = " + customerId);
            Connection con = DBConnection.getConnection();
            String query = "DELETE FROM customer WHERE customer_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, customerId);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Customer has booking records. Delete booking first.");
            e.printStackTrace();
        }
        return false;
    }
    public boolean isAadharExists(String aadhar) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM customer WHERE aadhar=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, aadhar);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch(Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public boolean isMobileExists(String mobile) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM customer WHERE mobile=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, mobile);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch(Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public boolean isEmailExists(String email) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM customer WHERE email=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch(Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public boolean isAadharExistsForUpdate(String aadhar,int customerId) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM customer WHERE aadhar=? AND customer_id<>?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, aadhar);
            ps.setInt(2, customerId);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch(Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public boolean isMobileExistsForUpdate(String mobile, int customerId) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM customer WHERE mobile=? AND customer_id<>?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, mobile);
            ps.setInt(2, customerId);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch(Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public boolean isEmailExistsForUpdate(String email, int customerId) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM customer WHERE email=? AND customer_id<>?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, email);
            ps.setInt(2, customerId);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch(Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}