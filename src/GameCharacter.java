public abstract class GameCharacter {
	private final String name;
	private int health;
	private static int characterCount = 0;
	private static final int MAX_HEALTH = 200;


	public GameCharacter(String name, int health) {
		this.name = name;
		this.health = 100;
		setHealth(health);
		characterCount++;
	}

	public abstract void attack();

	public void takeDamage(int damage) {
		if (damage <= 0) {
			System.out.println("Skadan måste vara positiv (försökte ge " + damage + " i skada till " + name + ").");
		} else {
			this.health = Math.max(0, this.health - damage);
			System.out.println(name + " tar " + damage + " i skada och har nu " + health + " HP kvar.");
		}
	}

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
			System.out.println("Kan inte sätta hälsan till " + newHealth + " HP för " + name + " (måste vara minst 1 HP). Hälsan är fortfarande " + this.health + " HP.");
		} else if (newHealth > MAX_HEALTH) {
			System.out.println("Kan inte sätta hälsan till " + newHealth + " HP för " + name + " (max är " + MAX_HEALTH + " HP). Hälsan är fortfarande " + this.health + " HP.");
		} else {
			this.health = newHealth;
		}
	}
}
