package dao;

import database.DBConnection;
import model.BookingService;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class BookingServiceDAO {

    public boolean addBookingService(BookingService bs) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "INSERT INTO booking_service(booking_id,service_id) VALUES(?,?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, bs.getBookingId());
            ps.setInt(2, bs.getServiceId());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}