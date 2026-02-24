// filename: demo.java
// Show small math inaccuracies in using 'float'
//
// @author: phaskell

class demo {
	public static void main(String[] args) {
		float f = (float) 0.3;
		f += (float) 0.4;
		System.out.println(f);
	}
}

