package in.jsp;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
	public static void main(String[] args) {
		BeanFactory bf = new ClassPathXmlApplicationContext("config.xml");
		OrderService os = (OrderService)bf.getBean("order"); //downcasting from Object class type to OrderService type
		System.out.println("Hello");
	}
}
