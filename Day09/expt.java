// filename: expt.java
//
// show that the Java Wrapper classes are Immutable.
//
// @author: phaskell


class expt {

	public static void doubleMe(Integer x) {
		x = x * 2;
		System.out.println(x);
	}

	public static void main(String[] args) {
		Integer myVal = 1;
		doubleMe(myVal);
		System.out.println(myVal);
	}
}
