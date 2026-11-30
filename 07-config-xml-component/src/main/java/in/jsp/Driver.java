package in.jsp;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
	public static void main(String[] args) {
		BeanFactory bf = new ClassPathXmlApplicationContext("config.xml");
		Employee e = bf.getBean(Employee.class);
		System.out.println(e);
	}
}
