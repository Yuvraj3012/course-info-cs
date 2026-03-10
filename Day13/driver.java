// filename: driver.java
//
// Java code to represent (and use) a Bank Account.
//
// @author: phaskell


// class to represent a Bank Account.
class Account {
	private double balance = 0;
	private String owner;

	public Account(String n) { owner = n; }

	public void deposit(double d) { balance += d; }

	public void withdraw(double d) {
		if (d > balance) {
			System.out.println("Balance will go negative!");
		}
		balance -= d;
	}

	public double balance() { return balance; }

	public String toString() {
		return owner + ": " + balance();
	}
}

// class to test our Bank Account.
public class driver {
	public static void main(String[] args) {
		Account[] accts = new Account[args.length];

		for (int i = 0; i < args.length; i++) {
			accts[i] = new Account(args[i]);
		}
		for (int i = 0; i < args.length; i++) {
			accts[i].deposit(100 + i);
		}
		for (int i = 0; i < args.length; i++) {
			System.out.println(accts[i]); // calls toString() automatically
		}
	}
}
