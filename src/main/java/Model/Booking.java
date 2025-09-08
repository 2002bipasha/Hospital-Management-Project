package Model;
import java.sql.Date;
public class Booking {
	private int bookingId;
    private int guestId;
    private int roomId;
    private Date checkInDate;
    private Date checkOutDate;
    private double totalAmount;
    private String status;
    
    
    public Booking(int guestId, int roomId, Date checkIn, Date checkOut, double totalAmount, String status) {
        this.guestId = guestId;
        this.roomId = roomId;
        this.checkInDate = checkIn;
        this.checkOutDate = checkOut;
        this.totalAmount = totalAmount;
        this.status = status;

}

    public Booking() {
    	super();	
    }

	public int getBookingId() {
		return bookingId;
	}

	public void setBookingId(int bookingId) {
		this.bookingId = bookingId;
	}

	public int getGuestId() {
		return guestId;
	}

	public void setGuestId(int guestId) {
		this.guestId = guestId;
	}

	public int getRoomId() {
		return roomId;
	}

	public void setRoomId(int roomId) {
		this.roomId = roomId;
	}

	public Date getCheckIn() {
		return checkInDate;
	}

	public void setCheckIn(Date checkIn) {
		this.checkInDate = checkIn;
	}

	public Date getCheckOut() {
		return checkOutDate;
	}

	public void setCheckOut(Date checkOut) {
		this.checkOutDate = checkOut;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) 
	{
		this.status = status;
	}
		
		@Override
	    public String toString() 
		{
	        return "Booking{" +"id=" + bookingId +  ", guestId=" + guestId +", roomId=" + roomId + ", checkIn=" + checkInDate +", checkOut=" + checkOutDate +", totalAmount=" + totalAmount +", status='" + status + '\'' +'}';	               	                	                	                	                         	               	                
	    }
	}
