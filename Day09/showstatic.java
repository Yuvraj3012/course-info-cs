// filename: showstatic.java
//
// Show how static class variables vs regular class instance varibles.
//
// @author: phaskell
//

class showstatic {
	// A STATIC CLASS variable
	public static int counter = 0;

	// A CLASS INSTANCE variable
	public int nonStatic = 100;

	public static void main(String[] args) {
		showstatic obj1 = new showstatic();
		obj1.counter += 1;
		showstatic obj2 = new showstatic();
		obj2.counter += 1;
		showstatic obj3 = new showstatic();
		showstatic.counter += 1;

		System.out.println(obj1.counter);
		// System.out.println(nonStatic); // ERROR: need an object
	}
}
