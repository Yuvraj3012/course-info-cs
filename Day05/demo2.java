// filename: demo2.java
// Show .equals() vs ==
// author: phaskell


public class demo2 {
	public static void main(String[] args) {
		String a = "Paul Haskell";
		String b = "Paul ";
		b += "Haskell";
		System.out.println(a == b); // same OBJECT?
		System.out.println(a.equals(b)); // same VALUE?

		int n = 41;
		int d = 0;
		int q = n / d; // a run-time error!
		System.out.println(q);
	}
}
