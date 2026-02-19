// demo2.java
// author: phaskell
// VERY basic Scanner demo.


import java.util.Scanner;

class demo2 {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		System.out.println("Enter a double");
		double val = scan.nextDouble();
		System.out.println(val);
	}
}
