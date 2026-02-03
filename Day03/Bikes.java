// filename: Bikes.java
// @author: phaskell
//
// Show a Java file with two classes: a public one and a
// "helper" class usable only inside this file.


class Bike {
	String model;
	boolean isRoadBike;
	int numGears;
}


public class Bikes {
	public static void main(String[] args) {
		Bike trek = new Bike();
		trek.model = "5100";
		trek.isRoadBike = true;
		trek.numGears = 20;

		Bike santaCruz = new Bike();
		santaCruz.model = "Solo";
		santaCruz.isRoadBike = false;
		santaCruz.numGears = 22;

		System.out.println("Total # of bike gears is " +
			(trek.numGears + santaCruz.numGears) );
	}
}
