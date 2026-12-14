package Game.Entities.PlayerClasses;

import java.util.Random;

import Game.Entities.Character;

public class Rogue extends Character{

	private static final int ROGUE_STRENGTH = 3;
	private static final int ROGUE_CHARISMA = 2;
	private static final int ROGUE_DEXTERITY = 5;

	public Rogue(String characterName, int xp, int lvl) {
		super(characterName, 20 + 2 * (lvl - 1), xp, lvl,
			 ROGUE_STRENGTH * lvl, ROGUE_CHARISMA * lvl, ROGUE_DEXTERITY * lvl);
		isImmuneToEarth = true;
		isImmuneToFire = false;
		isImmuneToIce = false;
	}

	public void updateAttributes() {
		strength += ROGUE_STRENGTH;
		charisma += ROGUE_CHARISMA;
		dexterity += ROGUE_DEXTERITY;

		basicAttackDamage += 2;
		maxHealth += 5;
		maxMana += 5;

		// healing and mana refill
		currentHealth = maxHealth;
		currentMana = maxMana;
	}

	public void receiveDamage(int damage) {
		int decrease = (int)((charisma + strength) * (0.05));
		damage -= decrease;

		double chance = random.nextDouble();

		if(chance <= 0.1)	// 10% chance
			damage /= 2;

		currentHealth = Math.max(0, currentHealth - damage);
	}

	public int getDamage() {
		int damage = basicAttackDamage + (int)(dexterity * 0.05);

		double chance = random.nextDouble();

		if(chance <= 0.1)	// 10% chance
			damage *= 2;

		return damage;
	}
}