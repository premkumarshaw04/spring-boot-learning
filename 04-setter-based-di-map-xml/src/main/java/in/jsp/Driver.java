package in.jsp;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
	public static void main(String[] args) {
		BeanFactory bf = new ClassPathXmlApplicationContext("myConfig.xml");
		Restraunt r = (Restraunt)bf.getBean("restraunt");
		System.out.println(r.getDishes());
	}
}
