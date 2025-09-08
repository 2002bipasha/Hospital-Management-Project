package Service;
import Dao.Roomdao;
import Model.Room;
import java.util.List;

public class Roomservice {
	 private Roomdao roomDAO = new Roomdao();

	    public void addRoom(Room room) {
	        roomDAO.addRoom(room);
	    }
	    public List<Room> getAllRooms() {
	        return roomDAO.getAllRooms();
	    }

	    public Room getRoomById(int id) {
	        return roomDAO.getRoomById(id);
	    }

	    public void updateRoomStatus(int id, String status) {
	        roomDAO.updateRoomStatus(id, status);
	    }

}
