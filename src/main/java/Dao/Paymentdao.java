package Dao;
import Model.Payment;
import Util.DBconnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Paymentdao {
	//Add payment
	
    public void addPayment(Payment payment) {
        String sql = "INSERT INTO Payment (booking_id, amount, method, status) VALUES (?, ?, ?, ?)";
        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, payment.getBookingId());
            ps.setDouble(2, payment.getAmount());
            ps.setString(3, payment.getMethod());
            ps.setString(4, payment.getStatus());

            ps.executeUpdate();
            System.out.println("Payment added successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
        //Get payment by ID
    
        public List<Payment> getAllPayments() {
            List<Payment> list = new ArrayList<>();
            String sql = "SELECT * FROM Payment";
            try (Connection con = DBconnection.getConnection();
                 PreparedStatement ps= con.prepareStatement(sql);
            	Statement st = con.createStatement();
            	ResultSet rs = st.executeQuery(sql)) {

                while (rs.next()) {
                    Payment payment = new Payment();
                    payment.setPaymentId(rs.getInt("payment_id"));
                    payment.setBookingId(rs.getInt("booking_id"));
                    payment.setAmount(rs.getDouble("amount"));
                    payment.setMethod(rs.getString("method"));
                    payment.setStatus(rs.getString("status"));
                    payment.setPaymentDate(rs.getTimestamp("payment_date"));
                    list.add(payment);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return list;
        }
}
