// filename: recipes.java
//
// Show off different types of Java variables
//
// @author: phaskell


class ingredient {
	// CLASS INSTANCE variables
	public String name;
	public double weight;

	public String toString() {
		return (name + ", " + weight);
	}
}

public class recipes {
	// A CLASS INSTANCE variable
	public String name;

	public void setName(String s) {
		// A METHOD variable
		int count = 0;

		name = s;
	}

	public void cook() {
		System.out.println("Cooking " + name);
	}

	public static void main(String[] args) {
		ingredient sugar = new ingredient();
		sugar.name = "sugar";
		sugar.weight = 0.5;
		ingredient cream = new ingredient();
		cream.name = "cream";
		cream.weight = 1.5;
		System.out.println(cream.toString());

		recipes iceCream = new recipes();
		iceCream.setName("ice cream");
	}
}
