package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Vector;

import database.DBConnection;
import model.EventService;
public class EventServiceDAO {
    Connection con;
    public EventServiceDAO() {
        con = DBConnection.getConnection();
    }
    public boolean addEventService(EventService eventService) {
        try {
            String query = "INSERT INTO event_service(event_id, service_id) VALUES(?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, eventService.getEventId());
            ps.setInt(2, eventService.getServiceId());
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public void viewEventServices() {
        try {
            String query = "SELECT * FROM event_service";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                System.out.println(
                        rs.getInt("event_id") + " | " +
                        rs.getInt("service_id"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Vector<String> getEventList() {

        Vector<String> list = new Vector<>();

        list.add("Select Event");

        try {

            String query =
                    "SELECT * FROM event ORDER BY event_id";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ResultSet rs =
                    ps.executeQuery();

            while(rs.next()) {

                list.add(
                        rs.getInt("event_id")
                        + " - "
                        + rs.getString("event_name"));
            }

        }
        catch(Exception e) {

            e.printStackTrace();
        }

        return list;
    }

    public Vector<String> getServiceList() {

        Vector<String> list = new Vector<>();

        list.add("Select Service");

        try {

            String query =
                    "SELECT * FROM service ORDER BY service_id";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ResultSet rs =
                    ps.executeQuery();

            while(rs.next()) {

                list.add(
                        rs.getInt("service_id")
                        + " - "
                        + rs.getString("service_name"));
            }

        }
        catch(Exception e) {

            e.printStackTrace();
        }

        return list;
    }

    public Vector<Vector<Object>> getAllMappings() {

        Vector<Vector<Object>> data = new Vector<>();

        try {

            String query =
                    "SELECT " +
                    "e.event_id, " +
                    "e.event_name, " +
                    "s.service_id, " +
                    "s.service_name " +
                    "FROM event_service es " +
                    "INNER JOIN event e " +
                    "ON es.event_id=e.event_id " +
                    "INNER JOIN service s " +
                    "ON es.service_id=s.service_id " +
                    "ORDER BY e.event_id,s.service_id";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ResultSet rs =
                    ps.executeQuery();

            while(rs.next()) {

                Vector<Object> row = new Vector<>();

                row.add(rs.getInt("event_id"));
                row.add(rs.getString("event_name"));
                row.add(rs.getInt("service_id"));
                row.add(rs.getString("service_name"));

                data.add(row);
            }

        }
        catch(Exception e) {

            e.printStackTrace();
        }

        return data;
    }

    public boolean checkDuplicate(int eventId, int serviceId) {

        try {

            String query =
                    "SELECT * FROM event_service " +
                    "WHERE event_id=? AND service_id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, eventId);
            ps.setInt(2, serviceId);

            ResultSet rs =
                    ps.executeQuery();

            return rs.next();

        }
        catch(Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    public boolean deleteEventService(int eventId, int serviceId) {

        try {

            String query =
                    "DELETE FROM event_service " +
                    "WHERE event_id=? AND service_id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, eventId);
            ps.setInt(2, serviceId);

            return ps.executeUpdate() > 0;

        }
        catch(Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    public Vector<Vector<Object>> searchMappings(String keyword) {

        Vector<Vector<Object>> data = new Vector<>();

        try {

            String query =
                    "SELECT " +
                    "e.event_id, " +
                    "e.event_name, " +
                    "s.service_id, " +
                    "s.service_name " +
                    "FROM event_service es " +
                    "INNER JOIN event e ON es.event_id=e.event_id " +
                    "INNER JOIN service s ON es.service_id=s.service_id " +
                    "WHERE e.event_name LIKE ? " +
                    "OR s.service_name LIKE ? " +
                    "ORDER BY e.event_id,s.service_id";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            ResultSet rs =
                    ps.executeQuery();

            while(rs.next()) {

                Vector<Object> row = new Vector<>();

                row.add(rs.getInt("event_id"));
                row.add(rs.getString("event_name"));
                row.add(rs.getInt("service_id"));
                row.add(rs.getString("service_name"));

                data.add(row);
            }

        }
        catch(Exception e) {

            e.printStackTrace();
        }

        return data;
    }
}