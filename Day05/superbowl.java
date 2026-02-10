// superbowl.java
// Show off some of the methods in class String
// author: phaskell


class helper {
	public String toString() {
		String halftime = " and Bad Bunny was awesome.";
		return halftime;
	}
}

public class superbowl {
	public static void main(String[] args) {
		helper theHelper = new helper();

		String result = "Seahawks won\n";
		result += 29;
		result += " \"to\" ";
		result += ( 13 / 1 );
		result += theHelper; // calls toString() automatically

		System.out.println(result.replace("Seahawks", "Patriots") );
		System.out.println(result.substring(4, 7));
		System.out.println(result.indexOf("won"));

		char[] chars = result.toCharArray();

		System.out.println("fifth char is " + chars[5]);
	}
}
