// filename: code2.java
//
// Read 10 cmdline args, print one of them as selected by user.
//
// @author: phaskell


import java.util.Scanner;

class code2 {
	public static void main(String[] args) {
		if (args.length < 10) {
			System.out.println("ERROR: must have at least 10 cmdline args");
			return;
		}

		// Get an index from user: keep trying till we get a legal value.
		System.out.println("Which arg to print?  (0-9)");
		Scanner kbd = new Scanner(System.in);

		// boolean done = false;
		int value = -1;
		do {
			if (kbd.hasNextInt()) {
				value = kbd.nextInt();
				if (value < 0 || value > 9) {
					System.out.println("ERROR: need 0-9");
				}
			} else {
				// Throw away the non-int keyboard input
				System.out.println("ERROR: need an integer");
				kbd.next();
			}
		// Exit when we got a valid int value or when keyboard input ends.
		// Continue looping while we have invalid values.
		} while( (value < 0 || value > 9 ) && kbd.hasNext());

		// If we got a legal value, print it.
		// (Maybe keybd input ended.)
		if (value >= 0 && value <= 9) {
			System.out.println("Arg is " + args[value]);
		}
	} // end main()
} // end class code2
