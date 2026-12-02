
package in.jsp;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Employee {

	@Value("102") //field based dependency injection
	private int id;

	@Value("Golu")
	private String name;

	@Value("30000")
	private double salary;

	//getters
	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public double getSalary() {
		return salary;
	}
}
