package in.jsp;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;
@Lazy
@Component
public class Demo {
	public Demo() {
		System.out.println("Object created");
	}
}
