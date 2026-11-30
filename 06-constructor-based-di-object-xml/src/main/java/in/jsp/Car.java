package in.jsp;

public class Car {
	private String brand;
	private String model;
	private String color;
	private double price;
	public Car(String brand, String model, String color, double price) {
		this.brand = brand;
		this.model = model;
		this.color = color;
		this.price = price;
	}
	public String getBrand() {
		return brand;
	}
	public String getModel() {
		return model;
	}
	public String getColor() {
		return color;
	}
	public double getPrice() {
		return price;
	}
	

	
}
