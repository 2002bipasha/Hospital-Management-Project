package Service;
import Dao.Bookingdao;
import Model.Booking;
import java.util.List;


public class Bookingservice {
	 private Bookingdao bookingdao = new Bookingdao();

	    public void addBooking(Booking booking) {
	        bookingdao.addBooking(booking);
	    }
	    public List<Booking> getAllBookings() 
	    {
	        return bookingdao.getAllBookings();
	    }
	    public void cancelBooking(int bookingId) {
	        bookingdao.cancelBooking(bookingId);
	    }
	}


