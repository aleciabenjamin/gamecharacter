import java.util.ArrayList;

public class Main {
	static void main(String[] args) {
		System.out.println("RPG-programmet startar...");

		Warrior warrior = new Warrior("Linus", 88, 12);
		Mage mage = new Mage("Sara", 98, 44);
		Archer archer = new Archer("Helgi", 110, 1);

		ArrayList<GameCharacter> party = new ArrayList<>();
		party.add(warrior);
		party.add(mage);
		party.add(archer);

		System.out.println();

		archer.setHealth(250);
		warrior.setHealth(-15);
		mage.takeDamage(25);

		System.out.println("=== Äventyrargruppen anfaller ===");
		for (int i = 0; i < party.size(); i++) {
			performAction(party.get(i));
		}

		System.out.println("\n=== Runda 2 ===");
		for (int i = 0; i < party.size(); i++) {
			performAction(party.get(i));
		}

		System.out.println("Antal karaktärer i gruppen: " + GameCharacter.getCharacterCount());
	}

	public static void performAction(GameCharacter character) {
		character.attack();

	}
}
