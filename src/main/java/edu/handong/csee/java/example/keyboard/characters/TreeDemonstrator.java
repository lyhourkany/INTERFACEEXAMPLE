package edu.handong.csee.java.example.keyboard.characters;

public class TreeDemonstrator {	// class that demonstrates the use of the Triangle and Rectangle classes to draw a tree using characters, with constants defined for the dimensions of the tree and an INDENT constant for spacing

	public final int INDENT = 5;	//	 constant for the number of spaces to indent the tree from the left margin
	public static final int TREE_TOP_WIDTH = 21;// must be odd
	public static final int TREE_BOTTOM_WIDTH = 4; // must be even
	public static final int TREE_BOTTOM_HEIGHT = 4;	// constants for the dimensions of the tree, with the top width being an odd number and the bottom width being an even number to ensure proper alignment when drawing the tree

	public static void main(String[] args) {	// main method to create an instance of the TreeDemonstrator class and call the drawTree method with the defined constants for the tree dimensions
		
		TreeDemonstrator demonstrator = new TreeDemonstrator();	// create an instance of the TreeDemonstrator class to call the drawTree method
		demonstrator.drawTree(TREE_TOP_WIDTH, TREE_BOTTOM_WIDTH,	// call the drawTree method with the defined constants for the tree dimensions to draw the tree
				TREE_BOTTOM_HEIGHT);	
	}

	public void drawTree(int topWidth, int bottomWidth, int bottomHeight)	// method to draw the tree using the Triangle and Rectangle classes, with the specified dimensions for the top and bottom of the tree
	{
		System.out.println(" Save the Redwoods!");	// print a message to the console before drawing the tree
		TriangleInterface treeTop = new Triangle(INDENT, topWidth);	// create an instance of the Triangle class to represent the top of the tree, with the specified offset and width
		drawTop(treeTop);
		RectangleInterface treeTrunk = new Rectangle(INDENT +
				(topWidth / 2) - (bottomWidth / 2),
				bottomHeight, bottomWidth);	// create an instance of the Rectangle class to represent the trunk of the tree, with the specified offset, height, and width to ensure proper alignment with the top of the tree
		drawTrunk(treeTrunk);
	}

	private void drawTop(TriangleInterface treeTop) {	// method to draw the top of the tree by calling the drawAt method of the TriangleInterface with a line number of 1 to position it correctly above the trunk
		treeTop.drawAt(1);
	}

	private void drawTrunk(RectangleInterface treeTrunk) {	// method to draw the trunk of the tree by calling the drawHere method of the RectangleInterface to position it directly below the top of the tree
		treeTrunk.drawHere(); // or treeTrunk.drawAt(0); }

	}
}