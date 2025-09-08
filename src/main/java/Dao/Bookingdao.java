package Dao;
import Model.Booking;
import Util.DBconnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Bookingdao {
	public void addBooking(Booking booking) {
        String sql = "INSERT INTO Booking (guest_id, room_id, check_in, check_out, total_amount, status) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, booking.getGuestId());
            ps.setInt(2, booking.getRoomId());
            ps.setDate(3, booking.getCheckIn());
            ps.setDate(4, booking.getCheckOut());
            ps.setDouble(5, booking.getTotalAmount());
            ps.setString(6, booking.getStatus());
            ps.executeUpdate();
            System.out.println("Booking created successfully!");
        } 
        catch (Exception e) 
        {
        e.printStackTrace();
        }
    }

 
    public List<Booking> getAllBookings() {
        List<Booking> list = new ArrayList<>();
        String sql = "SELECT * FROM Booking";
        try (Connection con = DBconnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql))
        {

            while (rs.next()) 
            {
                Booking booking = new Booking();
                booking.setBookingId(rs.getInt("booking_id"));
                booking.setGuestId(rs.getInt("guest_id"));
                booking.setRoomId(rs.getInt("room_id"));
                booking.setCheckIn(rs.getDate("check_in"));
                booking.setCheckOut(rs.getDate("check_out"));
                booking.setTotalAmount(rs.getDouble("total_amount"));
                booking.setStatus(rs.getString("status"));
                list.add(booking);
            }
        } 
        catch (Exception e) 
        {
            e.printStackTrace();
        }
        return list;
    }

   
    public void cancelBooking(int bookingId) {
        String sql = "UPDATE Booking SET status='Cancelled' WHERE booking_id=?";
        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, bookingId);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Booking cancelled successfully!");
            } else {
                System.out.println("Booking not found.");
            }
        } 
        catch (Exception e) 
        {
            e.printStackTrace();
        }
    }

}
