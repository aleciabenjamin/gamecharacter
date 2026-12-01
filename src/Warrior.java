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
		System.out.println(getName() + " svingar sitt svärd och har " + getHealth() + " HP och " + stamina + " uthållighet.");
	}
}
