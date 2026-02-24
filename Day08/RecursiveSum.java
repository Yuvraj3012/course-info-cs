// filename: recursivesum.java
// author: phaskell


public class RecursiveSum {
	// Add up all the numbers 1 thru 'n' using RECURSION.
	public static int sumUp(int n) {
		if (n == 0) {
			return 0;
		}
		return n + sumUp(n-1);
	}

	public static void main(String[] args) {
		System.out.println(sumUp(5));
	}

}
