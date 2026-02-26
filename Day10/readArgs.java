// filename: readArgs.java
//
// Read command-line arguments from 'args' array.
//
// @author: phaskell


class readArgs {
	public static void main(String[] args) {
		int numArgs = args.length;
		System.out.println("Number of args is " + numArgs);

		for (int counter = 0; counter < numArgs; counter += 1) {
			System.out.println("Args " + counter + " is " + args[counter]);
		}
	}
}
			
