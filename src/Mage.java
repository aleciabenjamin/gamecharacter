public class Mage extends GameCharacter{
	private int mana;

	public Mage(String name, int health, int mana) {
		super(name, health);
		this.mana = mana;
	}

	public int getMana() {
		return mana;
	}

	@Override
	public void attack() {
		System.out.println(getName() + " kastar en eldklot och har " + getHealth() + " HP och " + mana + " mana.");
	}
}
