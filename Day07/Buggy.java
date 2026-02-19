// Filename: Buggy.java


import java.util.Scanner;

public class Buggy {

	// Buggy program to calculate product of all the numbers from 1
	// through the input.
	public static void main(String[] args) {
		System.out.println("Enter a number");
		Scanner kbd = new Scanner(System.in);
		int top = kbd.next();
		kbd.close();

		int counter = 0;
		int product = 0;

		while (counter <= top) {
			System.out.println("counter: " + counter + ", product: " + product);
			product *= counter;
			counter += 1;
		}
		System.out.println("The product is " + product);
		
		
	}

}
