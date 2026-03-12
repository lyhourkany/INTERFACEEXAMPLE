package edu.handong.csee.java.example;

public class Circle implements Measurable {	// class to represent a circle that implements the Measurable interface, allowing it to calculate its area and perimeter based on its radius
	private double myRadius;
	
	public Circle(double radius) {	// constructor to initialize the radius of the circle
		myRadius = radius;
	}
	
	public double getPerimeter() {	// method to calculate the perimeter (circumference) of the circle using the formula 2 * π * radius
		return 2 * Math.PI * myRadius;
	}
	
	public double getCircumference() {	// method to calculate the circumference of the circle, which is the same as the perimeter, by calling the getPerimeter method
		return getPerimeter();
	}
	
	public double getArea() {	// method to calculate the area of the circle using the formula π * radius^2
		return Math.PI * myRadius * myRadius;
	}
}

