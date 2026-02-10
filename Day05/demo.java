// filename: demo.java
// Show a Java program with two classes.


// Demonstrate creating our own class with a class variable and method.
class vegetables {
	String veggieName;

	void print() {
		System.out.println("I am a " + veggieName);
	}

	public String toString() {
		return "I am a " + veggieName;
	}
}

public class demo {
	public static void main(String[] args) {
		int counter = 100;
		vegetables artichoke = new vegetables();
		artichoke.veggieName = "Artichoke!";
		vegetables carrot = new vegetables();
		carrot.veggieName = "Carrot this time" + " (I like carrots)";
		vegetables broccoli;
		broccoli = carrot /* + artichoke?  Cannot do that! */ ;
		broccoli.print();

		char oneChar = 'n';
		String oneCharString = "" + oneChar;

		// Strings are IMMUTABLE
		String s = "Macaroni";
		System.out.println(s.toUpperCase());
		System.out.println(s);
	}
}
