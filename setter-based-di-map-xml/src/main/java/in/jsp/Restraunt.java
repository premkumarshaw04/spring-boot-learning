package in.jsp;

import java.util.Map;

public class Restraunt {
	private String name;
	private String location;
	Map<String, Double> dishes;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public Map<String, Double> getDishes() {
		return dishes;
	}
	public void setDishes(Map<String, Double> dishes) {
		this.dishes = dishes;
	}
	
}
