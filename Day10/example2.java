// filename: example2.java
//
// Show Java String's split() method.
//
// @author: phaskell


class example2 {
	public static void main(String[] args) {
		String input = "The snake hissed at the snail.";
		String[] parts = input.split("s");

		for (int i = 0; i < parts.length; i += 1) {
			System.out.println(parts[i]);
		}
	}
}
