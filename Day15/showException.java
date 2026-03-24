// filename: showException.java
//
// Show off Java's exception handling capabilities.
//
// @author: phaskell


import java.util.Scanner;


class showException {

	private static int doMath(int a, int b)
		throws ArithmeticException // "throws" declaration for a method
	{	
		return (a * a) / b;
	}



	public static void main(String[] args) {
		int numer = 15;
		int denom = 0;

		// Get an int from the user via the keyboard.
		boolean done = false;
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter an int");
		while (!done) {
			try {
				denom = scan.nextInt();
				if (denom >= 0) {
					done = true;
				}
			}
			catch (Exception e) {
				// do nothing, which is fine
			}
			// How can we print this only if we have some type of error?
			System.out.println("Bad input");
		}

		try {
			// Get denominator from command line.
			// denom = Integer.parseInt(args[0]);

			// Throws an error if denom is 0.
			int result = doMath(numer, denom);
			System.out.println("Result is " + result);
		}
		catch (NumberFormatException nfe) {
			System.out.println("Enter a number next time!");
			return;
		}
		catch (Exception myException) {
			// System.out.println("Ugh, got an Exception.");
			// System.out.println("Its info is " + myException.toString());
			// myException.printStackTrace();
			int result = doMath(numer, denom+1);
			System.out.println("Fixed result is " + result);
		}
	}
}

