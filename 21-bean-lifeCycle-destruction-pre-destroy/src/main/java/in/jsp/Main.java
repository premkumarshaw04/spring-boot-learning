package in.jsp;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
	public static void main(String[] args) {
		ConfigurableApplicationContext ac = new AnnotationConfigApplicationContext(Config.class);
		//Because we don't have close method in ApplicationContext, so we are using ConfigurableApplicationContext
		
		ac.close();
	}
}