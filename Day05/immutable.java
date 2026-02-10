// immutable.java
// Show how string objects are immutable (not-changeable).
// author: phaskell


class immutable {
	public static void main(String[] args) {
		String s = "Mac and cheese";
		s = s.toUpperCase().toLowerCase();
		System.out.println(s);

	}
}
