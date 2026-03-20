// filename: dessert.java
//
// Represent a dessert, showing off overloaded constructors
//
// @author: phaskell


// Represent a dessert.
public class dessert {
	private String name;
	private String recipe;
	private String[] ingredients;

	public dessert(String n) {
		name = n;
		ingredients = new String[0];
	}

	public dessert(String n, String r) {
		this(n); // call the first constructor!
		recipe = r;
	}

	/**** This is illegal: cannot have a second overloaded method
	 **** with the same input parameters (a single String).
	public dessert(String r) {
		recipe = r;
	}
	*/

	void setIngredient(String i) {
		// Make a bigger array.
		String[] tmpIngredients = new String[ingredients.length + 1];	

		// Copy from the original array to the new one.
		for (int count = 0; count < ingredients.length; count++) {
			tmpIngredients[count] = ingredients[count];
		}

		// Copy in the new ingredient.
		tmpIngredients[tmpIngredients.length-1] = i;

		// Set 'ingredients' to point to the new array.
		ingredients = tmpIngredients;
	}

	public static void main(String[] args) {
		dessert pie = new dessert("apple pie");
		pie.setIngredient("apples");
		pie.setIngredient("crust");
	}
}

