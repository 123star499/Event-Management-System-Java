package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Vector;
import javax.swing.JOptionPane;
import database.DBConnection;
import model.Staff;
public class StaffDAO {
    public boolean addStaff(Staff staff) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO staff(staff_name,role,mobile) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, staff.getStaffName());
            ps.setString(2, staff.getRole());
            ps.setString(3, staff.getMobile());
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public void viewStaff() {
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM staff";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                System.out.println(
                        rs.getInt("staff_id") + " | " +
                        rs.getString("staff_name") + " | " +
                        rs.getString("role") + " | " +
                        rs.getString("mobile"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public Vector<Vector<Object>> getAllStaff(){
        Vector<Vector<Object>> data = new Vector<>();
        try{
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM staff";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                row.add(rs.getInt("staff_id"));
                row.add(rs.getString("staff_name"));
                row.add(rs.getString("role"));
                row.add(rs.getString("mobile"));
                data.add(row);
            }
        } catch (Exception e){
            e.printStackTrace();
        }
        return data;
    }
    public boolean updateStaff(Staff staff){
        try{
            Connection con = DBConnection.getConnection();
            String query = "UPDATE staff SET staff_name=?,role=?,mobile=? WHERE staff_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, staff.getStaffName());
            ps.setString(2, staff.getRole());
            ps.setString(3, staff.getMobile());
            ps.setInt(4, staff.getStaffId());
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }
    public boolean deleteStaff(int staffId){
        try{
            System.out.println("Trying to delete ID = " + staffId);
            Connection con = DBConnection.getConnection();
            String query = "DELETE FROM staff WHERE staff_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, staffId);
            int rows = ps.executeUpdate();
            return rows > 0 ;
        } catch(Exception e){
            JOptionPane.showMessageDialog(null, "Staff has booking records. delete booking first.");
            e.printStackTrace();
        }
        return false;
    }
}