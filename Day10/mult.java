// mult.java
// Print a multiplication table.


class mult {
	public static void main(String[] args) {
		for (int row = 1; row <= 10; row+=1) {
			for (int col = 1; col <= 10; col+=1) {
				System.out.print(row*col + " ");
			}
			System.out.println();
		}
	}
}
