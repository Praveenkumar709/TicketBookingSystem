package com.booking.dao;

import com.booking.model.Booking;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import com.booking.util.DBUtil;

public class BookingDAO {

    public boolean saveBooking(Booking booking) {
        try (Connection con = DBUtil.getConnection()) {
            String query = "INSERT INTO bookings (ID, TRANSPORT_TYPE, DEPARTURE, DESTINATION, TRAVEL_DATE, USER_ID) " +"VALUES (bookings_seq.NEXTVAL, ?, ?, ?, TO_DATE(?, 'YYYY-MM-DD'), ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, booking.getTransport());
            ps.setString(2, booking.getDeparture());
            ps.setString(3, booking.getDestination());
            ps.setString(4, booking.getDate());
            ps.setInt(5, booking.getUserId());

            int result = ps.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}

