package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Vector;

import database.DBConnection;
import model.EventTeam;

public class EventTeamDAO {

    Connection con;

    public EventTeamDAO() {

        con = DBConnection.getConnection();
    }

    // SAVE
    public boolean addEventTeam(EventTeam team) {

        try {

            String query =
                    "INSERT INTO event_team "
                    + "(booking_id, staff_id) "
                    + "VALUES (?, ?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(
                    1,
                    team.getBookingId());

            ps.setInt(
                    2,
                    team.getStaffId());

            return ps.executeUpdate() > 0;

        } catch(Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    // TABLE DATA
    public Vector<Vector<Object>> getAllEventTeams() {

        Vector<Vector<Object>> data =
                new Vector<>();

        try {

            String query =
                    "SELECT et.team_id, "
                    + "et.booking_id, "
                    + "s.staff_name "
                    + "FROM event_team et "
                    + "INNER JOIN staff s "
                    + "ON et.staff_id = s.staff_id";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ResultSet rs =
                    ps.executeQuery();

            while(rs.next()) {

                Vector<Object> row =
                        new Vector<>();

                row.add(
                        rs.getInt("team_id"));

                row.add(
                        rs.getInt("booking_id"));

                row.add(
                        rs.getString("staff_name"));

                data.add(row);
            }

        } catch(Exception e) {

            e.printStackTrace();
        }

        return data;
    }

    // UPDATE
    public boolean updateEventTeam(
            EventTeam team) {

        try {

            String query =
                    "UPDATE event_team "
                    + "SET booking_id=?, "
                    + "staff_id=? "
                    + "WHERE team_id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(
                    1,
                    team.getBookingId());

            ps.setInt(
                    2,
                    team.getStaffId());

            ps.setInt(
                    3,
                    team.getTeamId());

            return ps.executeUpdate() > 0;

        } catch(Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    // DELETE
    public boolean deleteEventTeam(
            int teamId) {

        try {

            String query =
                    "DELETE FROM event_team "
                    + "WHERE team_id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(
                    1,
                    teamId);

            return ps.executeUpdate() > 0;

        } catch(Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    // BOOKING COMBO
    public String[] getBookingList() {
        Vector<String> data = new Vector<>();
        try {
                String query = "SELECT booking_id FROM booking";
                PreparedStatement ps = con.prepareStatement(query);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                data.add(rs.getInt("booking_id") + " - Booking");
                }
        } catch (Exception e) {
                e.printStackTrace();
        }
        return data.toArray(new String[0]);
        }

    // STAFF COMBO
    public String[] getStaffList() {
        Vector<String> data = new Vector<>();
        try {
                String query = "SELECT staff_id, staff_name FROM staff";
                PreparedStatement ps = con.prepareStatement(query);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                data.add(rs.getInt("staff_id") + " - " + rs.getString("staff_name"));
                }
        } catch (Exception e) {
                e.printStackTrace();
        }
        return data.toArray(new String[0]);
        }

    // DUPLICATE CHECK
    public boolean isStaffAlreadyAssigned(
            int bookingId,
            int staffId) {

        try {

            String query =
                    "SELECT * "
                    + "FROM event_team "
                    + "WHERE booking_id=? "
                    + "AND staff_id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(
                    1,
                    bookingId);

            ps.setInt(
                    2,
                    staffId);

            ResultSet rs =
                    ps.executeQuery();

            return rs.next();

        } catch(Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    // DUPLICATE CHECK FOR UPDATE
    public boolean isStaffAlreadyAssignedForUpdate(
            int bookingId,
            int staffId,
            int teamId) {

        try {

            String query =
                    "SELECT * "
                    + "FROM event_team "
                    + "WHERE booking_id=? "
                    + "AND staff_id=? "
                    + "AND team_id<>?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(
                    1,
                    bookingId);

            ps.setInt(
                    2,
                    staffId);

            ps.setInt(
                    3,
                    teamId);

            ResultSet rs =
                    ps.executeQuery();

            return rs.next();

        } catch(Exception e) {

            e.printStackTrace();
        }

        return false;
    }
}