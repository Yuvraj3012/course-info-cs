// demo.java
//
// Demonstrate some Java capabilities:
// reading from keyboard AND command line
// ternary operator
//
// author: phaskell


import java.io.IOException;

public class demo {

	// A "static" class variable.
	static String myPetName = "Rocky";


	public static void main(String[] args) throws IOException {
		// A "method" variable: cannot be static!
		/* static */ String myName = "Paul";

		System.out.println(args[0]); // reading the COMMAND LINE
		System.out.println(System.in.read()); // reading the KEYBOARD

		int val = Integer.parseInt(args[0]);

		// Show off the ternary operator.
		System.out.println("Abs value is " + (val > 0 ? val : -val) );
		System.out.println("I have " + val + (val > 1 ? "cats" : "cat"));
	}
}

