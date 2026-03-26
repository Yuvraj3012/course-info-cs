// filename: cardDeck.java
//
// Represent a deck of playing cards.
//
// @author: phaskell


import java.util.Random;

// Represent one card.
class Card {
	private int value; // 2 thru 14
	private char suit; // s, h, c, d

	public Card(int v, char s) {
		value = v;
		suit = s;
	}

	public String toString() {
		return "" + value + Character.toUpperCase(suit);
	}
}

// A 52-card deck of cards.
public class cardDeck {
	private Card[] theDeck;
	private Random theRand;

	public cardDeck() {
		theRand = new Random();
		theDeck = new Card[52];
		int idx = 0;
		for (int v = 2; v <= 14; v++) {
			theDeck[idx++] = new Card(v, 's');
			theDeck[idx++] = new Card(v, 'h');
			theDeck[idx++] = new Card(v, 'c');
			theDeck[idx++] = new Card(v, 'd');
		}
	}

	void shuffle() {
		for (int count = 0; count < 1000; count++) {
			int i1 = theRand.nextInt(52);
			int i2 = theRand.nextInt(52);
			Card tmp = theDeck[i1];
			theDeck[i1] = theDeck[i2];
			theDeck[i2] = tmp;
		}
	}

	public String toString() {
		String retval = "";
		for (int i = 0; i < theDeck.length; i++) {
			retval += theDeck[i] + " ";
		}
		return retval;
	}
	

	public static void main(String[] args) {
		cardDeck theDeck = new cardDeck();
		theDeck.shuffle();
		System.out.println(theDeck);
	}
}

