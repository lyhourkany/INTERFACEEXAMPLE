package edu.handong.csee.java.example.keyboard.characters;

public class Triangle extends ShapeBasics implements TriangleInterface {

	private int base;
	
	public Triangle() {	// default constructor that initializes the base of the triangle to 0 and calls the default constructor of the ShapeBasics class to initialize the offset to 0
		super();
		base = 0;
	}
	
	public Triangle(int theOffset, int theBase) {	// constructor that takes two int arguments to initialize the offset and base of the triangle, and calls the constructor of the ShapeBasics class to initialize the offset
		super(theOffset);
		base = theBase;
	}

	@Override
	public void set(int newBase) {	// method to set the base of the triangle
		base = newBase;
	}
	
	 public void drawHere()	// method to draw the triangle at the current offset and base by calling the drawTop and drawBase methods to construct the triangle shape
	 {
		 drawTop();
	     drawBase();
	 }
	 
	 private void drawBase()	// method to draw the base of the triangle by printing a line of asterisks with the specified base width, preceded by spaces for the offset
	 {
	     skipSpaces(getOffset());
	     for (int count = 0; count < base; count++)	// loop to print the specified number of asterisks for the base of the triangle
	          System.out.print('*');
	     System.out.println();
	 }
	 
	 private void drawTop() {	// method to draw the top of the triangle by printing lines of asterisks that form the shape of the triangle, with spaces for the offset and proper alignment based on the base width
		 int startOfLine = getOffset() + base / 2;	// calculate the starting position of the first line of the triangle based on the offset and half of the base width to ensure proper alignment
		 skipSpaces(startOfLine);
		 System.out.println('*');
		 
		 int lineCount = base / 2 - 1;	// calculate the number of lines needed to draw the top of the triangle based on half of the base width, minus one to account for the top line that has already been drawn
		 int insideWidth = 1;
		 
		 for(int count = 0; count < lineCount; count++) {	// loop to draw each line of the top of the triangle, starting from the second line and continuing until the line count is reached, with each line having an increasing number of spaces between the asterisks to create the shape of the triangle
			 startOfLine--;
			 skipSpaces(startOfLine);
			 System.out.print('*');
			 skipSpaces(insideWidth);
			 System.out.println('*');
			 
			 insideWidth = insideWidth + 2;
		 }
	 }

	private static void skipSpaces(int number) {	// method to print the specified number of spaces by looping and printing a space character for each unit of the number
		for(int count = 0; count < number; count++) {
			System.out.print(' ');
		}
	}

	 
}
