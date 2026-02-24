// Caesar.java
// Show off boolean operations and learn about Julius Caesar.
// author: phaskell


public class Caesar {

	public static void main(String[] args) {
		// Thanks to Shakespeare's "Julius Caesar",
		// and thanks to my 9th grade English Teacher :)
		boolean vendi = true;
		boolean vidi = true;
		boolean vici = true;

		boolean iAmJuliusCaesar = vendi && vidi && vici;

		boolean buryCaesar = true;
		boolean praiseCaesar = false;

		boolean iAmMarcAntony = buryCaesar && !praiseCaesar;

		boolean hasLeanLook = true;
		boolean hasHungryLook = true;
		boolean caesarsFriend = false;
		boolean killedCaesarAnyway = true;
		boolean iAmCassius = hasLeanLook && hasHungryLook &&
			!caesarsFriend && killedCaesarAnyway;

		hasLeanLook = false;
		hasHungryLook = false;
		caesarsFriend = true;
		killedCaesarAnyway = true;
		boolean iAmBrutus = !hasLeanLook && !hasHungryLook && caesarsFriend
			&& killedCaesarAnyway;

		boolean playIsJuliusCaesar = iAmJuliusCaesar && iAmMarcAntony
			&& iAmCassius && iAmBrutus;

		System.out.println("Are we reading 'Julius Caesar?' " +
			playIsJuliusCaesar);
	}

}
