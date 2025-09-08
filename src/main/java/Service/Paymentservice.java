package Service;
import Dao.Paymentdao;
import Model.Payment;
import java.util.List;
public class Paymentservice {
	 private Paymentdao paymentdao = new Paymentdao();

	    public void addPayment(Payment payment) {
	        paymentdao.addPayment(payment);
	    }

	    public List<Payment> getAllPayments() {
	        return paymentdao.getAllPayments();
	    }
}
