// filename: ReadKeyboard.java

import java.util.Scanner;

class ReadKeyboard {
	static public void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int i = 0;
		while (i < 6) {
			if (scan.hasNextInt()) {
				int readVal = scan.nextInt();
				System.out.println("Read an int: " + readVal);
				i++;
			} else if (scan.hasNext()) {
				System.out.print("Unacceptable input, please try again: ");
				String word = scan.next();
				System.out.println("Bad input was " + word);
			} else {
				System.out.println("End of input!");
				break;
			}
		}
		scan.close(); // good style
	}
}
