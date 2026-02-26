// filename: example1.java
//
// Show Java for-loop, continue, break.
//
// @author: phaskell


class example1 {
	public static void main(String[] args) {
		
		for (int val = 3; val < 91; val += 6) {
			System.out.println("Val is " + val);
		}

		System.out.println();

		for (int n = 0; ; n += 1) {
			if (n % 2 == 0) {
				continue;
			} else if (n >= 25) {
				break;
			}
			System.out.println(n);
		}
	}
}
