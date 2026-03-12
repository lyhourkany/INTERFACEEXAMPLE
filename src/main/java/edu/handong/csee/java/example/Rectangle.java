package edu.handong.csee.java.example;

public class Rectangle implements Measurable {	// class to represent a rectangle that implements the Measurable interface, allowing it to calculate its area and perimeter based on its width and height
	private double myWidth;
	private double myHeight;
	
	public Rectangle(double width, double height) {	// constructor to initialize the width and height of the rectangle
		myWidth = width;
		myHeight = height;
	}
	
	public double getPerimeter() {	// method to calculate the perimeter of the rectangle using the formula 2 * (width + height)
		return 2 * (myWidth + myHeight);
	}
	
	public double getArea() {	// method to calculate the area of the rectangle using the formula width * height
		return myWidth * myHeight;
	}
}
