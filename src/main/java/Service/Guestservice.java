package Service;
import Dao.Guestdao;
import Model.Guest;
import java.util.List;

public class Guestservice {
	    private final Guestdao guestDao;

	    public Guestservice(Guestdao guestDao)
	    {
	        this.guestDao=guestDao;
	    }

	    //Register a new guest
	    
	    public void registerGuest(String name, String phone, String email, String address) 
	    {
	        Guest guest = new Guest(name, phone, email, address);
	        guestDao.addGuest(guest);
	    }

	    //Find guest by ID
	    
	    public Guest findGuest(int id)
	    {
	        return guestDao.getGuestById(id);
	    }

	    //List all guest
	    
	    public List<Guest> listGuests() 
	    {
	        return guestDao.getAllGuests();
	    }
	}


