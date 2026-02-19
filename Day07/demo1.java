// filename: demo1.java
//
// Show off how to work with a Scanner
// @author: phaskell


import java.util.Scanner;

// demo1 class works with a Scanner.
class demo1 {
	public static void main(String[] args) throws Exception {
		// Make a Scanner object.
		Scanner kbd = new Scanner(System.in);

		// Get an integer.
		if (!kbd.hasNextInt()) {
			System.out.println("Gimme an int!");
			return;
		}
		int numOfStrings = kbd.nextInt();

		// Get 'numOfStrings' strings...
		String theString = "";
		while (numOfStrings > 0) {
			theString = kbd.next();
			numOfStrings -= 1;
		}
		// ...and print the last one
		System.out.println("Last string is " + theString);
		kbd.close();
	}
}
