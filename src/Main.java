import java.util.ArrayList;

public class Main {
	static void main(String[] args) {
		System.out.println("RPG-programmet startar...");

		Warrior warrior = new Warrior("Linus", 88, 12);
		Mage mage = new Mage("Sara", 98, 44);
		Archer archer = new Archer("Helgi", 45, 66);

		ArrayList<GameCharacter> party = new ArrayList<>();
		party.add(warrior);
		party.add(mage);
		party.add(archer);

		System.out.println();

		// Testar inkapslingsregeln som blockerar ett ogiltigt värde
		archer.setHealth(250);
		warrior.setHealth(-15);

		System.out.println("=== Äventyrargruppen anfaller ===");
		for (int i = 0; i < party.size(); i++) {
			performAction(party.get(i));
		}

		// Visar static räknaren
		System.out.println("Antal karaktärer i gruppen: " + GameCharacter.getCharacterCount());
	}

	public static void performAction(GameCharacter character) {
		character.attack();

	}
}
