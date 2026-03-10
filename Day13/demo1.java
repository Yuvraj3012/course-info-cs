// filename: demo1.java
//
// Show how 'final' works.
//
// @author: phaskell


class demo1 {
	public static void main(String[] args) {
		final int value;
		System.out.println("Starting...");
		value = 11;
		System.out.println(value);
		// value += 1; // not allowed to change the 'final' variable
		System.out.println(value);
	}
}
