// filename: potato.java
//
// Print out a few potato types.
// author: phaskell


// Print out some potato types.
class potato {
	static void Potatoes(int number) {
		if (number > 0) {
			System.out.println("russet");
			System.out.println("Yukon gold");
			System.out.println("sweet potato");
			System.out.println("baby potato");
			System.out.println("ube");
		}
	}

	public static void main(String[] args) {
		Potatoes(15);
	}

}
