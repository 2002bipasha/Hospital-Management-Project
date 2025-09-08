package Dao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import Model.Room;
import Util.DBconnection;
public class Roomdao {
	 
	    public void addRoom (Room room)
	  {
	        String sql = "INSERT INTO Room (room_number, room_type, price, status) VALUES (?, ?, ?, ?)";
	        try (Connection con = DBconnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {
	            ps.setString(1, room.getRoomNumber());
	            ps.setString(2, room.getRoomType());
	            ps.setDouble(3, room.getPrice());
	            ps.setString(4, room.getStatus());
	            ps.executeUpdate();
	            System.out.println("Room added successfully!");
	        } 
	        catch (Exception e) 
	        {
	            e.printStackTrace();
	        }
	    }

	
	    public List<Room> getAllRooms() 
	    {
	        List<Room> rooms = new ArrayList<>();
	        String sql = "SELECT * FROM Room";
	        try (Connection con = DBconnection.getConnection();
	             Statement st = con.createStatement();
	             ResultSet rs = st.executeQuery(sql)) {
	            while (rs.next()) {
	                Room room = new Room(
	                    rs.getInt("room_id"),
	                    rs.getString("room_number"),
	                    rs.getString("room_type"),
	                    rs.getDouble("price"),
	                    rs.getString("status")
	                );
	                rooms.add(room);
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return rooms;
	    }

	 
	    public Room getRoomById(int id) {
	        String sql = "SELECT * FROM Room WHERE room_id=?";
	        try (Connection con = DBconnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {
	            ps.setInt(1, id);
	            ResultSet rs = ps.executeQuery();
	            if (rs.next()) {
	                return new Room(
	                    rs.getInt("room_id"),
	                    rs.getString("room_number"),
	                    rs.getString("room_type"),
	                    rs.getDouble("price"),
	                    rs.getString("status")
	                );
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return null;
	    }

	    public void updateRoomStatus(int id, String status) {
	        String sql = "UPDATE Room SET status=? WHERE room_id=?";
	        try (Connection con = DBconnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {
	            ps.setString(1, status);
	            ps.setInt(2, id);
	            ps.executeUpdate();
	            System.out.println("Room status updated!");
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
}
