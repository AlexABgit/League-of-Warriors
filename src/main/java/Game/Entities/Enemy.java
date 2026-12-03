package Game.Entities;

import java.util.Random;

class Enemy extends Entity {
	public Enemy(int characterLevel) {

		super();

		// For each character level, the enemy will gain an amount of 
		// mana and hp ranging from 1 to 10.

		maxHealth = 100 + (random.nextInt(characterLevel, characterLevel * 10));
		maxMana = 100 + (random.nextInt(characterLevel, characterLevel * 10));

		currentHealth = maxHealth;
		currentMana = maxMana;

		// For each character level, the enemy will increase the
		// attack damage by either 2 or 3 points.
		basicAttackDamage = 10 + (random.nextInt(characterLevel * 2, characterLevel * 3));

		int immunity = random.nextInt(1, 4);

		switch(immunity){
			case 1: 
				isImmuneToFire = true;
				isImmuneToEarth = false;
				isImmuneToIce = false;
				break;
			case 2:
				isImmuneToFire = false;
				isImmuneToEarth = true;
				isImmuneToIce = false;
				break;
			case 3:
				isImmuneToFire = false;
				isImmuneToEarth = false;
				isImmuneToIce = true;
		}
	}

	public int getDamage() {
		// 10% to hit a double attack
		return (random.nextDouble() <= 0.1) ? basicAttackDamage * 2 : basicAttackDamage;
	}

	public void receiveDamage(int damageTaken) {
		// 10% to not take damage
		currentHealth = Math.max(0, currentHealth - ((random.nextDouble() <= 0.1) ? 0 : damageTaken));
	}
}