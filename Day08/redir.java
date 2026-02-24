// filename: redir.java
// Show how to check for end-of-input with the keyboard,
// using Scanner.
//
// @author: phaskell


import java.util.Scanner;


class redir {
	public static void main(String[] args) {
		Scanner kbd = new Scanner(System.in);

		// Does keyboard still have another line to be read?
		while (kbd.hasNextLine()) {
			System.out.println(">> " + kbd.nextLine());
		}

		// No more lines to be read--go on to the rest of the program.
		System.out.println("END OF INPUT");
		kbd.close();
	}
}

