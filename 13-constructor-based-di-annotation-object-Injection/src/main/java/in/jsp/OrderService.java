package in.jsp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService {
	private EmailService emailService;

	@Autowired
	public OrderService(EmailService emailService) {
		this.emailService = emailService;
	}
	
	public void placeOrder() {
		System.out.println("Order Placed");
		emailService.sendEmail();
	}
	
}
