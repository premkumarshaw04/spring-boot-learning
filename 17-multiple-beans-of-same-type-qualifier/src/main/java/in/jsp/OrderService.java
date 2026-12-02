
package in.jsp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class OrderService {
	private PaymentService paymentService;
	
	
	@Autowired
	public OrderService(@Qualifier("card") PaymentService paymentService) {
		this.paymentService = paymentService;
	}

	//concrete method
	void placeOrder() {
		paymentService.pay();
		System.out.println("Order Placed");
	}

}