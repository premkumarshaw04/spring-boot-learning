package in.jsp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
	public static void main(String[] args) {
		ApplicationContext ac = new AnnotationConfigApplicationContext(Config.class);
		Demo d = ac.getBean("demo", Demo.class);
		Demo d1 = ac.getBean("demo", Demo.class);
		System.out.println(d == d1);
	}
}
