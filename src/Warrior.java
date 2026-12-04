public class Warrior extends GameCharacter {
	private int stamina;

	public Warrior(String name, int health, int stamina) {
		super(name, health);
		this.stamina = stamina;
	}

	public int getStamina() {
		return stamina;
	}

	@Override
	public void attack() {
		if (stamina >= 20) {
			stamina -= 20;
			System.out.println(getName() + " svingar sitt svärd! (" + stamina + " uthållighet kvar)");
		} else {
			System.out.println(getName() + " är för trött för att anfalla!");
		}
	}
}
