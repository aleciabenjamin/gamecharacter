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
		if (mana >= 30) {
			mana -= 30;
			System.out.println(getName() + " kastar ett eldklot! (" + mana + " mana kvar)");
		} else {
			System.out.println(getName() + " har slut på mana och kan inte kasta besvärjelser!");
		}
	}
}
