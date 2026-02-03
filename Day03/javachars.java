// filename: javachars.java
//
// Print out two nice-looking non-Latin characters,
// author: phaskell


// Class that prints out characters from their Unicode values.
class javachars {

	public static void main(String[] args) {
		// Print out two nice-looking characters from the Unicode set.
		char prettyChar = '\u0990';
		System.out.println(prettyChar);

		prettyChar = '\u3439';
		System.out.println(prettyChar);
	}
}

