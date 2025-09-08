package Dao;
import Model.Guest;
import Util.DBconnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Guestdao {
	    //Add guest
	
	    public void addGuest(Guest guest) {
	        String sql = "INSERT INTO Guest (name, phone, email, address) VALUES (?, ?, ?, ?)";
	        try (Connection con = DBconnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {

	            ps.setString(1, guest.getName());
	            ps.setString(2, guest.getPhone());
	            ps.setString(3, guest.getEmail());
	            ps.setString(4, guest.getAddress());

	            ps.executeUpdate();
	            System.out.println("Guest added successfully!");

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    //Get guest by ID
	    public Guest getGuestById(int id) {
	        String sql = "SELECT * FROM Guest WHERE guest_id = ?";
	        try (Connection con = DBconnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {

	            ps.setInt(1, id);
	            ResultSet rs = ps.executeQuery();

	            if (rs.next()) {
	                Guest guest = new Guest();
	                guest.setGuestId(rs.getInt("guest_id"));
	                guest.setName(rs.getString("name"));
	                guest.setPhone(rs.getString("phone"));
	                guest.setEmail(rs.getString("email"));
	                guest.setAddress(rs.getString("address"));
	                return guest;
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return null;
	    }

	    //Get all guests
	    
	    public List<Guest> getAllGuests() {
	        List<Guest> guests = new ArrayList<>();
	        String sql = "SELECT * FROM Guest";
	        try (Connection con = DBconnection.getConnection();
	             Statement stmt = con.createStatement();
	             ResultSet rs = stmt.executeQuery(sql)) {

	            while (rs.next()) {
	                Guest guest = new Guest();
	                guest.setGuestId(rs.getInt("guest_id"));
	                guest.setName(rs.getString("name"));
	                guest.setPhone(rs.getString("phone"));
	                guest.setEmail(rs.getString("email"));
	                guest.setAddress(rs.getString("address"));
	                guests.add(guest);
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return guests;
	    }
	}
