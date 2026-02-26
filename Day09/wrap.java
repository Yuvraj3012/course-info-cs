// filename: wrap.java


class wrap {
	// A "class instance" variable.
	double mySpecialValue = 0.14159;
	static double one = 1.0;

	// A STATIC method....
	public static void main(String[] args) {
		wrap myWrap = new wrap();
		wrap myOtherWrap = new wrap();
		myOtherWrap.mySpecialValue = 0.999;

		// wrap thirdWrap = myWrap + myOtherWrap; // ???

		double pi = 3.0 + myWrap.mySpecialValue;
		Double bigger = pi + 1.0;

		System.out.println(bigger);
	}

	void demoMethod() {
		Integer d1 = 1;
		double d2 = 2.0;
		Double d3 = d1 + d2;
		double d4 = d1 + d3;
		System.out.println(Math.cos(d3));
	}
}

