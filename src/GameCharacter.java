public abstract class GameCharacter {
	private final String name;
	private static int characterCount = 0;
	private int health;

	public GameCharacter(String name, int health) {
		this.name = name;
		this.health = 100;
		setHealth(health);
		characterCount++;
	}

	public abstract void attack();

	public String getName() {
		return name;
	}

	public int getHealth() {
		return health;
	}

	public static int getCharacterCount() {
		return characterCount;
	}

	public void setHealth(int newHealth) {
		if (newHealth <= 0) {
			System.out.println("Kan inte sätta hälsan till " + newHealth + " HP för " + name + ". Hälsan är forfarande " + this.health + " HP.");
		} else  {
			this.health = newHealth;
		}
	}
}
