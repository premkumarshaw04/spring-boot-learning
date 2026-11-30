package in.jsp;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
	public static void main(String[] args) {
		BeanFactory bf = new ClassPathXmlApplicationContext("config.xml");
		Car car = (Car)bf.getBean("myCar"); //return type is object, so we r doing upcasting
		System.out.println(car.getBrand());
		System.out.println(car.getColor());
		System.out.println(car.getModel());
		System.out.println(car.getPrice());
		
	}
}
