import java.util.ArrayList;

public class Main {
	static void main(String[] args) {
		System.out.println("========================================");
		System.out.println("         RPG CHARACTER ROSTER           ");
		System.out.println("========================================");

		Warrior warrior = new Warrior("Linus", 88, 12);
		Mage mage = new Mage("Sara", 98, 44);
		Archer archer = new Archer("Helgi", 110, 1);

		ArrayList<GameCharacter> party = new ArrayList<>();
		party.add(warrior);
		party.add(mage);
		party.add(archer);

		System.out.println("\n=== Runda 1: Äventyrargruppen anfaller ===");
		for (int i = 0; i < party.size(); i++) {
			performAction(party.get(i));
		}

		System.out.println("\n=== Runda 2 ===");
		for (int i = 0; i < party.size(); i++) {
			performAction(party.get(i));
		}

		System.out.println("\n=== Skada i strid ===");
		mage.takeDamage(25);

		System.out.println("\n=== Test av inkapslingsregler ===");
		warrior.setHealth(-10);
		warrior.setHealth(250);

		System.out.println("\n=== Sammanfattning ===");
		System.out.println("Antal karaktärer i gruppen: " + GameCharacter.getCharacterCount());
		System.out.println("========================================");
	}

	public static void performAction(GameCharacter character) {
		character.attack();

	}
}
