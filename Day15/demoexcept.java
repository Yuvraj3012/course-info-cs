// demoexcept.java
//
// Show how exceptions work in Java
// @author: phaskell


// Make a class that is a customized type of Exception.
class MySpecialException extends Exception {
	private String message;

	public MySpecialException(String msg) {
		message = msg;
	}

	public String toString() { return message; }
}


// Show off exception usage.
public class demoexcept {

	// 'throws' - declare exceptions thrown but not handled by this method
	private static void doprocessing(int a, int b)
		throws ArithmeticException, MySpecialException
	{
		if (b == 2) {
			// 'throw' an actual exception object, to be caught elsewhere
			throw new MySpecialException("bad value: " + b);
		}

		int retval = a / b; // throws an ArithmeticException if b == 0
		System.out.println(retval);
	}


	public static void main(String[] args) {
		// "try-catch" code blocks.
		try {
			String name = null;
			// int l = name.length();

			for (int denom = 9; denom >= 0; denom--) {
				doprocessing(11, denom);
			}
		}
		// Can have one or more "catch blocks"
		catch (ArithmeticException e1) {
			System.out.println("Got an arithmetic error");
		}
		catch (NullPointerException e2) {
		}
		catch (MySpecialException e3) {
			System.out.println(e3.toString());
		}
	}
}
