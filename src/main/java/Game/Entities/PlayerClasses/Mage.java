package Game.Entities.PlayerClasses;

import Game.Entities.Character;

public class Mage extends Character {
	
	private static final int MAGE_STRENGTH = 2;
	private static final int MAGE_CHARISMA = 5;
	private static final int MAGE_DEXTERITY = 3;

	public Mage(String characterName, int basicAttackDamage) {
		super(characterName, basicAttackDamage,
			 MAGE_STRENGTH, MAGE_CHARISMA, MAGE_DEXTERITY);
		isImmuneToEarth = false;
		isImmuneToFire = false;
		isImmuneToIce = true;
	}

	public void updateAttributes() {
		strength = currentLevel * MAGE_STRENGTH;
		charisma = currentLevel * MAGE_CHARISMA;
		dexterity = currentLevel * MAGE_DEXTERITY;
		basicAttackDamage += 2;

		maxHealth += 5;
		maxMana += 5;

		// healing and mana refill
		currentHealth = maxHealth;
		currentMana = maxMana;
	}

	public void receiveDamage(int damage) {
		int decrease = (int)((strength + dexterity) * (0.05));
		damage -= decrease;

		double chance = random.nextDouble();

		if(chance <= 0.1)	// 10% chance
			damage /= 2;

		currentHealth = Math.max(0, currentHealth - damage);
	}

	public int getDamage() {
		int damage = basicAttackDamage + (int)(charisma * 0.05);

		double chance = random.nextDouble();

		if(chance <= 0.1)	// 10% chance
			damage *= 2;

		return damage;
	}
}