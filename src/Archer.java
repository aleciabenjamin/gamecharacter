public class Archer extends GameCharacter {
	private int arrows;

	public Archer(String name, int health, int arrows) {
		super(name, health);
		this.arrows = arrows;
	}

	public int getArrows() {
		return arrows;
	}

	@Override
	public void attack() {
		if (arrows > 0) {
			arrows--;
			System.out.println(getName() + " skjuter en pil! (" + arrows + " pilar kvar)");
		} else {
			System.out.println(getName() + " har slut på pilar och kan inte skjuta!");
		}
	}
}
