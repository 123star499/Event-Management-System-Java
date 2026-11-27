package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Vector;
import javax.swing.JOptionPane;
import database.DBConnection;
import model.Service;
public class ServiceDAO {
    public boolean addService(Service service) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO service(service_name,service_amount,vendor_id) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, service.getServiceName());
            ps.setDouble(2, service.getServiceAmount());
            ps.setInt(3, service.getVendorId());
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public Vector<Vector<Object>> getAllService() {
        Vector<Vector<Object>> data = new Vector<>();
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT service.service_id, service.service_name, service.service_amount, " +
                           "CONCAT(vendor.vendor_id, ' - ', vendor.vendor_name) AS vendor " +
                           "FROM service JOIN vendor ON service.vendor_id = vendor.vendor_id";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                row.add(rs.getInt("service_id"));
                row.add(rs.getString("service_name"));
                row.add(rs.getDouble("service_amount"));
                row.add(rs.getString("vendor"));
                data.add(row);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return data;
    }
    public boolean updateService(Service service) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "UPDATE service SET service_name=?, service_amount=?, vendor_id=? WHERE service_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, service.getServiceName());
            ps.setDouble(2, service.getServiceAmount());
            ps.setInt(3, service.getVendorId());
            ps.setInt(4, service.getServiceId());
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public boolean deleteService(int serviceId) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "DELETE FROM service WHERE service_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, serviceId);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Service has booking records. Delete booking first.");
            e.printStackTrace();
        }
        return false;
    }

    public Vector<String> getServiceList() {

        Vector<String> services = new Vector<>();

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT service_name FROM service ORDER BY service_name";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                services.add(rs.getString("service_name"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return services;
    }
}