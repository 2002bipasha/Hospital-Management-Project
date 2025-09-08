package Model;

public class Guest {

		private int guestId;
	    private String name;
	    private String phone;
	    private String email;
	    private String address;

	    // Constructor
	    public Guest(String name, String phone, String email, String address) {
	        this.name = name;
	        this.phone = phone;
	        this.email = email;
	        this.address = address;
	    }

	    // Empty constructor
	    public Guest() {}

	    // Getters & Setters
	    public int getGuestId() { return guestId; }
	    public void setGuestId(int guestId) { this.guestId = guestId; }

	    public String getName() { return name; }
	    public void setName(String name) { this.name = name; }

	    public String getPhone() { return phone; }
	    public void setPhone(String phone) { this.phone = phone; }

	    public String getEmail() { return email; }
	    public void setEmail(String email) { this.email = email; }

	    public String getAddress() { return address; }
	    public void setAddress(String address) { this.address = address; }

	    @Override
	    public String toString() {
	        return "Guest{" +
	                "guestId=" + guestId +
	                ", name='" + name + '\'' +
	                ", phone='" + phone + '\'' +
	                ", email='" + email + '\'' +
	                ", address='" + address + '\'' +
	                '}';
	    }
	}

