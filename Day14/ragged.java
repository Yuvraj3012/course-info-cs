// ragged.java
//
// Show creation of a "ragged" 2-d array, in which the
// various 1-d arrays have different sizes.
//
// @author: phaskell


import java.util.Scanner;

class ragged {
	// The 2-d array
	private char[][] allChars;

	public ragged() {
		allChars = new char[100][]; // create first dimension of 2-d array

		Scanner kbd = new Scanner(System.in);

		for (int count = 0; count < 100 && kbd.hasNext(); count++) {
			String thisWord = kbd.next(); // read a WORD (not line)

			// Create each individual 1-d array.
			allChars[count] = new char[thisWord.length()]; // !!!

			// Copy chars from the String to the array.
			for (int c2 = 0; c2 < thisWord.length(); c2++) {
				allChars[count][c2] = thisWord.charAt(c2); // !!!
			}
		}
		PrintArray(allChars);
	}

	private void PrintArray(char[][] input) {
		// What is the length of the 2-d array?  input.length
		for (int rows = 0; rows < input.length; rows++) {

			// What is the length of this 1-d array? input[rows].length
			for (int cols = 0; cols < input[rows].length; cols++) {
				System.out.print(input[rows][cols] + " ");
			}
			System.out.println();
		}
	}

	public static void main(String[] args) {
		ragged myObj = new ragged();
	}

}
