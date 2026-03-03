// filename: codealong1.java
//
// Keep reading keyboard till we get an int. Print the int.
//
// @author: phaskell


import java.util.Scanner;

class codealong1 {
	public static void main(String[] args) {
		Scanner kbd = new Scanner(System.in);

		boolean done = false;
		do {
			if (kbd.hasNextInt()) {
				done = true;
				System.out.println("Integer is " + kbd.nextInt());
			} else {
				// Throw away the non-int keyboard input.
				kbd.next();
			}
		// Exit when we got an int or when keyboard input ends.
		} while(!done && kbd.hasNext());
	}
}
