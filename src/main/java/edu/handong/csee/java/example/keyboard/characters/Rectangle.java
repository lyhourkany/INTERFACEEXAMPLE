package edu.handong.csee.java.example.keyboard.characters;

public class Rectangle extends ShapeBasics implements RectangleInterface {	// This class extends the ShapeBasics class and implements the RectangleInterface interface, so it can be drawn as a rectangle and has the basic shape properties

	private int height;		// instance variable to store the height of the rectangle
	private int width;		// instance variable to store the width of the rectangle

	public Rectangle() {		// default constructor that initializes the height and width to 0
		super();
		height = 0;
		width = 0;
	}

	public Rectangle(int theOffset, int theHeight, int theWidth) {  	// constructor that takes three int arguments to initialize the offset, height, and width of the rectangle
		super(theOffset);
		height = theHeight;
		width = theWidth;
	}

	@Override
	public void set(int newHeight, int newWidth) {		// method to set the height and width of the rectangle
		height = newHeight;
		width = newWidth;
	}

	private void drawHorizontalLine()  // method to draw a horizontal line of the rectangle
	{
		skipSpaces(getOffset());
		for (int count = 0; count < width; count++)		// loop to print the horizontal line of the rectangle
			System.out.print('-'); // print a dash for each unit of width
		System.out.println();
	}
	
	private void drawSides() {		// method to draw the sides of the rectangle
		for (int count = 0; count < (height - 2); count++) 		// loop to print the sides of the rectangle, which is height - 2 because the top and bottom lines are already drawn by the drawHorizontalLine method
			drawOneLineOfSides();
	}
	
	 public void drawHere()		// method to draw the rectangle at the current offset, height, and width
	 {
	     drawHorizontalLine();	// draw the top horizontal line of the rectangle
	     drawSides();		// draw the sides of the rectangle
	     drawHorizontalLine();		// draw the bottom horizontal line of the rectangle
	 }
	
	private void drawOneLineOfSides() {		// method to draw one line of the sides of the rectangle, which consists of a vertical line, spaces, and another vertical line
		skipSpaces(getOffset());			// skip spaces to move to the correct offset for the sides of the rectangle
		System.out.print('|');			// print a vertical line for the left side of the rectangle
		skipSpaces(width - 2);// skip spaces to move to the correct width for the sides of the rectangle, which is width - 2 because the vertical lines take up 2 units of width
		System.out.println('|'); 		// print a vertical line for the right side of the rectangle and move to the next line	
	}
	
	//Writes the indicated number of spaces.
	private static void skipSpaces(int number)
	{
		for (int count = 0; count < number; count++)		// loop to print the specified number of spaces
			System.out.print(' ');
	}
}
