// filename: demokbd.java
//
// Show two different ways to read the keyboard...
// ...and also use Scanner to read from a String.


import java.util.Scanner;

class demokbd {
	public static void main(String[] args) throws Exception {
		// Make a Scanner object to read the keyboard.
		Scanner kbd = new Scanner(System.in);

		int c2 = 0;
		while (c2 < 20) {
			if (kbd.hasNextShort()) {
				System.out.println("Got a short: " + kbd.nextShort());
			} else {
				kbd.next();
				System.out.println("That was not a short");
			}
			c2 += 1;
		}
		kbd.close();

		// Use "read()" to read chars from the keyboard.
		int counter = 0;
		while (counter < 20) {
			System.out.println("Got a char: " + (char) System.in.read());
			counter += 1;
		}

		// Scan from a string!
		Scanner scan2 = new Scanner("Here is a really big string with lots of words");
		while (scan2.hasNext()) {
			System.out.println(">> " + scan2.next());
		}
		scan2.close();
	}
}
