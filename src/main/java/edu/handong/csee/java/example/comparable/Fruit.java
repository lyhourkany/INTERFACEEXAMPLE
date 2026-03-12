package edu.handong.csee.java.example.comparable;

public class Fruit implements Comparable<Fruit> {	// This class implements the Comparable interface, so it can be compared to other Fruit objects
	private String fruitName;

	public Fruit() {		// default constructor that initializes the fruitName to an empty string
		fruitName = "";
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

	@Override
	public int compareTo(Fruit otherFruit) {		// compare the fruitName of this Fruit object with the fruitName of the otherFruit object using the compareTo method of the String class
		return (fruitName.compareTo(otherFruit.fruitName));
	}

	/*
	@Override
	public int compareTo(Fruit otherFruit) {

		if(fruitName.length() > otherFruit.fruitName.length())
			return 1;
		else if (fruitName.length() < otherFruit.fruitName.length())
			return -1;
		else
			return 0;
	}
	 */
}
