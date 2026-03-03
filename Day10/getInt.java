// getInt.java
//
// Keep reading keyboard input till we find an int.
// Use of do-while loop makes this code longer than it needs to be :)
// author: phaskell


import java.util.Scanner;


class getInt {
	// Does the given String contain an int?
	private static boolean isInt(String s) {
		for (int i = 0; i < s.length(); i++) {
			if (! ('0' <= s.charAt(i) && s.charAt(i) <= '9')) {
				return false;
			}
		}
		return true;
	}

	// Keep reading keyboard input till we find an int.
	// Return the int.
	private static int readInt() {
		Scanner kbd = new Scanner(System.in);

		String word;
		do {
			word = kbd.next();
		} while(!isInt(word) && kbd.hasNext());

		return Integer.parseInt(word);
	}

	public static void main(String[] args) {
		int val = readInt();
		System.out.println(val);
	}
}
