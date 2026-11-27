package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Vector;

import javax.swing.JOptionPane;

import database.DBConnection;
import model.Vendor;

public class VendorDAO {

    // ADD VENDOR
    public boolean addVendor(Vendor vendor) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "INSERT INTO vendor(vendor_name,mobile) VALUES(?,?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, vendor.getVendorName());
            ps.setString(2, vendor.getMobile());

            int rows = ps.executeUpdate();

            return rows > 0;

        }
        catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }


    // VIEW VENDORS
    public void viewVendors() {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "SELECT * FROM vendor";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getInt("vendor_id") + " | " +
                        rs.getString("vendor_name") + " | " +
                        rs.getString("mobile")
                );
            }

        }
        catch (Exception e) {

            e.printStackTrace();
        }
    }


    // GET ALL VENDORS
    public Vector<Vector<Object>> getAllVendor() {

        Vector<Vector<Object>> data =
                new Vector<>();

        try {

            Connection con =
                    DBConnection.getConnection();

            String query =
                    "SELECT vendor_id,vendor_name,mobile " +
                    "FROM vendor " +
                    "ORDER BY vendor_id";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                Vector<Object> row =
                        new Vector<>();

                row.add(rs.getInt("vendor_id"));

                row.add(rs.getString("vendor_name"));

                row.add(rs.getString("mobile"));

                data.add(row);
            }

        }
        catch (Exception e) {

            e.printStackTrace();
        }

        return data;
    }


    // UPDATE VENDOR
    public boolean updateVendor(Vendor vendor) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String query =
                    "UPDATE vendor " +
                    "SET vendor_name=?, mobile=? " +
                    "WHERE vendor_id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, vendor.getVendorName());

            ps.setString(2, vendor.getMobile());

            ps.setInt(3, vendor.getVendorId());

            int rows =
                    ps.executeUpdate();

            return rows > 0;

        }
        catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }


    // DELETE VENDOR
    public boolean deleteVendor(int vendorId) {

        try {

            System.out.println(
                    "Trying to delete ID = " + vendorId);

            Connection con =
                    DBConnection.getConnection();

            String query =
                    "DELETE FROM vendor WHERE vendor_id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, vendorId);

            int rows =
                    ps.executeUpdate();

            return rows > 0;

        }
        catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Vendor has booking records. Delete booking first."
            );

            e.printStackTrace();
        }

        return false;
    }


    // GET VENDOR LIST
    public Vector<String> getVendorList() {

        Vector<String> vendors =
                new Vector<>();

        try {

            Connection con =
                    DBConnection.getConnection();

            String query =
                    "SELECT vendor_id,vendor_name " +
                    "FROM vendor " +
                    "ORDER BY vendor_name ASC";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                vendors.add(
                        rs.getInt("vendor_id")
                        + " - "
                        + rs.getString("vendor_name")
                );
            }

        }
        catch (Exception e) {

            e.printStackTrace();
        }

        return vendors;
    }
}