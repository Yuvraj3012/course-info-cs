// filename: DoAverage.java
//
// Average three numbers.
// author: phaskell


public class DoAverage {

	public static void main(String[] args) {
		int a = 13;
		double b = -2.5;
		float c = 0.001;
		System.out.println(average(a, b, c));
	}


	public static double average(double a, double b, double c) {
		return (a + b + c) / 3.0;
	}

}
