package in.jsp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService {
	private EmailService emailService;
	
	
	public EmailService getEmailService() {
		return emailService;
	}


	@Autowired
	public void setEmailService(EmailService emailService) {
		this.emailService = emailService;
	}


	void placeOrder() {
		System.out.println("Order Placed");
		emailService.sendEmail();
	}

	
}
