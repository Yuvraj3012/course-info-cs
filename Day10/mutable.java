// filename: mutable.java
//
// Show how to design a class that is mutable (changeable).
//
// @author: phaskell


class mutable {
	public int value;

	public void doubleMe() {
		value *= 2;
	}

	public static void main(String[] args) {
		// Two 'mutable' objects.
		mutable addr = new mutable();
		addr.value = 2130;

		mutable paulsBikeAge = new mutable();
		paulsBikeAge.value = 7;

		// ...and we DO change the value.
		addr.doubleMe();
		System.out.println(addr.value);
		addr.doubleMe();
		System.out.println(addr.value);
	}
}
