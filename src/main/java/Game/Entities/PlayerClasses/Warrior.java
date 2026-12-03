package Game.Entities.PlayerClasses;

import Game.Entities.Character;

public class Warrior extends Character {

	private static final int WARRIOR_STRENGTH = 5;
	private static final int WARRIOR_CHARISMA = 3;
	private static final int WARRIOR_DEXTERITY = 2;

	public Warrior(String characterName, int basicAttackDamage) {
		super(characterName, basicAttackDamage,
			 WARRIOR_STRENGTH, WARRIOR_CHARISMA, WARRIOR_DEXTERITY);
		isImmuneToEarth = false;
		isImmuneToFire = true;
		isImmuneToIce = false;
	}

	public void updateAttributes() {
		strength = currentLevel * WARRIOR_STRENGTH;
		charisma = currentLevel * WARRIOR_CHARISMA;
		dexterity = currentLevel * WARRIOR_DEXTERITY;
		basicAttackDamage += 2;
		maxHealth += 5;
		maxMana += 5;

		// healing and mana refill
		currentHealth = maxHealth;
		currentMana = maxMana;
	}

	public void receiveDamage(int damage) {
		int decrease = (int)((charisma + dexterity) * (0.05));
		damage -= decrease;

		double chance = random.nextDouble();

		if(chance <= 0.1)	// 10% chance
			damage /= 2;

		currentHealth = Math.max(0, currentHealth - damage);
	}

	public int getDamage() {
		int damage = basicAttackDamage + (int)(strength * 0.05);

		double chance = random.nextDouble();

		if(chance <= 0.1)	// 10% chance
			damage *= 2;

		return damage;
	}
}