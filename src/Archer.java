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
		System.out.println(getName() + " skjuter en pil och har " + getHealth() + " HP och " + arrows + " pilar.");
	}
}
