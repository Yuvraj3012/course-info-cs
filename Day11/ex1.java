// filename: ex1.java
//
// Show how arrays work, and show a Wrapper class.
//
// @author: phaskell


class ex1 {
	static String message = "'static' means shared";

	public static void main(String[] args) {
		System.out.println(ex1.message);

		if (args.length > 2) {
			System.out.println("input 2 is " + args[2]);
		}

		Integer m = 9;
		Integer n = -55;
		Integer p = m + n + 100;
		System.out.println(p);
	}

}
