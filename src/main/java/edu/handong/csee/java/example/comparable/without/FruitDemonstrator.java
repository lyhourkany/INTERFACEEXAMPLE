package edu.handong.csee.java.example.comparable.without;

import java.util.Arrays;		// import the Arrays class to use the sort method

public class FruitDemonstrator {		//

	public static void main(String[] args) {		// create an array of Fruit objects and sort them using the Arrays.sort method
		Fruit[] fruits = new Fruit[4];				
		fruits[0] = new Fruit("Orange");		// initialize the first element of the fruits array with a new Fruit object with the name "Orange"
		fruits[1] = new Fruit("Apple");
		fruits[2] = new Fruit("Kiwi");
		fruits[3] = new Fruit("Durian");
		Arrays.sort(fruits);						
		
		// Output the sorted array of fruits
		for (Fruit f : fruits){
		     System.out.println(f.getName());	// print the name of each fruit in the sorted array
		}
	}

}
