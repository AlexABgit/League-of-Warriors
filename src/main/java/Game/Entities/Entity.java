package Game.Entities;
import java.util.ArrayList;

import Game.Entities.Abilities.Spell;
import java.util.Random;

interface Battle {
	public void receiveDamage(int damage);
	public int getDamage();
}

public abstract class Entity implements Battle{
	ArrayList<Spell> skills;

	protected int maxMana;
	protected int maxHealth;

	protected  int basicAttackDamage;

	protected  int currentMana;
	protected  int currentHealth;

	protected boolean isImmuneToFire;
	protected boolean isImmuneToEarth;
	protected boolean isImmuneToIce;

	protected Random random;
	
	public void increaseHealthByValue(int healAmount) {
		currentHealth = Math.min(maxHealth, currentHealth + healAmount);
	}
	
	public void increaseManaByValue(int manaAmount) {
		currentMana = Math.min(maxMana, currentMana + manaAmount);
	}
	
	public int attack(Spell chosenSkill, Entity enemy) {
		if(this.currentMana < chosenSkill.getMana()) {
			System.out.println("S-a efectuat un basic attack: " + this.getDamage() + "dmg\n");
			enemy.receiveDamage(getDamage());
			return this.getDamage();
		}

		System.out.println("S-a efectuat un skill attack ( +basicAttack ): " + getDamage(chosenSkill) + "dmg\n");
		currentMana -= chosenSkill.getMana();

		// immunities

		if(isImmuneToEarth == true && chosenSkill.getType() == "earth") {
			System.out.println("The enemy is immune to earth attacks\nReceived only the basic attack\n");
			enemy.receiveDamage(getDamage());
			return getDamage();
		}
		if(isImmuneToFire == true && chosenSkill.getType() == "fire") {
			System.out.println("The enemy is immune to fire attacks\nReceived only the basic attack\n");
			enemy.receiveDamage(getDamage());
			return getDamage();
		}
		if(isImmuneToIce == true && chosenSkill.getType() == "ice") {
			System.out.println("The enemy is immune to ice attacks\nReceived only the basic attack\n");
			enemy.receiveDamage(getDamage());
			return getDamage();
		}

		enemy.receiveDamage(getDamage(chosenSkill));

		return getDamage(chosenSkill);
	}
	
	abstract public int getDamage();

	public int getDamage(Spell chosenSkill) {
		return getDamage() + chosenSkill.getDamageDealt();
	}

	abstract public void receiveDamage(int damage);
}