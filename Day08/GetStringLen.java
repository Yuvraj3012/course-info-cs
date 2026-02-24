// filename: GetStringLen.java
// Calculate a string's length using RECURSION
// (a method calling itself).
// author: phaskell

class GetStringLen {

	public static int Length(String s) {
		// Handle if the input is empty.
		if (s == null) {
			return 0;
		}
		if (s.equals("")) {
			return 0;
		}

		// The (clever) recursive function call.
		return 1 + Length(s.substring(1));
	}

	public static void main(String[] args) {
		if (args.length < 1) {
			System.out.println("Need command line argument!");
			return;
		}

		System.out.println("Length of " +
			args[0] + " is " + Length(args[0]));
	}
}
