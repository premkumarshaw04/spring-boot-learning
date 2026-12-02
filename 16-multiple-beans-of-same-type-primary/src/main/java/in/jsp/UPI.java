package in.jsp;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class UPI implements PaymentService{
	@Override
	public void pay() {
		System.out.println("Using UPI");
	}
}
