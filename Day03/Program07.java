class Program07 {
	public void main(String[] args) {
		double milesFromSunToEarth = 93000000.0;
		double kilometersPerMile = 1.6;
		double kilometersFromSunToEarth = milesFromSunToEarth * kilometersPerMile;
		double metersPerKilometer = 1000;
		double metersFromSunToEarth = kilometersFromSunToEarth * metersPerKilometer;
		double speed of light = 300000000.0; // meters per second
		double seconds = metersFromSunToEarth / speed of light;
		
		System.out.println("Light needs " + seconds " seconds to travel from the sun to earth");
	}
}