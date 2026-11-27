package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Vector;
import database.DBConnection;
import model.Event;
public class EventDAO {
    public boolean addEvent(Event event) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO event(event_name,event_amount) VALUES(?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, event.getEventName());
            ps.setDouble(2, event.getEventAmount());
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public Vector<Vector<Object>> getAllEvents() {
        Vector<Vector<Object>> data = new Vector<>();
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM event";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                row.add(rs.getInt("event_id"));
                row.add(rs.getString("event_name"));
                row.add(rs.getDouble("event_amount"));
                data.add(row);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return data;
    }
    public boolean updateEvent(Event event) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "UPDATE event SET event_name=?, event_amount=? WHERE event_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, event.getEventName());
            ps.setDouble(2, event.getEventAmount());
            ps.setInt(3, event.getEventId());
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public boolean deleteEvent(int eventId) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "DELETE FROM event WHERE event_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, eventId);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public boolean isValueExists(String columnName, String value) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM event WHERE " + columnName + "=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, value);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch(Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public boolean isValueExistsForUpdate(String columnName, String value, int eventId) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM event WHERE " + columnName + "=? AND event_id<>?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, value);
            ps.setInt(2, eventId);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch(Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}