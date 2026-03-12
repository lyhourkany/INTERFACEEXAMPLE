package edu.handong.csee.java.example.keyboard.characters;

public class ShapeBasics implements ShapeInterface {	// class that implements the ShapeInterface and provides basic functionality for drawing shapes, such as managing the offset and drawing at a specific line number

	private int offset;		// instance variable to store the offset of the shape

	public ShapeBasics() {	// default constructor that initializes the offset to 0
		offset = 0;
	}

	public ShapeBasics(int theOffset) {	// constructor that takes an int argument to initialize the offset of the shape
		offset = theOffset;
	}

	@Override
	public void setOffset(int newOffset) {	// method to set the offset of the shape
		offset = newOffset;
	}

	@Override
	public int getOffset() {	// method to get the offset of the shape
		return offset;
	}

	@Override
	public void drawAt(int lineNumber) {	// method to draw the shape at a specific line number by first printing the specified number of blank lines and then calling the drawHere method to draw the shape
		for (int count = 0; count < lineNumber; count++)	// loop to print the specified number of blank lines
			System.out.println();
		drawHere();
	}

	@Override
	public void drawHere() {	// method to draw the shape at the current offset by printing spaces for the offset and then printing an asterisk to represent the shape
		for (int count = 0; count < offset; count++)	// loop to print spaces for the offset
			System.out.print(' ');	// print a space for each unit of offset
		System.out.println('*');		// print an asterisk to represent the shape and move to the next line
	}

}
