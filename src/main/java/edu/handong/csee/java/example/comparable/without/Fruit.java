package edu.handong.csee.java.example.comparable.without;
// This class does not implement the Comparable interface, so it cannot be compared to other Fruit objects
public class Fruit {
	private String fruitName; 	// instance variable to store the name of the fruit
	
	public Fruit() {		// default constructor that initializes the fruitName to an empty string
		fruitName = "";		// constructor that takes a String argument to initialize the fruitName instance variable
	}
	
	public Fruit(String name) {		// constructor that takes a String argument to initialize the fruitName instance variable
		fruitName = name;			
	}
	
	public void setName(String name) {		// setter method to set the name of the fruit
		fruitName = name;
	}
	
	public String getName() {		// getter method to get the name of the fruit
		return fruitName;
	}
}
