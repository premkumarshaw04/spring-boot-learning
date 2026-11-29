package in.jsp;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
	public static void main(String[] args) {
		BeanFactory bf = new ClassPathXmlApplicationContext("config.xml");
		Car c = (Car)bf.getBean("myCar", Car.class);
		c.drive();
	}
}
