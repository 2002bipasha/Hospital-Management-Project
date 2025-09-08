package Main;

import Dao.Guestdao;
import Dao.Roomdao;
import Dao.Bookingdao;
import Dao.Paymentdao;


import Model.Guest;
import Model.Room;
import Model.Booking;
import Model.Payment;

import java.sql.Connection;
import java.time.LocalDateTime;

import Service.Guestservice;
import Service.Roomservice;
import Service.Bookingservice;
import Service.Paymentservice;

import java.util.List;
import java.util.Scanner;


public class Hotelmain {
		    public static void main(String[] args) 
		    {
		        Scanner sc = new Scanner(System.in);		      
		        Guestdao guestDao= new Guestdao();
		        Guestservice guestService=new Guestservice(guestDao);
		        Roomdao Roomdao= new Roomdao();
		        Roomservice roomService= new Roomservice(Roomdao);
		        Bookingdao bookingDao= new Bookingdao();
		        Bookingservice bookingService = new Bookingservice(bookingDao);
		        Paymentdao paymentDao= new Paymentdao();
		        Paymentservice paymentService = new Paymentservice(paymentDao);

		        while (true)
		        {
		            System.out.println("\n=== HOTEL MANAGEMENT SYSTEM ===");
		            System.out.println("1. Add Guest");
		            System.out.println("3. List All Guests");
		            System.out.println("4. Add Room");
		            System.out.println("5. List Rooms");
		            System.out.println("6. Update Room Status");
		            System.out.println("7. create booking");
		            System.out.println("8. List booking");
		            System.out.println("9. cancel booking");
		            System.out.println("10. Add Payment");
		            System.out.println("11. List Payments");
		            System.out.println("12. Exit");
		            System.out.print("Enter choice: ");
		            
		            int choice = sc.nextInt();
		            sc.nextLine();
		            
		            switch (choice) 
		            {
		                case 1: 
		                    System.out.print("Enter name: ");
		                    String name = sc.nextLine();
		                    System.out.print("Enter phone: ");
		                    String phone = sc.nextLine();
		                    System.out.print("Enter email: ");
		                    String email = sc.nextLine();
		                    System.out.print("Enter address: ");
		                    String address = sc.nextLine();
		                    guestService.registerGuest(name, phone, email, address);
		                    break;
		         
		                case 2:
		                    System.out.print("Enter Guest ID: ");
		                    int id = sc.nextInt();
		                    Guest g = guestService.findGuest(id);
		                    System.out.println(g != null ? g : "Guest not found.");
		                    break;
		                
		                case 3:
		                	
		                    System.out.print("Enter room number: ");
		                    String roomNo = sc.nextLine();
		                    System.out.print("Enter room type (Single/Double): ");
		                    String type = sc.nextLine();
		                    System.out.print("Enter price: ");
		                    double price = sc.nextDouble();
		                    sc.nextLine();

		                    Room room = new Room(roomNo, type, price, "Available");
		                    roomService.addRoom(room);
		                    break;

		                case 4:
		                    List<Room> rooms = roomService.getAllRooms();
		                    for (Room r : rooms) {
		                        System.out.println(r);
		                    }
		                    break;

		                case 5:
		                    System.out.print("Enter room ID to update: ");
		                    int Id=sc.nextInt();
		                    sc.nextLine();
		                    System.out.print("Enter new status (Available/Booked): ");
		                    String status = sc.nextLine();
		                    roomService.updateRoomStatus(id, status);
		                    break;
		                    
		                case 6:
		                	System.out.print("Enter guest ID: ");
		                    int guestId = sc.nextInt();
		                    System.out.print("Enter room ID: ");
		                    int roomId = sc.nextInt();
		                    sc.nextLine();
		                    System.out.print("Enter check-in date (yyyy-mm-dd): ");
		                    String checkInStr = sc.nextLine();
		                    System.out.print("Enter check-out date (yyyy-mm-dd): ");
		                    String checkOutStr = sc.nextLine();
		                    System.out.print("Enter total amount: ");
		                    double total = sc.nextDouble();

		                    Booking booking = new Booking(
		                            guestId,
		                            roomId,
		                            java.sql.Date.valueOf(checkInStr),
		                            java.sql.Date.valueOf(checkOutStr),
		                            total,
		                            "Booked");
		                   
		                    bookingService.addBooking(booking);
		                    break; 
		                    
		                case 7:
		                    List<Booking> bookings = bookingService.getAllBookings();
		                    for (Booking b : bookings) {
		                        System.out.println(b);
		                    }
		                    break;
		                    
		                case 8:
		                    System.out.print("Enter booking ID to cancel: ");
		                    int bId = sc.nextInt();
		                    bookingService.cancelBooking(bId);
		                    break;
		                    
		                case 9:
		                    System.out.print("Enter booking ID: ");
		                    int bookId = sc.nextInt();
		                    System.out.print("Enter amount: ");
		                    double amt = sc.nextDouble();
		                    sc.nextLine();
		                    System.out.print("Enter payment method (Cash/Card/UPI): ");
		                    String method = sc.nextLine();
		                    System.out.print("Enter payment status (Paid/Pending): ");
		                    String pstatus = sc.nextLine();  
		                    
		                    Payment payment = new Payment (bookId, amt, method, pstatus, new java.sql.Timestamp(System.currentTimeMillis()));		       
		                    paymentService.addPayment(payment);
		                    break;
		               
		                case 10:
		                    List<Payment> payments = paymentService.getAllPayments();
		                    for (Payment p : payments)
		                    {
		                        System.out.println(p);
		                    }
		                    break;  
		                    
		                case 11 :
		                    System.out.println("Exiting:");
		                    sc.close();
		                    System.exit(0);

		                default:
		                    System.out.println("Invalid choice, try again.");
		            }
		        }
		    }

}
		
