// filename: demomod.java
// Show off the "modulus" or "remainder" operator in Java.

class demoMod {
	public static void main(String[] args) {
		int num1 = 17;
		int num2 = 5;
		System.out.println(num1 % num2);

		System.out.println("Show 81 to the 0.75 power: " +
			Math.pow(81, 3.0/4.0));

		// Show "combination" += operator.
		num1 = 5;
		num1 += 2; // SAME AS num1 = num1 + 2
	}
}
