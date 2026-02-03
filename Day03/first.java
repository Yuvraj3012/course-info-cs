// filename: first.java
//
// Show off a simple java program
// author: phaskell


// Simple class that prints messages.
class first {

	public static void main(String[] args) {
		// Here are the prints.
		System.out.println("Here is some text!");
		System.out.print("The "); // no new line here
		System.out.println("End");

		/* Start a long comment here
		 * Still inside the comment.
		System.out.print("I don't know what to say.");
		Comment keeps on going!
		*/

		float x = (float) 2.5; // 2.5 is of type 'double'
		int y = (int) x;
		long reallyBig = 9876543210L; // a "long literal"
	}

}
