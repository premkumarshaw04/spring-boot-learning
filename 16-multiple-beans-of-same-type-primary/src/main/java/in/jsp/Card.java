package in.jsp;

import org.springframework.stereotype.Component;

@Component
public class Card implements PaymentService{
	@Override
	public void pay() {
		System.out.println("Using Card");
	}
}
