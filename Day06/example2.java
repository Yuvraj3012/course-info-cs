// filename: example2.java
// More examples of boolean operations in Java.

public class example2 {

	// "static" variables.
	static boolean isRainy = true;
	static boolean isCold = true;
	static boolean isWindy = true;
	static boolean tsunami = false;

	public static void main(String[] args) {
		// Remember that we need the parentheses around the booleans?
		System.out.println("Is it SF winter? " + (isCold || isRainy));
		System.out.println("Is it Phoenix? " + (!isCold) );
		System.out.println("Is it Hong Kong? " + (tsunami && !isCold ));
		System.out.println("Is it Miami? " + (isRainy && !isCold));
		System.out.println("Is it Cheyenne? " + (isWindy && isCold));
	}
}
