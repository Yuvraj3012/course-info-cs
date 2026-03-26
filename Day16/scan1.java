// scan1.java
//
// Scanner operating on a String rather than on the keyboard.
//
// @author: phaskell

import java.util.Scanner;


class scan1 {
	public static void main(String[] args) {
		final String bigString = "I am 3 years old.";
		Scanner scan = new Scanner(bigString);

		String junk = scan.next(); // reads 'I'
		junk = scan.next(); // reads 'am'
		int age = scan.nextInt();
		System.out.println("Age is " + age);
	}
}
